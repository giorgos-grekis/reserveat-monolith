package gr.aueb.reserveat.domain;

import gr.aueb.resreveat.contacts.Address;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AddressTest {

    @Test
    public void testAddress() {
        Address address = new Address();
        address.setStreet("Street");
        address.setNumber("123");
        address.setCity("City");
        address.setZipCode("ZIP123");
        address.setCountry("Country");

        assertEquals("Street", address.getStreet());
        assertEquals("123", address.getNumber());
        assertEquals("City", address.getCity());
        assertEquals("ZIP123", address.getZipCode().getCode());
        assertEquals("Country", address.getCountry());
    }
}
