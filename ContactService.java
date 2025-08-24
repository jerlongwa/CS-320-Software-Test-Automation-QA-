package ContactService;

import java.util.HashMap;
import java.util.Map;

/**
 * Service class for managing contacts in memory.
 */
public class ContactService {
    private final Map<String, Contact> contacts;

    // Creates a new ContactService
    public ContactService() {
        this.contacts = new HashMap<>();
    }

    // Adds a new contact
    public boolean addContact(Contact contact) {
        if (contact == null) {
            throw new IllegalArgumentException("Contact cannot be null");
        }
        String contactId = contact.getContactId();
        if (contacts.containsKey(contactId)) {
            return false;
        }
        contacts.put(contactId, contact);
        return true;
    }

    // Deletes a contact by ID
    public boolean deleteContact(String contactId) {
        if (contactId == null) {
            throw new IllegalArgumentException("Contact ID cannot be null");
        }
        return contacts.remove(contactId) != null;
    }

    // Updates first name
    public boolean updateFirstName(String contactId, String firstName) {
        Contact c = contacts.get(contactId);
        if (c != null) {
            c.setFirstName(firstName);
            return true;
        }
        return false;
    }

    // Updates last name
    public boolean updateLastName(String contactId, String lastName) {
        Contact c = contacts.get(contactId);
        if (c != null) {
            c.setLastName(lastName);
            return true;
        }
        return false;
    }

    // Updates phone
    public boolean updatePhone(String contactId, String phone) {
        Contact c = contacts.get(contactId);
        if (c != null) {
            c.setPhone(phone);
            return true;
        }
        return false;
    }

    // Updates address
    public boolean updateAddress(String contactId, String address) {
        Contact c = contacts.get(contactId);
        if (c != null) {
            c.setAddress(address);
            return true;
        }
        return false;
    }

    // Retrieves a contact by ID
    public Contact getContact(String contactId) {
        return contacts.get(contactId);
    }

    // Returns the number of contacts
    public int getContactCount() {
        return contacts.size();
    }
}
