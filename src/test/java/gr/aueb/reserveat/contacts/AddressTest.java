package gr.aueb.reserveat.contacts;

import gr.aueb.resreveat.contacts.Address;
import gr.aueb.resreveat.contacts.ZipCode;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AddressTest {

    @Test
    void testCopyConstructor() {
        Address original = new Address("Papagou", "90", "Athens", new ZipCode("15772"), "Greece");
        Address copy = new Address(original);

        assertEquals(original.getStreet(), copy.getStreet());
        assertEquals(original.getNumber(), copy.getNumber());
        assertEquals(original.getCity(), copy.getCity());
        assertEquals(original.getZipCode(), copy.getZipCode());
        assertEquals(original.getCountry(), copy.getCountry());

        assertNotSame(original, copy); // Διαφορετικά instances
    }

    @Test
    void testSetters() {
        Address address = new Address();

        address.setStreet("Kifisias");
        assertEquals("Kifisias", address.getStreet());

        address.setNumber("100");
        assertEquals("100", address.getNumber());

        address.setCity("Thessaloniki");
        assertEquals("Thessaloniki", address.getCity());

        ZipCode newZip = new ZipCode("54321");
        address.setZipCode(newZip);
        assertEquals(newZip, address.getZipCode());

        address.setCountry("Italy");
        assertEquals("Italy", address.getCountry());
    }


    @Test
    void testAddressInstance() {
        Address address = new Address("Papagou", "90", "Athens", new ZipCode("15772"), "Greece");

        assertEquals("Papagou", address.getStreet());
        assertEquals("90", address.getNumber());
        assertEquals("Athens", address.getCity());
        assertEquals(new ZipCode("15772"), address.getZipCode());
        assertEquals("Greece", address.getCountry());
    }

    @Test
    void testEquals_SameInstance() {
        Address address1 = new Address("Papagou", "90", "Athens", new ZipCode("15772"), "Greece");
        Address address2 = new Address("Papagou", "90", "Athens", new ZipCode("15772"), "Greece");

        assertEquals(address1, address2);
    }



    @Test
    void testEquals_DifferentStreet() {
        Address address1 = new Address("Papagou", "90", "Athens", new ZipCode("15772"), "Greece");
        Address address2 = new Address("Kifisias", "90", "Athens", new ZipCode("15772"), "Greece");

        assertNotEquals(address1, address2);
    }

    @Test
    void testEquals_DifferentNumber() {
        Address address1 = new Address("Papagou", "90", "Athens", new ZipCode("15772"), "Greece");
        Address address2 = new Address("Papagou", "91", "Athens", new ZipCode("15772"), "Greece");

        assertNotEquals(address1, address2);
    }



    @Test
    void testEquals_DifferentCity() {
        Address address1 = new Address("Papagou", "90", "Athens", new ZipCode("15772"), "Greece");
        Address address2 = new Address("Papagou", "90", "Thessaloniki", new ZipCode("15772"), "Greece");

        assertNotEquals(address1, address2);
    }

    @Test
    void testEquals_DifferentZipCode() {
        Address address1 = new Address("Papagou", "90", "Athens", new ZipCode("15772"), "Greece");
        Address address2 = new Address("Papagou", "90", "Athens", new ZipCode("12345"), "Greece");

        assertNotEquals(address1, address2);
    }

    @Test
    void testEquals_DifferentCountry() {
        Address address1 = new Address("Papagou", "90", "Athens", new ZipCode("15772"), "Greece");
        Address address2 = new Address("Papagou", "90", "Athens", new ZipCode("15772"), "Italy");

        assertNotEquals(address1, address2);
    }

    @Test
    void testToString() {
        Address address = new Address("Papagou", "90", "Athens", new ZipCode("15772"), "Greece");
        assertEquals("Address: Papagou 90 Athens Greece 15772", address.toString());
    }

    @Test
    void testEquals_Null() {
        Address address = new Address("Papagou", "90", "Athens", new ZipCode("15772"), "Greece");
        assertFalse(address.equals(null));
    }



    @Test
    void testEquals_DifferentClass() {
        Address address = new Address("Papagou", "90", "Athens", new ZipCode("15772"), "Greece");
        assertFalse(address.equals("Some String"));
    }
}
