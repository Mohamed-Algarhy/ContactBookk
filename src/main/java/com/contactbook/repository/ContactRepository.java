package com.contactbook.repository;

import com.contactbook.database.DatabaseConnection;
import com.contactbook.model.Contact;
import com.contactbook.model.ContactType;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO/Repository: contains all SQL statements and maps rows to Contact objects.
 */
public class ContactRepository {

    private Connection connection() throws SQLException {
        return DatabaseConnection.getInstance().getConnection();
    }

    public List<Contact> findAll() throws SQLException {

        String sql = "SELECT ContactId, FullName, Phone, Email, Category, ContactType, IsFavorite "
                   + "FROM Contacts ORDER BY FullName";

        List<Contact> contacts = new ArrayList<>();

        try (PreparedStatement ps = connection().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                contacts.add(map(rs));
            }
        }

        return contacts;
    }

    public void insert(Contact c) throws SQLException {

        String sql = "INSERT INTO Contacts "
                   + "(FullName, Phone, Email, Category, ContactType, IsFavorite) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = connection().prepareStatement(sql)) {
            bind(ps, c);
            ps.executeUpdate();
        }
    }

    public void update(Contact c) throws SQLException {

        String sql = "UPDATE Contacts SET FullName=?, Phone=?, Email=?, "
                   + "Category=?, ContactType=?, IsFavorite=? WHERE ContactId=?";

        try (PreparedStatement ps = connection().prepareStatement(sql)) {
            bind(ps, c);
            ps.setInt(7, c.getId());

            if (ps.executeUpdate() == 0) {
                throw new SQLException("Contact no longer exists.");
            }
        }
    }

    public void delete(int id) throws SQLException {

        String sql = "DELETE FROM Contacts WHERE ContactId=?";

        try (PreparedStatement ps = connection().prepareStatement(sql)) {
            ps.setInt(1, id);

            if (ps.executeUpdate() == 0) {
                throw new SQLException("Contact no longer exists.");
            }
        }
    }

    private void bind(PreparedStatement ps, Contact c) throws SQLException {

        ps.setString(1, c.getFullName());
        ps.setString(2, c.getPhone());
        ps.setString(3, c.getEmail());
        ps.setString(4, c.getCategory());
        ps.setString(5, c.getContactType().name());
        ps.setBoolean(6, c.isFavorite());
    }

    private Contact map(ResultSet rs) throws SQLException {

        return new Contact(
            rs.getInt("ContactId"),
            rs.getString("FullName"),
            rs.getString("Phone"),
            rs.getString("Email"),
            rs.getString("Category"),
            ContactType.valueOf(rs.getString("ContactType")),
            rs.getBoolean("IsFavorite")
        );
    }
}