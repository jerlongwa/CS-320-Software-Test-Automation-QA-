package ContactService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for ContactService.
 */
class ContactServiceTest {

    private ContactService contactService;
    private Contact testContact;

    // Sets up a fresh service and sample contact
    @BeforeEach
    void setUp() {
        contactService = new ContactService();
        testContact = new Contact("ID123", "John", "Doe", "1234567890", "123 Main St");
    }

    // Adds contacts and checks count/duplicates
    @Test
    void testAddContact() {
        assertTrue(contactService.addContact(testContact));
        assertEquals(1, contactService.getContactCount());

        assertFalse(contactService.addContact(testContact));
        assertEquals(1, contactService.getContactCount());

        Contact anotherContact = new Contact("ID456", "Jane", "Smith", "0987654321", "456 Oak Ave");
        assertTrue(contactService.addContact(anotherContact));
        assertEquals(2, contactService.getContactCount());
    }

    // Adding a null contact throws
    @Test
    void testAddNullContact() {
        assertThrows(IllegalArgumentException.class, () -> contactService.addContact(null));
    }

    // Deletes existing contact and ignores missing ones
    @Test
    void testDeleteContact() {
        contactService.addContact(testContact);
        assertEquals(1, contactService.getContactCount());

        assertTrue(contactService.deleteContact("ID123"));
        assertEquals(0, contactService.getContactCount());

        assertFalse(contactService.deleteContact("NONEXISTENT"));
    }

    // Deleting with null ID throws
    @Test
    void testDeleteNullContact() {
        assertThrows(IllegalArgumentException.class, () -> contactService.deleteContact(null));
    }

    // Updates first name; validates missing and invalid inputs
    @Test
    void testUpdateFirstName() {
        contactService.addContact(testContact);

        assertTrue(contactService.updateFirstName("ID123", "Jane"));
        assertEquals("Jane", contactService.getContact("ID123").getFirstName());

        assertFalse(contactService.updateFirstName("NONEXISTENT", "John"));

        assertThrows(IllegalArgumentException.class,
                () -> contactService.getContact("ID123").setFirstName(null));
    }

    // Updates last name; validates missing contact
    @Test
    void testUpdateLastName() {
        contactService.addContact(testContact);

        assertTrue(contactService.updateLastName("ID123", "Smith"));
        assertEquals("Smith", contactService.getContact("ID123").getLastName());

        assertFalse(contactService.updateLastName("NONEXISTENT", "Doe"));
    }

    // Updates phone; validates missing contact and invalid phone
    @Test
    void testUpdatePhone() {
        contactService.addContact(testContact);

        assertTrue(contactService.updatePhone("ID123", "0987654321"));
        assertEquals("0987654321", contactService.getContact("ID123").getPhone());

        assertFalse(contactService.updatePhone("NONEXISTENT", "1234567890"));

        assertThrows(IllegalArgumentException.class,
                () -> contactService.getContact("ID123").setPhone("123"));
    }

    // Updates address; validates missing contact
    @Test
    void testUpdateAddress() {
        contactService.addContact(testContact);

        String newAddress = "789 Pine Rd, Apt 2B";
        assertTrue(contactService.updateAddress("ID123", newAddress));
        assertEquals(newAddress, contactService.getContact("ID123").getAddress());

        assertFalse(contactService.updateAddress("NONEXISTENT", "123 Main St"));
    }

    // Retrieves existing and missing contacts
    @Test
    void testGetContact() {
        contactService.addContact(testContact);

        Contact retrieved = contactService.getContact("ID123");
        assertNotNull(retrieved);
        assertEquals("John", retrieved.getFirstName());
        assertEquals("Doe", retrieved.getLastName());

        assertNull(contactService.getContact("NONEXISTENT"));
    }

    // Tracks contact count across add/delete operations
    @Test
    void testGetContactCount() {
        assertEquals(0, contactService.getContactCount());

        contactService.addContact(testContact);
        assertEquals(1, contactService.getContactCount());

        Contact anotherContact = new Contact("ID456", "Jane", "Smith", "0987654321", "456 Oak Ave");
        contactService.addContact(anotherContact);
        assertEquals(2, contactService.getContactCount());

        contactService.deleteContact("ID123");
        assertEquals(1, contactService.getContactCount());
    }
}
