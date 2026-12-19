/*
 * Contact.java
 * CS 320 Project One
 * Author: Noah Kersey
 *
 * Represents a single contact. All fields are validated when the
 * contact is created and whenever an updatable field is changed.
 * The contact ID is final and cannot be updated.
 */
import java.util.regex.Pattern;

public class Contact {

    private static final int MAX_ID_LENGTH = 10;
    private static final int MAX_NAME_LENGTH = 10;
    private static final int MAX_ADDRESS_LENGTH = 30;
    private static final Pattern PHONE_PATTERN = Pattern.compile("^\\d{10}$");

    private final String contactId;
    private String firstName;
    private String lastName;
    private String phone;
    private String address;

    public Contact(String contactId, String firstName, String lastName,
                   String phone, String address) {
        validateContactId(contactId);
        this.contactId = contactId;
        setFirstName(firstName);
        setLastName(lastName);
        setPhone(phone);
        setAddress(address);
    }

    /** Creates a defensive copy of an existing contact. */
    public Contact(Contact other) {
        this(other.contactId, other.firstName, other.lastName, other.phone, other.address);
    }

    // The contact ID has a getter only, so it cannot be updated.
    public String getContactId() {
        return contactId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getPhone() {
        return phone;
    }

    public String getAddress() {
        return address;
    }

    public void setFirstName(String firstName) {
        validateFirstName(firstName);
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        validateLastName(lastName);
        this.lastName = lastName;
    }

    public void setPhone(String phone) {
        validatePhone(phone);
        this.phone = phone;
    }

    public void setAddress(String address) {
        validateAddress(address);
        this.address = address;
    }

    private static void validateContactId(String contactId) {
        if (contactId == null || contactId.length() > MAX_ID_LENGTH) {
            throw new IllegalArgumentException(
                "Contact ID must not be null and must be 10 characters or fewer.");
        }
    }

    private static void validateFirstName(String firstName) {
        if (firstName == null || firstName.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException(
                "First name must not be null and must be 10 characters or fewer.");
        }
    }

    private static void validateLastName(String lastName) {
        if (lastName == null || lastName.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException(
                "Last name must not be null and must be 10 characters or fewer.");
        }
    }

    private static void validatePhone(String phone) {
        if (phone == null || !PHONE_PATTERN.matcher(phone).matches()) {
            throw new IllegalArgumentException(
                "Phone must not be null and must be exactly 10 digits.");
        }
    }

    private static void validateAddress(String address) {
        if (address == null || address.length() > MAX_ADDRESS_LENGTH) {
            throw new IllegalArgumentException(
                "Address must not be null and must be 30 characters or fewer.");
        }
    }
}
