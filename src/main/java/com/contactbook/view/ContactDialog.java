package com.contactbook.view;

import com.contactbook.model.Contact;
import com.contactbook.model.ContactType;
import javax.swing.*;
import java.awt.*;

/** Reusable modal dialog for adding and editing a contact. */
public class ContactDialog extends JDialog {
    private final JTextField nameField = new JTextField(22);
    private final JTextField phoneField = new JTextField(22);
    private final JTextField emailField = new JTextField(22);
    private final JComboBox<String> categoryBox = new JComboBox<>(new String[]{"Family", "Friends", "Work", "Other"});
    private final JComboBox<ContactType> typeBox = new JComboBox<>(ContactType.values());
    private final JCheckBox favoriteBox = new JCheckBox("Favorite");
    private Contact result;
    private final int existingId;

    public ContactDialog(Frame owner, Contact existing) {
        super(owner, existing == null ? "Add Contact" : "Edit Contact", true);
        existingId = existing == null ? 0 : existing.getId();
        setLayout(new BorderLayout(10, 10));
        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
        form.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));
        form.add(new JLabel("Full name:*")); form.add(nameField);
        form.add(new JLabel("Phone:*")); form.add(phoneField);
        form.add(new JLabel("Email:")); form.add(emailField);
        form.add(new JLabel("Category:")); form.add(categoryBox);
        form.add(new JLabel("Contact type:")); form.add(typeBox);
        form.add(new JLabel("Favorite:")); form.add(favoriteBox);
        add(form, BorderLayout.CENTER);
        JButton save = new JButton("Save"); JButton cancel = new JButton("Cancel");
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT)); buttons.add(cancel); buttons.add(save);
        buttons.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10)); add(buttons, BorderLayout.SOUTH);
        save.addActionListener(e -> saveContact()); cancel.addActionListener(e -> dispose());
        if (existing != null) {
            nameField.setText(existing.getFullName()); phoneField.setText(existing.getPhone());
            emailField.setText(existing.getEmail()); categoryBox.setSelectedItem(existing.getCategory());
            typeBox.setSelectedItem(existing.getContactType()); favoriteBox.setSelected(existing.isFavorite());
        }
        pack(); setResizable(false); setLocationRelativeTo(owner);
    }

    private void saveContact() {
        String name = nameField.getText().trim(); String phone = phoneField.getText().trim();
        String email = emailField.getText().trim();
        if (name.isEmpty() || phone.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Full name and phone are required.", "Validation", JOptionPane.WARNING_MESSAGE); return;
        }
        if (!email.isEmpty() && !email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
            JOptionPane.showMessageDialog(this, "Please enter a valid email address.", "Validation", JOptionPane.WARNING_MESSAGE); return;
        }
        result = new Contact(existingId, name, phone, email, (String) categoryBox.getSelectedItem(),
                (ContactType) typeBox.getSelectedItem(), favoriteBox.isSelected());
        dispose();
    }
    public Contact getResult() { return result; }
}
