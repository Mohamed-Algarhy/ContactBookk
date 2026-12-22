package com.contactbook.observer;

import java.util.ArrayList;
import java.util.List;

/** Subject: notifies registered observers after a successful data change. */
public class ContactSubject {
    private final List<ContactObserver> observers = new ArrayList<>();
    public void addObserver(ContactObserver observer) { if (observer != null && !observers.contains(observer)) observers.add(observer); }
    public void removeObserver(ContactObserver observer) { observers.remove(observer); }
    public void notifyObservers() {
        // Copy first so observers can safely register/unregister during notification.
        for (ContactObserver observer : new ArrayList<>(observers)) observer.onContactsChanged();
    }
}
