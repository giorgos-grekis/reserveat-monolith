package gr.aueb.reserveat.contacts;

import gr.aueb.resreveat.contacts.EmailAddress;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class EmailAddressTest {

    @Test
    void testConstructorAndGetAddress() {
        EmailAddress email = new EmailAddress("test@example.com");
        assertEquals("test@example.com", email.getAddress());
    }

    @Test
    void testSetAddress_ValidEmail() {
        EmailAddress email = new EmailAddress("old@example.com");
        assertTrue(email.setAddress("new@example.com"));
        assertEquals("new@example.com", email.getAddress());
    }

    @Test
    void testSetAddress_InvalidEmail() {
        EmailAddress email = new EmailAddress("valid@example.com");
        assertFalse(email.setAddress("invalid-email"));
        assertEquals("valid@example.com", email.getAddress());
    }

    @Test
    void testEquals_SameObject() {
        EmailAddress email = new EmailAddress("test@example.com");
        assertEquals(email, email);
    }

    @Test
    void testEquals_NullObject() {
        EmailAddress email = new EmailAddress("test@example.com");
        assertNotEquals(null, email);
    }

    @Test
    void testEquals_DifferentClass() {
        EmailAddress email = new EmailAddress("test@example.com");
        assertNotEquals("test@example.com", email);
    }

    @Test
    void testEquals_DifferentEmails() {
        EmailAddress email1 = new EmailAddress("test1@example.com");
        EmailAddress email2 = new EmailAddress("test2@example.com");
        assertNotEquals(email1, email2);
    }

    @Test
    void testEquals_SameEmails() {
        EmailAddress email1 = new EmailAddress("test@example.com");
        EmailAddress email2 = new EmailAddress("test@example.com");
        assertEquals(email1, email2);
    }

    @Test
    void testEquals_BothEmailsNull() {
        EmailAddress email1 = new EmailAddress(null);
        EmailAddress email2 = new EmailAddress(null);
        assertEquals(email1, email2);
    }

    @Test
    void testEquals_OneEmailNull() {
        EmailAddress email1 = new EmailAddress(null);
        EmailAddress email2 = new EmailAddress("test@example.com");
        assertNotEquals(email1, email2);
    }

    @Test
    void testHashCode_NullEmail() {
        EmailAddress email = new EmailAddress(null);
        assertEquals(0, email.hashCode());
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
