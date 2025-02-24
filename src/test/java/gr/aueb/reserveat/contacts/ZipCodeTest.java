package gr.aueb.reserveat.contacts;

import gr.aueb.resreveat.contacts.ZipCode;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ZipCodeTest {

    @Test
    void testConstructorAndGetCode() {
        ZipCode zip = new ZipCode("12345");
        assertEquals("12345", zip.getCode());
    }

    @Test
    void testDefaultConstructor() {
        ZipCode zip = new ZipCode();
        assertNull(zip.getCode());
    }

    @Test
    void testIsValid() {
        ZipCode zip = new ZipCode("12345");
        assertTrue(zip.isValid());
    }

    @Test
    void testEquals_SameObject() {
        ZipCode zip = new ZipCode("12345");
        assertTrue(zip.equals(zip));
    }

    @Test
    void testEquals_NullObject() {
        ZipCode zip = new ZipCode("12345");
        assertFalse(zip.equals(null));
    }

    @Test
    void testEquals_DifferentClass() {
        ZipCode zip = new ZipCode("12345");
        assertFalse(zip.equals("12345"));
    }

    @Test
    void testEquals_DifferentZipCodes() {
        ZipCode zip1 = new ZipCode("12345");
        ZipCode zip2 = new ZipCode("54321");
        assertFalse(zip1.equals(zip2));
    }

    @Test
    void testEquals_SameZipCodes() {
        ZipCode zip1 = new ZipCode("12345");
        ZipCode zip2 = new ZipCode("12345");
        assertTrue(zip1.equals(zip2));
    }

    @Test
    void testEquals_BothZipCodesNull() {
        ZipCode zip1 = new ZipCode(null);
        ZipCode zip2 = new ZipCode(null);
        assertTrue(zip1.equals(zip2));
    }

    @Test
    void testEquals_OneZipCodeNull() {
        ZipCode zip1 = new ZipCode(null);
        ZipCode zip2 = new ZipCode("12345");
        assertFalse(zip1.equals(zip2));
    }

    @Test
    void testToString() {
        ZipCode zip = new ZipCode("12345");
        assertEquals("12345", zip.toString());
    }
}
