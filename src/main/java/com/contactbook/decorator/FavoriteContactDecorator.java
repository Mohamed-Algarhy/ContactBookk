package com.contactbook.decorator;

/** Adds a visible favorite marker without changing the original Contact model. */
public class FavoriteContactDecorator extends ContactDecorator {
    public FavoriteContactDecorator(ContactPresentation wrapped) { super(wrapped); }
    @Override public String getDisplayName() { return "★ " + wrapped.getDisplayName(); }
}
