/*
 * ContactTest.java
 * CS 320 Project One
 * Author: Noah Kersey
 *
 * JUnit 5 tests verifying the five Contact class requirements.
 */
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

public class ContactTest {

    private Contact validContact() {
        return new Contact("1234567890", "Noah", "Kersey", "3865551234", "123 Main St Jasper FL");
    }

    @Test
    @DisplayName("A valid contact is created with all fields set")
    void testValidContactCreated() {
        Contact c = validContact();
        assertEquals("1234567890", c.getContactId());
        assertEquals("Noah", c.getFirstName());
        assertEquals("Kersey", c.getLastName());
        assertEquals("3865551234", c.getPhone());
        assertEquals("123 Main St Jasper FL", c.getAddress());
    }

    @Test
    @DisplayName("Copy constructor copies every field")
    void testCopyConstructor() {
        Contact original = validContact();
        Contact copy = new Contact(original);
        assertEquals(original.getContactId(), copy.getContactId());
        assertEquals(original.getFirstName(), copy.getFirstName());
        assertEquals(original.getLastName(), copy.getLastName());
        assertEquals(original.getPhone(), copy.getPhone());
        assertEquals(original.getAddress(), copy.getAddress());
    }

    // Requirement 1: contact ID required, max 10 characters, not null, not updatable
    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"12345678901"})
    @DisplayName("Contact ID must not be null and must be 10 characters or fewer")
    void testInvalidContactId(String contactId) {
        assertThrows(IllegalArgumentException.class,
            () -> new Contact(contactId, "Noah", "Kersey", "3865551234", "123 Main St"));
    }

    @Test
    @DisplayName("Contact ID of exactly 10 characters is accepted")
    void testContactIdExactlyTen() {
        Contact c = new Contact("1234567890", "Noah", "Kersey", "3865551234", "123 Main St");
        assertEquals("1234567890", c.getContactId());
        assertEquals(10, c.getContactId().length());
    }

    @Test
    @DisplayName("Contact ID has no setter and cannot be updated")
    void testContactIdNotUpdatable() {
        boolean hasSetter = false;
        for (java.lang.reflect.Method m : Contact.class.getMethods()) {
            if (m.getName().equals("setContactId")) {
                hasSetter = true;
            }
        }
        assertEquals(false, hasSetter);
    }

    // Requirement 2: firstName required, max 10 characters, not null
    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"Christopher"})
    @DisplayName("First name must not be null and must be 10 characters or fewer")
    void testInvalidFirstName(String firstName) {
        assertThrows(IllegalArgumentException.class,
            () -> new Contact("1", firstName, "Kersey", "3865551234", "123 Main St"));
    }

    @Test
    @DisplayName("First name of exactly 10 characters is accepted")
    void testFirstNameExactlyTen() {
        Contact c = new Contact("1", "Alexandria", "Kersey", "3865551234", "123 Main St");
        assertEquals("Alexandria", c.getFirstName());
    }

    // Requirement 3: lastName required, max 10 characters, not null
    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"Kerseyville"})
    @DisplayName("Last name must not be null and must be 10 characters or fewer")
    void testInvalidLastName(String lastName) {
        assertThrows(IllegalArgumentException.class,
            () -> new Contact("1", "Noah", lastName, "3865551234", "123 Main St"));
    }

    @Test
    @DisplayName("Last name of exactly 10 characters is accepted")
    void testLastNameExactlyTen() {
        Contact c = new Contact("1", "Noah", "Alexandria", "3865551234", "123 Main St");
        assertEquals("Alexandria", c.getLastName());
        assertEquals(10, c.getLastName().length());
    }

    // Requirement 4: phone required, exactly 10 digits, not null
    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"386555123", "38655512345", "386-555-12", "abcdefghij", "386555123A"})
    @DisplayName("Phone must not be null and must be exactly 10 digits")
    void testInvalidPhone(String phone) {
        assertThrows(IllegalArgumentException.class,
            () -> new Contact("1", "Noah", "Kersey", phone, "123 Main St"));
    }

    // Requirement 5: address required, max 30 characters, not null
    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"1234567890123456789012345678901"})
    @DisplayName("Address must not be null and must be 30 characters or fewer")
    void testInvalidAddress(String address) {
        assertThrows(IllegalArgumentException.class,
            () -> new Contact("1", "Noah", "Kersey", "3865551234", address));
    }

    @Test
    @DisplayName("Address of exactly 30 characters is accepted")
    void testAddressExactlyThirty() {
        Contact c = new Contact("1", "Noah", "Kersey", "3865551234",
            "123456789012345678901234567890");
        assertEquals(30, c.getAddress().length());
    }

    // Setters enforce the same rules on update
    @Test
    @DisplayName("setFirstName updates a valid first name")
    void testSetFirstNameValid() {
        Contact c = validContact();
        c.setFirstName("Jane");
        assertEquals("Jane", c.getFirstName());
    }

    @Test
    @DisplayName("setLastName updates a valid last name")
    void testSetLastNameValid() {
        Contact c = validContact();
        c.setLastName("Doe");
        assertEquals("Doe", c.getLastName());
    }

    @Test
    @DisplayName("setPhone updates a valid 10-digit phone number")
    void testSetPhoneValid() {
        Contact c = validContact();
        c.setPhone("2295550000");
        assertEquals("2295550000", c.getPhone());
    }

    @Test
    @DisplayName("setAddress updates a valid address")
    void testSetAddressValid() {
        Contact c = validContact();
        c.setAddress("456 Oak Ave Valdosta GA");
        assertEquals("456 Oak Ave Valdosta GA", c.getAddress());
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"Christopher"})
    @DisplayName("setFirstName rejects a null or over-length first name")
    void testSetFirstNameInvalid(String firstName) {
        Contact c = validContact();
        assertThrows(IllegalArgumentException.class, () -> c.setFirstName(firstName));
        assertEquals("Noah", c.getFirstName());
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"Kerseyville"})
    @DisplayName("setLastName rejects a null or over-length last name")
    void testSetLastNameInvalid(String lastName) {
        Contact c = validContact();
        assertThrows(IllegalArgumentException.class, () -> c.setLastName(lastName));
        assertEquals("Kersey", c.getLastName());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"12345", "386-555-12"})
    @DisplayName("setPhone rejects a null or invalid phone number")
    void testSetPhoneInvalid(String phone) {
        Contact c = validContact();
        assertThrows(IllegalArgumentException.class, () -> c.setPhone(phone));
        assertEquals("3865551234", c.getPhone());
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"1234567890123456789012345678901"})
    @DisplayName("setAddress rejects a null or over-length address")
    void testSetAddressInvalid(String address) {
        Contact c = validContact();
        assertThrows(IllegalArgumentException.class, () -> c.setAddress(address));
        assertEquals("123 Main St Jasper FL", c.getAddress());
    }
}
