/*
 * ContactServiceTest.java
 * CS 320 Project One
 * Author: Noah Kersey
 *
 * JUnit 5 tests verifying the three ContactService requirements:
 * add with unique ID, delete by ID, and update fields by ID.
 */
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.NoSuchElementException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

public class ContactServiceTest {

    private ContactService service;

    @BeforeEach
    void setUp() {
        service = new ContactService();
        service.addContact(new Contact("C001", "Noah", "Kersey", "3865551234", "123 Main St Jasper FL"));
    }

    // Requirement 1: add contacts with a unique ID
    @Test
    @DisplayName("A contact with a unique ID can be added")
    void testAddContact() {
        service.addContact(new Contact("C002", "Jane", "Doe", "2295550000", "456 Oak Ave"));
        assertNotNull(service.getContact("C002"));
        assertEquals("Jane", service.getContact("C002").getFirstName());
    }

    @Test
    @DisplayName("Adding a contact with a duplicate ID throws IllegalArgumentException")
    void testAddDuplicateIdFails() {
        assertThrows(IllegalArgumentException.class,
            () -> service.addContact(new Contact("C001", "Jane", "Doe", "2295550000", "456 Oak Ave")));
        assertEquals("Noah", service.getContact("C001").getFirstName());
    }

    @Test
    @DisplayName("Adding a null contact throws IllegalArgumentException")
    void testAddNullContactFails() {
        assertThrows(IllegalArgumentException.class, () -> service.addContact(null));
    }

    // Requirement 2: delete contacts per contact ID
    @Test
    @DisplayName("A contact can be deleted by ID")
    void testDeleteContact() {
        service.deleteContact("C001");
        assertNull(service.getContact("C001"));
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"NOPE"})
    @DisplayName("Deleting a missing or null ID throws NoSuchElementException")
    void testDeleteMissingIdFails(String contactId) {
        assertThrows(NoSuchElementException.class, () -> service.deleteContact(contactId));
    }

    // Requirement 3: update firstName, lastName, number, and address per contact ID
    @Test
    @DisplayName("First name can be updated by contact ID")
    void testUpdateFirstName() {
        service.updateFirstName("C001", "Oxi");
        assertEquals("Oxi", service.getContact("C001").getFirstName());
    }

    @Test
    @DisplayName("Last name can be updated by contact ID")
    void testUpdateLastName() {
        service.updateLastName("C001", "Smith");
        assertEquals("Smith", service.getContact("C001").getLastName());
    }

    @Test
    @DisplayName("Phone can be updated by contact ID")
    void testUpdatePhone() {
        service.updatePhone("C001", "2295559999");
        assertEquals("2295559999", service.getContact("C001").getPhone());
    }

    @Test
    @DisplayName("Address can be updated by contact ID")
    void testUpdateAddress() {
        service.updateAddress("C001", "789 Pine Rd Valdosta GA");
        assertEquals("789 Pine Rd Valdosta GA", service.getContact("C001").getAddress());
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"NOPE"})
    @DisplayName("Updating any field with a missing or null ID throws NoSuchElementException")
    void testUpdateMissingIdFails(String contactId) {
        assertThrows(NoSuchElementException.class, () -> service.updateFirstName(contactId, "Oxi"));
        assertThrows(NoSuchElementException.class, () -> service.updateLastName(contactId, "Smith"));
        assertThrows(NoSuchElementException.class, () -> service.updatePhone(contactId, "2295559999"));
        assertThrows(NoSuchElementException.class, () -> service.updateAddress(contactId, "789 Pine Rd"));
    }

    @Test
    @DisplayName("Updating first name with an invalid value leaves the original name unchanged")
    void testUpdateInvalidFirstNameFails() {
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("C001", "Christopher"));
        assertEquals("Noah", service.getContact("C001").getFirstName());
    }

    @Test
    @DisplayName("Updating last name with a null value leaves the original name unchanged")
    void testUpdateInvalidLastNameFails() {
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("C001", null));
        assertEquals("Kersey", service.getContact("C001").getLastName());
    }

    @Test
    @DisplayName("Updating phone with an invalid value leaves the original phone unchanged")
    void testUpdateInvalidPhoneFails() {
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("C001", "123"));
        assertEquals("3865551234", service.getContact("C001").getPhone());
    }

    @Test
    @DisplayName("Updating address with an over-length value leaves the original address unchanged")
    void testUpdateInvalidAddressFails() {
        assertThrows(IllegalArgumentException.class,
            () -> service.updateAddress("C001", "1234567890123456789012345678901"));
        assertEquals("123 Main St Jasper FL", service.getContact("C001").getAddress());
    }

    @Test
    @DisplayName("Mutating a contact returned by getContact does not change the stored contact")
    void testGetReturnsDefensiveCopy() {
        Contact copy = service.getContact("C001");
        copy.setFirstName("Changed");
        copy.setLastName("Changed");
        copy.setPhone("0000000000");
        copy.setAddress("Changed address");
        Contact stored = service.getContact("C001");
        assertEquals("Noah", stored.getFirstName());
        assertEquals("Kersey", stored.getLastName());
        assertEquals("3865551234", stored.getPhone());
        assertEquals("123 Main St Jasper FL", stored.getAddress());
    }

    @Test
    @DisplayName("Mutating a contact after addContact does not change the stored contact")
    void testAddStoresDefensiveCopy() {
        Contact original = new Contact("C003", "Jane", "Doe", "2295550000", "456 Oak Ave");
        service.addContact(original);
        original.setFirstName("Changed");
        assertEquals("Jane", service.getContact("C003").getFirstName());
    }
}
