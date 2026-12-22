package com.contactbook.factory;

import com.contactbook.model.BusinessContact;
import com.contactbook.model.Contact;
import com.contactbook.model.ContactType;
import com.contactbook.model.PersonalContact;

/** Factory Pattern: chooses and creates the correct Contact subclass. */
public final class ContactFactory {
    private ContactFactory() { }

    public static Contact createContact(ContactType type, String name, String phone,
                                        String email, String category, boolean favorite) {
        if (type == null) throw new IllegalArgumentException("Contact type is required.");
        // Callers request a type; they do not need to know which class to instantiate.
        return switch (type) {
            case PERSONAL -> new PersonalContact(name, phone, email, category, favorite);
            case BUSINESS -> new BusinessContact(name, phone, email, category, favorite);
        };
    }
}
