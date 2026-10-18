import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ContactServiceTest {

    @Test
    public void testAddContactSuccess() {
        ContactService service = new ContactService();
        Contact contact = new Contact("1", "Jane", "Smith", "9876543210", "456 Oak Ave");
        assertTrue(service.addContact(contact));
    }

    @Test
    public void testAddDuplicateContactIdFails() {
        ContactService service = new ContactService();
        Contact contact1 = new Contact("1", "Jane", "Smith", "9876543210", "456 Oak Ave");
        Contact contact2 = new Contact("1", "Tom", "Brown", "1112223333", "789 Pine Rd");
        
        service.addContact(contact1);
        assertFalse(service.addContact(contact2)); // Should fail because ID "1" already exists
    }

    @Test
    public void testDeleteContact() {
        ContactService service = new ContactService();
        Contact contact = new Contact("1", "Jane", "Smith", "9876543210", "456 Oak Ave");
        service.addContact(contact);
        
        assertTrue(service.deleteContact("1"));
        assertFalse(service.deleteContact("1")); // Second time should fail because it's gone
    }

    @Test
    public void testUpdateContactFields() {
        ContactService service = new ContactService();
        Contact contact = new Contact("1", "Jane", "Smith", "9876543210", "456 Oak Ave");
        service.addContact(contact);
        
        assertTrue(service.updateFirstName("1", "Janet"));
        assertTrue(service.updateLastName("1", "Jones"));
        assertTrue(service.updatePhone("1", "0000000000"));
        assertTrue(service.updateAddress("1", "New Address St"));
        
        // Verify changes stuck
        Contact updated = service.getContacts().get("1");
        assertEquals("Janet", updated.getFirstName());
        assertEquals("Jones", updated.getLastName());
    }
}