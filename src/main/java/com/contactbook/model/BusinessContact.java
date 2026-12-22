package com.contactbook.model;

/** Specialized model for a business contact. */
public class BusinessContact extends Contact {
    public BusinessContact(String name, String phone, String email, String category, boolean favorite) {
        super(0, name, phone, email, category, ContactType.BUSINESS, favorite);
    }
}
