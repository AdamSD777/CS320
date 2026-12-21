/* By Adam Denny
 * For SNHU
 * CS-320
 */

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ContactServiceTest {

    private ContactService service;

    @BeforeEach
    void setUp() {
        service = new ContactService();
    }

    private Contact contact(String id) {
        return new Contact(id, "John", "Smith", "5551234567", "123 Main Street");
    }

    // ---- Add ----

    @Test
    void addContactStoresContact() {
        Contact c = contact("A1");
        service.addContact(c);
        assertSame(c, service.getContact("A1"));
    }

    @Test
    void addMultipleContactsWithUniqueIds() {
        service.addContact(contact("A1"));
        service.addContact(contact("A2"));
        assertEquals("A1", service.getContact("A1").getContactId());
        assertEquals("A2", service.getContact("A2").getContactId());
    }

    @Test
    void addDuplicateIdThrows() {
        service.addContact(contact("A1"));
        assertThrows(IllegalArgumentException.class,
                () -> service.addContact(contact("A1")));
    }

    @Test
    void addNullContactThrows() {
        assertThrows(IllegalArgumentException.class, () -> service.addContact(null));
    }

    // ---- Delete ----

    @Test
    void deleteContactRemovesContact() {
        service.addContact(contact("A1"));
        service.deleteContact("A1");
        assertThrows(IllegalArgumentException.class, () -> service.getContact("A1"));
    }

    @Test
    void deleteOnlyRemovesRequestedContact() {
        service.addContact(contact("A1"));
        service.addContact(contact("A2"));
        service.deleteContact("A1");
        assertEquals("A2", service.getContact("A2").getContactId());
    }

    @Test
    void deleteUnknownIdThrows() {
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact("nope"));
    }

    @Test
    void deleteNullIdThrows() {
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact(null));
    }

    @Test
    void idCanBeReusedAfterDelete() {
        service.addContact(contact("A1"));
        service.deleteContact("A1");
        assertDoesNotThrow(() -> service.addContact(contact("A1")));
    }

    // ---- Update ----

    @Test
    void updateContactChangesAllUpdatableFields() {
        service.addContact(contact("A1"));
        service.updateContact("A1", "Jane", "Doe", "9998887777", "45 Oak Ave");
        Contact c = service.getContact("A1");
        assertEquals("A1", c.getContactId());
        assertEquals("Jane", c.getFirstName());
        assertEquals("Doe", c.getLastName());
        assertEquals("9998887777", c.getPhone());
        assertEquals("45 Oak Ave", c.getAddress());
    }

    @Test
    void updateUnknownIdThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> service.updateContact("nope", "Jane", "Doe", "9998887777", "45 Oak Ave"));
    }

    @Test
    void updateWithInvalidValueThrowsAndLeavesContactUnchanged() {
        service.addContact(contact("A1"));
        // Valid first name, invalid phone: nothing should be applied.
        assertThrows(IllegalArgumentException.class,
                () -> service.updateContact("A1", "Jane", "Doe", "123", "45 Oak Ave"));
        Contact c = service.getContact("A1");
        assertEquals("John", c.getFirstName());
        assertEquals("Smith", c.getLastName());
        assertEquals("5551234567", c.getPhone());
        assertEquals("123 Main Street", c.getAddress());
    }

    @Test
    void updateWithNullValueThrows() {
        service.addContact(contact("A1"));
        assertThrows(IllegalArgumentException.class,
                () -> service.updateContact("A1", null, "Doe", "9998887777", "45 Oak Ave"));
    }

    // ---- Get ----

    @Test
    void getUnknownOrNullIdThrows() {
        assertThrows(IllegalArgumentException.class, () -> service.getContact("nope"));
        assertThrows(IllegalArgumentException.class, () -> service.getContact(null));
    }
}
