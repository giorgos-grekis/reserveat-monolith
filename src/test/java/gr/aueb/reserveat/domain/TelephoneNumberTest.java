package gr.aueb.reserveat.domain;

import gr.aueb.resreveat.contacts.TelephoneNumber;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class TelephoneNumberTest {

    @Test
    public void createValidTelephoneNumber() {
        TelephoneNumber telephoneNumber = new TelephoneNumber("99112233", "CY");

        assertEquals("99112233", telephoneNumber.getTelephoneNumber());
    }

    @Test
    public void testValidPhoneNumber() {
        String phoneNumber = "6911223344";
        TelephoneNumber telephoneNumber = new TelephoneNumber();
        telephoneNumber.setTelephoneNumber(phoneNumber);

        assertEquals(phoneNumber, telephoneNumber.getTelephoneNumber());
    }

    @Test
    public void testValidPhoneNumberCountryCode(){
        String phoneNumber = "99112233";
        TelephoneNumber telephoneNumber = new TelephoneNumber();
        telephoneNumber.setTelephoneNumberCountryCode(phoneNumber, "cy");

        assertEquals(phoneNumber, telephoneNumber.getTelephoneNumber());
    }

//    @Test
//    public void testInvalidPhoneNumber() {
//        TelephoneNumber telephoneNumber = new TelephoneNumber();
//
//        assertThrows(IllegalArgumentException.class, () -> telephoneNumber.setTelephoneNumberCountryCode("6911223344", "CY"));
//        assertThrows(IllegalArgumentException.class, () -> telephoneNumber.setTelephoneNumberCountryCode("6911223344", "invalid country code"));
//        assertThrows(IllegalArgumentException.class, () -> telephoneNumber.setTelephoneNumber("1234"));
//        assertThrows(IllegalArgumentException.class, () -> telephoneNumber.setTelephoneNumber("AA"));
//    }
}
