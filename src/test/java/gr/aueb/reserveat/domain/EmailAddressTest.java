package gr.aueb.reserveat.domain;

import gr.aueb.resreveat.contacts.EmailAddress;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class EmailAddressTest {

    @Test
    public void createValidEmailAddress() {
        EmailAddress emailAddress = new EmailAddress("test@test.com");

        assertEquals("test@test.com", emailAddress.getEmailAddress());
    }

    @Test
    public void createInvalidEmailAddress() {
        assertThrows(IllegalArgumentException.class, () -> new EmailAddress(""));
        assertThrows(IllegalArgumentException.class, () -> new EmailAddress("invalid email address"));
        assertThrows(NullPointerException.class, () -> new EmailAddress(null));
    }
}
