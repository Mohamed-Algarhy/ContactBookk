package com.contactbook.view;

import com.contactbook.controller.ContactController;
import com.contactbook.model.Contact;
import com.contactbook.model.ContactType;
import com.contactbook.observer.ContactObserver;
import com.contactbook.decorator.BasicContactPresentation;
import com.contactbook.decorator.FavoriteContactDecorator;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/** Main Swing window. It observes data changes and refreshes the table automatically. */
public class MainFrame extends JFrame implements ContactObserver {
    private final ContactController controller = new ContactController();
    private final DefaultTableModel tableModel = new DefaultTableModel(
            new String[]{"ID", "Name", "Phone", "Email", "Category", "Type", "Favorite"}, 0) {
        @Override public boolean isCellEditable(int row, int column) { return false; }
    };
    private final JTable table = new JTable(tableModel);
    private final JTextField searchField = new JTextField(18);
    private final JComboBox<String> searchType = new JComboBox<>(new String[]{"Name", "Phone", "Email"});
    private List<Contact> allContacts = new ArrayList<>();

    public MainFrame() {
        super("Contact Book Management System");
        controller.addObserver(this);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); setSize(900, 520); setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        JLabel heading = new JLabel("Contact Book Management System"); heading.setFont(new Font("SansSerif", Font.BOLD, 22));
        heading.setBorder(BorderFactory.createEmptyBorder(8, 5, 8, 5));
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(heading); top.add(new JLabel("Search:")); top.add(searchField); top.add(searchType);
        JButton searchButton = new JButton("Search"); JButton resetButton = new JButton("Show All");
        top.add(searchButton); top.add(resetButton);
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton addButton = new JButton("Add Contact"); JButton editButton = new JButton("Edit Selected");
        JButton deleteButton = new JButton("Delete Selected"); JButton duplicateButton = new JButton("Duplicate Selected"); JButton refreshButton = new JButton("Refresh");
        actions.add(addButton); actions.add(editButton); actions.add(deleteButton); actions.add(duplicateButton); actions.add(refreshButton);
        JPanel north = new JPanel(new BorderLayout()); north.add(top, BorderLayout.NORTH); north.add(actions, BorderLayout.SOUTH);
        add(north, BorderLayout.CENTER);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); table.setRowHeight(25); table.setAutoCreateRowSorter(true);
        JScrollPane scroll = new JScrollPane(table); scroll.setBorder(BorderFactory.createTitledBorder("Saved Contacts"));
        add(scroll, BorderLayout.SOUTH);
        // Give the table most of the window space (BorderLayout.CENTER).
        remove(scroll); add(scroll, BorderLayout.CENTER); add(north, BorderLayout.NORTH);

        addButton.addActionListener(e -> addContact()); editButton.addActionListener(e -> editContact());
        deleteButton.addActionListener(e -> deleteContact()); duplicateButton.addActionListener(e -> duplicateContact()); refreshButton.addActionListener(e -> refreshContacts());
        searchButton.addActionListener(e -> performSearch()); resetButton.addActionListener(e -> { searchField.setText(""); showRows(allContacts); });
        searchField.addActionListener(e -> performSearch());
        refreshContacts();
    }

    private void addContact() {
        ContactDialog dialog = new ContactDialog(this, null); dialog.setVisible(true);
        Contact c = dialog.getResult(); if (c == null) return;
        try { controller.addContact(c.getFullName(), c.getPhone(), c.getEmail(), c.getCategory(), c.getContactType(), c.isFavorite()); }
        catch (SQLException ex) { showDatabaseError(ex); }
    }
    private void editContact() {
        Contact selected = selectedContact(); if (selected == null) return;
        ContactDialog dialog = new ContactDialog(this, selected); dialog.setVisible(true);
        Contact updated = dialog.getResult(); if (updated == null) return;
        try { controller.updateContact(updated); } catch (SQLException ex) { showDatabaseError(ex); }
    }
    private void deleteContact() {
        Contact selected = selectedContact(); if (selected == null) return;
        int answer = JOptionPane.showConfirmDialog(this, "Delete " + selected.getFullName() + "?", "Confirm delete", JOptionPane.YES_NO_OPTION);
        if (answer == JOptionPane.YES_OPTION) try { controller.deleteContact(selected.getId()); }
        catch (SQLException ex) { showDatabaseError(ex); }
    }
    /** Prototype Pattern: clone the selected contact as a starting point for a new record. */
    private void duplicateContact() {
        Contact selected = selectedContact();
        if (selected == null) return;
        Contact copy = selected.clone();
        copy.setId(0); // the database generates a new primary key
        copy.setFullName(copy.getFullName() + " (Copy)");
        ContactDialog dialog = new ContactDialog(this, copy);
        dialog.setTitle("Duplicate Contact - Review Details");
        dialog.setVisible(true);
        Contact result = dialog.getResult();
        if (result == null) return;
        try {
            controller.addContact(result.getFullName(), result.getPhone(), result.getEmail(),
                    result.getCategory(), result.getContactType(), result.isFavorite());
        } catch (SQLException ex) { showDatabaseError(ex); }
    }

    private Contact selectedContact() {
        int viewRow = table.getSelectedRow(); if (viewRow < 0) { JOptionPane.showMessageDialog(this, "Please select a contact first."); return null; }
        int modelRow = table.convertRowIndexToModel(viewRow); int id = (int) tableModel.getValueAt(modelRow, 0);
        return allContacts.stream().filter(c -> c.getId() == id).findFirst().orElse(null);
    }
    private void performSearch() {
        showRows(controller.search(allContacts, (String) searchType.getSelectedItem(), searchField.getText()));
    }
    private void refreshContacts() {
        try { allContacts = controller.getAllContacts();
            if (!searchField.getText().isBlank()) performSearch(); else showRows(allContacts);
        } catch (SQLException ex) { showDatabaseError(ex); }
    }
    private void showRows(List<Contact> contacts) {
        tableModel.setRowCount(0);
        for (Contact c : contacts) {
            String displayName = c.isFavorite()
                    ? new FavoriteContactDecorator(new BasicContactPresentation(c)).getDisplayName()
                    : new BasicContactPresentation(c).getDisplayName();
            tableModel.addRow(new Object[]{c.getId(), displayName, c.getPhone(),
                    c.getEmail(), c.getCategory(), c.getContactType(), c.isFavorite() ? "Yes" : "No"});
        }
    }
    @Override public void onContactsChanged() { refreshContacts(); }
    private void showDatabaseError(Exception ex) {
        JOptionPane.showMessageDialog(this, "Database operation failed:\n" + ex.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
    }
}
