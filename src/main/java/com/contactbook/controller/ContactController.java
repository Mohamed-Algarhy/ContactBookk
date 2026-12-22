package com.contactbook.controller;

import com.contactbook.factory.ContactFactory;
import com.contactbook.model.Contact;
import com.contactbook.model.ContactType;
import com.contactbook.observer.ContactSubject;
import com.contactbook.repository.ContactRepository;
import java.sql.SQLException;
import java.util.List;
import java.util.stream.Collectors;

/** Coordinates UI requests, database operations, Factory creation, and Observer updates. */
public class ContactController {
    private final ContactRepository repository = new ContactRepository();
    private final ContactSubject subject = new ContactSubject();

    public void addObserver(com.contactbook.observer.ContactObserver observer) { subject.addObserver(observer); }
    public List<Contact> getAllContacts() throws SQLException { return repository.findAll(); }

    public void addContact(String name, String phone, String email, String category,
                           ContactType type, boolean favorite) throws SQLException {
        Contact contact = ContactFactory.createContact(type, name, phone, email, category, favorite);
        repository.insert(contact);
        subject.notifyObservers();
    }

    public void updateContact(Contact contact) throws SQLException {
        repository.update(contact);
        subject.notifyObservers();
    }

    public void deleteContact(int id) throws SQLException {
        repository.delete(id);
        subject.notifyObservers();
    }

    /** Simple field-based search; the requested syllabus patterns are Observer, Prototype, Decorator. */
    public List<Contact> search(List<Contact> contacts, String field, String query) {
        if (query == null || query.isBlank()) return contacts;
        String q = query.trim().toLowerCase();
        return contacts.stream().filter(c -> {
            String value = switch (field) {
                case "Phone" -> c.getPhone();
                case "Email" -> c.getEmail();
                default -> c.getFullName();
            };
            return value != null && value.toLowerCase().contains(q);
        }).collect(Collectors.toList());
    }
}
