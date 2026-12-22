package com.contactbook.model;

/** Specialized model for a personal contact. */
public class PersonalContact extends Contact {
    public PersonalContact(String name, String phone, String email, String category, boolean favorite) {
        super(0, name, phone, email, category, ContactType.PERSONAL, favorite);
    }
}
