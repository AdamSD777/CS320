/* By Adam Denny
 * For SNHU
 * CS-320
 */

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ContactTest {

    private static final String ID = "1234567890"; //10 chars
    private static final String PHONE = "5551234567"; //10 chars
    private static final String ADDRESS = "1789 Main St, Hillsborough NJ";

    private Contact valid() {
        return new Contact(ID, "John", "Smith", PHONE, ADDRESS);
    }

    @Test
    void constructorStoresAllFields() {
        Contact c = valid();
        assertEquals(ID, c.getContactId());
        assertEquals("John", c.getFirstName());
        assertEquals("Smith", c.getLastName());
        assertEquals(PHONE, c.getPhone());
        assertEquals(ADDRESS, c.getAddress());
    }

    @Test
    void constructorAcceptsMaximumLengthValues() {
        assertDoesNotThrow(() -> new Contact(
                "1234567890", "ABCDEFGHIJ", "ABCDEFGHIJ", "0123456789",
                "123456789012345678901234567890")); // 30 chars
    }

    //Contact ID
    @Test
    void idNullThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact(null, "John", "Smith", PHONE, ADDRESS));
    }

    @Test
    void idTooLongThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact("12345678901", "John", "Smith", PHONE, ADDRESS));
    }

    //First name
    @Test
    void firstNameNullThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact(ID, null, "Smith", PHONE, ADDRESS));
    }
    @Test
    void firstNameTooLongThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact(ID, "ABCDEFGHIJK", "Smith", PHONE, ADDRESS));
    }

    //Last name

    @Test
    void lastNameNullThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact(ID, "John", null, PHONE, ADDRESS));
    }
    @Test
    void lastNameTooLongThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact(ID, "John", "ABCDEFGHIJK", PHONE, ADDRESS));
    }

    //Phone

    @Test
    void phoneNullThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact(ID, "John", "Smith", null, ADDRESS));
    }
    @Test
    void phoneTooShortThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact(ID, "John", "Smith", "555123456", ADDRESS));
    }
    @Test
    void phoneTooLongThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact(ID, "John", "Smith", "55512345678", ADDRESS));
    }
    @Test
    void phoneWithNonDigitsThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact(ID, "John", "Smith", "555-123-45", ADDRESS));
        assertThrows(IllegalArgumentException.class,
                () -> new Contact(ID, "John", "Smith", "55512345ab", ADDRESS));
    }

    //Adress

    @Test
    void addressNullThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact(ID, "John", "Smith", PHONE, null));
    }
    @Test
    void addressTooLongThrows() {
        assertThrows(IllegalArgumentException.class,
                () -> new Contact(ID, "John", "Smith", PHONE,
                        "1234567890123456789012345678901")); // 31 chars
    }

    //Setters

    @Test
    void settersUpdateFieldsWithValidValues() {
        Contact c = valid();
        c.setFirstName("Jane");
        c.setLastName("Doe");
        c.setPhone("9998887777");
        c.setAddress("45 Oak Ave");
        assertEquals("Jane", c.getFirstName());
        assertEquals("Doe", c.getLastName());
        assertEquals("9998887777", c.getPhone());
        assertEquals("45 Oak Ave", c.getAddress());
    }

    @Test
    void settersRejectInvalidValuesAndKeepOldValue() {
        Contact c = valid();
        assertThrows(IllegalArgumentException.class, () -> c.setFirstName(null));
        assertThrows(IllegalArgumentException.class, () -> c.setLastName("ABCDEFGHIJK"));
        assertThrows(IllegalArgumentException.class, () -> c.setPhone("123"));
        assertThrows(IllegalArgumentException.class, () -> c.setAddress(null));
        assertEquals("John", c.getFirstName());
        assertEquals("Smith", c.getLastName());
        assertEquals(PHONE, c.getPhone());
        assertEquals(ADDRESS, c.getAddress());
    }

    @Test
    void contactIdIsNotUpdatable() {
        assertThrows(NoSuchMethodException.class,
                () -> Contact.class.getMethod("setContactId", String.class));
    }
}
