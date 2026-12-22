package com.contactbook.observer;

/** Observer interface implemented by UI components that need contact updates. */
public interface ContactObserver { void onContactsChanged(); }
