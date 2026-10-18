import java.util.HashMap;
import java.util.Map;

public class ContactService {
    private final Map<String, Contact> contacts = new HashMap<>();

    public boolean addContact(Contact contact) {
        if (contact == null || contacts.containsKey(contact.getContactId())) {
            return false;
        }
        contacts.put(contact.getContactId(), contact);
        return true;
    }

    public boolean deleteContact(String contactId) {
        if (!contacts.containsKey(contactId)) {
            return false;
        }
        contacts.remove(contactId);
        return true;
    }

    public boolean updateFirstName(String contactId, String firstName) {
        Contact contact = contacts.get(contactId);
        if (contact == null) return false;
        
        try {
            contact.setFirstName(firstName);
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    public boolean updateLastName(String contactId, String lastName) {
        Contact contact = contacts.get(contactId);
        if (contact == null) return false;
        
        try {
            contact.setLastName(lastName);
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    public boolean updatePhone(String contactId, String phone) {
        Contact contact = contacts.get(contactId);
        if (contact == null) return false;
        
        try {
            contact.setPhone(phone);
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    public boolean updateAddress(String contactId, String address) {
        Contact contact = contacts.get(contactId);
        if (contact == null) return false;
        
        try {
            contact.setAddress(address);
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }
    
    // THIS IS THE METHOD YOUR TEST FILE IS LOOKING FOR
    protected Map<String, Contact> getContacts() {
        return contacts;
    }
}