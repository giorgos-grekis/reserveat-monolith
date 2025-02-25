package gr.aueb.reserveat.contacts;

import gr.aueb.resreveat.contacts.EmailAddress;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class EmailAddressTest {

    @Test
    void testConstructorAndGetAddress() {
        EmailAddress email = new EmailAddress("test@example.com");
        assertEquals("test@example.com", email.getEmailAddress());
    }

    @Test
    void testSetAddress_ValidEmail() {
        EmailAddress email = new EmailAddress("old@example.com");
        assertTrue(email.setEmailAddress("new@example.com"));
        assertEquals("new@example.com", email.getEmailAddress());
    }

    @Test
    void testSetAddress_InvalidEmail() {
        EmailAddress email = new EmailAddress("valid@example.com");
        assertFalse(email.setEmailAddress("invalid-email"));
        assertEquals("valid@example.com", email.getEmailAddress());
    }

    @Test
    void testEquals_SameObject() {
        EmailAddress email = new EmailAddress("test@example.com");
        assertTrue(email.equals(email));
    }

    @Test
    void testEquals_NullObject() {
        EmailAddress email = new EmailAddress("test@example.com");
        assertFalse(email.equals(null));
    }

    @Test
    void testEquals_DifferentClass() {
        EmailAddress email = new EmailAddress("test@example.com");
        assertFalse(email.equals("test@example.com"));
    }

    @Test
    void testEquals_DifferentEmails() {
        EmailAddress email1 = new EmailAddress("test1@example.com");
        EmailAddress email2 = new EmailAddress("test2@example.com");
        assertFalse(email1.equals(email2));
    }

    @Test
    void testEquals_SameEmails() {
        EmailAddress email1 = new EmailAddress("test@example.com");
        EmailAddress email2 = new EmailAddress("test@example.com");
        assertTrue(email1.equals(email2));
    }

    @Test
    void testHashCode_ValidEmail() {
        EmailAddress email = new EmailAddress("test@example.com");
        assertEquals("test@example.com".hashCode(), email.hashCode());
    }

    @Test
    void testToString() {
        EmailAddress email = new EmailAddress("test@example.com");
        assertEquals("test@example.com", email.toString());
    }
}
