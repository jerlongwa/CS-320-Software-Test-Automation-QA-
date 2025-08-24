package ContactService;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for the Contact class
 */
class ContactTest {

    // Verifies that a contact with valid details is created successfully and all
    // fields match
    @Test
    void testContactCreation() {
        Contact contact = new Contact("ID123", "John", "Doe", "1234567890", "123 Main St");
        assertNotNull(contact);
        assertEquals("ID123", contact.getContactId());
        assertEquals("John", contact.getFirstName());
        assertEquals("Doe", contact.getLastName());
        assertEquals("1234567890", contact.getPhone());
        assertEquals("123 Main St", contact.getAddress());
    }

    // Ensures that creating a contact with a null or too-long ID throws an
    // exception
    @Test
    void testContactIdValidation() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact(null, "John", "Doe", "1234567890", "123 Main St"));

        assertThrows(IllegalArgumentException.class,
                () -> new Contact("ID1234567890", "John", "Doe", "1234567890", "123 Main St"));
    }

    // Ensures that creating a contact with a null or too-long first name throws an
    // exception
    @Test
    void testFirstNameValidation() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("ID123", null, "Doe", "1234567890", "123 Main St"));

        assertThrows(IllegalArgumentException.class,
                () -> new Contact("ID123", "JohnathanDoe", "Doe", "1234567890", "123 Main St"));
    }

    // Ensures that creating a contact with a null or too-long last name throws an
    // exception
    @Test
    void testLastNameValidation() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("ID123", "John", null, "1234567890", "123 Main St"));

        assertThrows(IllegalArgumentException.class,
                () -> new Contact("ID123", "John", "DoeDoeDoeDoe", "1234567890", "123 Main St"));
    }

    // Ensures that creating a contact with a null, invalid length, or non-digit
    // phone number throws an exception
    @Test
    void testPhoneValidation() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("ID123", "John", "Doe", null, "123 Main St"));

        assertThrows(IllegalArgumentException.class,
                () -> new Contact("ID123", "John", "Doe", "12345", "123 Main St"));

        assertThrows(IllegalArgumentException.class,
                () -> new Contact("ID123", "John", "Doe", "123-456-7890", "123 Main St"));
    }

    // Ensures that creating a contact with a null or too-long address throws an
    // exception
    @Test
    void testAddressValidation() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("ID123", "John", "Doe", "1234567890", null));

        String longAddress = "123 Main Street, Apartment 4B, Building C, Cityville";
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("ID123", "John", "Doe", "1234567890", longAddress));
    }

    // Verifies that setters update fields correctly for valid input and throw
    // exceptions for invalid input
    @Test
    void testSetters() {
        Contact contact = new Contact("ID123", "John", "Doe", "1234567890", "123 Main St");

        // Valid updates
        contact.setFirstName("Jane");
        assertEquals("Jane", contact.getFirstName());

        contact.setLastName("Smith");
        assertEquals("Smith", contact.getLastName());

        contact.setPhone("0987654321");
        assertEquals("0987654321", contact.getPhone());

        contact.setAddress("456 Oak Ave");
        assertEquals("456 Oak Ave", contact.getAddress());

        // Invalid updates
        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("123"));
        assertThrows(IllegalArgumentException.class, () -> contact.setAddress(null));
    }
}
