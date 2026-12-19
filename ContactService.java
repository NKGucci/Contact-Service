/*
 * ContactService.java
 * CS 320 Project One
 * Author: Noah Kersey
 *
 * Stores contacts in memory and supports adding, deleting, and
 * updating contacts by contact ID. No database is used.
 * The service stores and returns defensive copies so callers cannot
 * change stored data without going through the service.
 */
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;

public class ContactService {

    // Contact ID -> Contact. The map key enforces unique IDs.
    private final Map<String, Contact> contacts = new HashMap<>();

    /** Adds a contact. Throws if the contact is null or its ID already exists. */
    public void addContact(Contact contact) {
        if (contact == null) {
            throw new IllegalArgumentException("Contact must not be null.");
        }
        // Store a copy so later changes to the caller's object do not affect the service.
        Contact stored = new Contact(contact);
        if (contacts.putIfAbsent(stored.getContactId(), stored) != null) {
            throw new IllegalArgumentException(
                "A contact with ID " + stored.getContactId() + " already exists.");
        }
    }

    /** Deletes the contact with the given ID. Throws if no such contact exists. */
    public void deleteContact(String contactId) {
        if (contacts.remove(contactId) == null) {
            throw new NoSuchElementException("Contact ID not found: " + contactId);
        }
    }

    public void updateFirstName(String contactId, String firstName) {
        findContact(contactId).setFirstName(firstName);
    }

    public void updateLastName(String contactId, String lastName) {
        findContact(contactId).setLastName(lastName);
    }

    public void updatePhone(String contactId, String phone) {
        findContact(contactId).setPhone(phone);
    }

    public void updateAddress(String contactId, String address) {
        findContact(contactId).setAddress(address);
    }

    /** Returns a copy of the contact with the given ID, or null if it does not exist. */
    public Contact getContact(String contactId) {
        Contact contact = contacts.get(contactId);
        return (contact == null) ? null : new Contact(contact);
    }

    // Looks up a contact for updating and throws if the ID is not found.
    private Contact findContact(String contactId) {
        Contact contact = contacts.get(contactId);
        if (contact == null) {
            throw new NoSuchElementException("Contact ID not found: " + contactId);
        }
        return contact;
    }
}
