package com.contactbook.model;

/** Model class representing one row in the Contacts table. */
public class Contact implements Cloneable {
    private int id;
    private String fullName;
    private String phone;
    private String email;
    private String category;
    private ContactType contactType;
    private boolean favorite;

    public Contact(int id, String fullName, String phone, String email,
                   String category, ContactType contactType, boolean favorite) {
        this.id = id; this.fullName = fullName; this.phone = phone;
        this.email = email; this.category = category;
        this.contactType = contactType; this.favorite = favorite;
    }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public ContactType getContactType() { return contactType; }
    public void setContactType(ContactType contactType) { this.contactType = contactType; }
    public boolean isFavorite() { return favorite; }
    public void setFavorite(boolean favorite) { this.favorite = favorite; }

    /** Prototype Pattern: creates an independent copy of this contact. */
    @Override
    public Contact clone() {
        return new Contact(id, fullName, phone, email, category, contactType, favorite);
    }

}
