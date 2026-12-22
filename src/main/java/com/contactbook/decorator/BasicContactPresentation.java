package com.contactbook.decorator;

import com.contactbook.model.Contact;

/** Concrete component: presents a contact name without extra decoration. */
public class BasicContactPresentation implements ContactPresentation {
    private final Contact contact;
    public BasicContactPresentation(Contact contact) { this.contact = contact; }
    @Override public String getDisplayName() { return contact.getFullName(); }
}
