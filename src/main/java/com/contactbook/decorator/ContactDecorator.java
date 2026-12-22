package com.contactbook.decorator;

/** Base Decorator: wraps another presentation and delegates by default. */
public abstract class ContactDecorator implements ContactPresentation {
    protected final ContactPresentation wrapped;
    protected ContactDecorator(ContactPresentation wrapped) { this.wrapped = wrapped; }
    @Override public String getDisplayName() { return wrapped.getDisplayName(); }
}
