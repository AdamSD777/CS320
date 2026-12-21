/* By Adam Denny
 * For SNHU
 * CS-320
 */

// Represents a single contact.
public class Contact {

    static final int ID_MAX_LENGTH = 10;
    static final int NAME_MAX_LENGTH = 10;
    static final int PHONE_LENGTH = 10;
    static final int ADDRESS_MAX_LENGTH = 30;

    private final String contactId;
    private String firstName;
    private String lastName;
    private String phone;
    private String address;

    public Contact(String contactId, String firstName, String lastName,
                   String phone, String address) {
        this.contactId = validateId(contactId);
        this.firstName = validateFirstName(firstName);
        this.lastName = validateLastName(lastName);
        this.phone = validatePhone(phone);
        this.address = validateAddress(address);
    }

    //Validation helpers (each returns the value if valid)
    static String validateId(String id) {
        return validateMaxLength(id, ID_MAX_LENGTH, "Contact ID");
    }

    static String validateFirstName(String value) {
        return validateMaxLength(value, NAME_MAX_LENGTH, "First name");
    }

    static String validateLastName(String value) {
        return validateMaxLength(value, NAME_MAX_LENGTH, "Last name");
    }

    static String validatePhone(String value) {
        if (value == null) {
            throw new IllegalArgumentException("Phone must not be null");
        }
        if (!value.matches("[0-9]{" + PHONE_LENGTH + "}")) {
            throw new IllegalArgumentException(
                    "Phone must be exactly " + PHONE_LENGTH + " digits");
        }
        return value;
    }

    static String validateAddress(String value) {
        return validateMaxLength(value, ADDRESS_MAX_LENGTH, "Address");
    }

    private static String validateMaxLength(String value, int max, String label) {
        if (value == null) {
            throw new IllegalArgumentException(label + " must not be null");
        }
        if (value.length() > max) {
            throw new IllegalArgumentException(
                    label + " must not be longer than " + max + " characters");
        }
        return value;
    }

    //Getters

    public String getContactId() { return contactId; }
    public String getFirstName() { return firstName; }
    public String getLastName()  { return lastName; }
    public String getPhone()     { return phone; }
    public String getAddress()   { return address; }

    //Setters

    public void setFirstName(String firstName) {
        this.firstName = validateFirstName(firstName);
    }

    public void setLastName(String lastName) {
        this.lastName = validateLastName(lastName);
    }

    public void setPhone(String phone) {
        this.phone = validatePhone(phone);
    }

    public void setAddress(String address) {
        this.address = validateAddress(address);
    }
}
