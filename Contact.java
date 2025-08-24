package ContactService;

/**
 * Represents a contact with an ID, name, phone, and address.
 */
public class Contact {
    private final String contactId;
    private String firstName;
    private String lastName;
    private String phone;
    private String address;

    /**
     * Creates a new contact.
     * 
     * @param contactId Unique ID (max 10 chars, not null)
     * @param firstName First name (max 10 chars, not null)
     * @param lastName  Last name (max 10 chars, not null)
     * @param phone     Phone (exactly 10 digits, not null)
     * @param address   Address (max 30 chars, not null)
     * @throws IllegalArgumentException if any parameter is invalid
     */
    public Contact(String contactId, String firstName, String lastName, String phone, String address) {
        validateContactId(contactId);
        validateFirstName(firstName);
        validateLastName(lastName);
        validatePhone(phone);
        validateAddress(address);
        this.contactId = contactId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.address = address;
    }

    // Returns contact ID
    public String getContactId() {
        return contactId;
    }

    // Returns first name
    public String getFirstName() {
        return firstName;
    }

    // Returns last name
    public String getLastName() {
        return lastName;
    }

    // Returns phone number
    public String getPhone() {
        return phone;
    }

    // Returns address
    public String getAddress() {
        return address;
    }

    // Updates the first name
    public void setFirstName(String firstName) {
        validateFirstName(firstName);
        this.firstName = firstName;
    }

    // Updates the last name
    public void setLastName(String lastName) {
        validateLastName(lastName);
        this.lastName = lastName;
    }

    // Updates the phone number
    public void setPhone(String phone) {
        validatePhone(phone);
        this.phone = phone;
    }

    // Updates the address
    public void setAddress(String address) {
        validateAddress(address);
        this.address = address;
    }

    // Validates contact ID
    private void validateContactId(String contactId) {
        if (contactId == null || contactId.length() > 10)
            throw new IllegalArgumentException("Invalid contact ID");
    }

    // Validates first name
    private void validateFirstName(String firstName) {
        if (firstName == null || firstName.length() > 10)
            throw new IllegalArgumentException("Invalid first name");
    }

    // Validates last name
    private void validateLastName(String lastName) {
        if (lastName == null || lastName.length() > 10)
            throw new IllegalArgumentException("Invalid last name");
    }

    // Validates phone number
    private void validatePhone(String phone) {
        if (phone == null || phone.length() != 10 || !phone.matches("\\d{10}"))
            throw new IllegalArgumentException("Invalid phone number");
    }

    // Validates address
    private void validateAddress(String address) {
        if (address == null || address.length() > 30)
            throw new IllegalArgumentException("Invalid address");
    }

    // Returns a string representation
    @Override
    public String toString() {
        return "Contact{" +
                "contactId='" + contactId + '\'' +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", phone='" + phone + '\'' +
                ", address='" + address + '\'' +
                '}';
    }
}
