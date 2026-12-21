/* By Adam Denny
 * For SNHU
 * CS-320
 */

import java.util.HashMap;
import java.util.Map;

public class ContactService {

    private final Map<String, Contact> contacts = new HashMap<>();

    //Adds a contact. Throws if the contact is null or its ID already exists.
    public void addContact(Contact contact) {
        if (contact == null) {
            throw new IllegalArgumentException("Contact must not be null");
        }
        if (contacts.containsKey(contact.getContactId())) {
            throw new IllegalArgumentException(
                    "Contact ID already exists: " + contact.getContactId());
        }
        contacts.put(contact.getContactId(), contact);
    }

    //Deletes the contact with the given ID. Throws if no such contact exists.
    public void deleteContact(String contactId) {
        if (contactId == null || contacts.remove(contactId) == null) {
            throw new IllegalArgumentException("Contact not found: " + contactId);
        }
    }

    //Updates firstName, lastName, phone, and address for the given ID.
    public void updateContact(String contactId, String firstName, String lastName,
                              String phone, String address) {
        Contact contact = getContact(contactId);

        String validFirst = Contact.validateFirstName(firstName);
        String validLast = Contact.validateLastName(lastName);
        String validPhone = Contact.validatePhone(phone);
        String validAddress = Contact.validateAddress(address);

        contact.setFirstName(validFirst);
        contact.setLastName(validLast);
        contact.setPhone(validPhone);
        contact.setAddress(validAddress);
    }

    //Returns the contact with the given ID.
    public Contact getContact(String contactId) {
        Contact contact = (contactId == null) ? null : contacts.get(contactId);
        if (contact == null) {
            throw new IllegalArgumentException("Contact not found: " + contactId);
        }
        return contact;
    }
}
