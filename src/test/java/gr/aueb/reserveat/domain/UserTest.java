package gr.aueb.reserveat.domain;

import gr.aueb.resreveat.domain.Customer;
import gr.aueb.resreveat.domain.Owner;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class UserTest {

    @Test
    public void getUsername() {
         Owner owner= new Owner("Mike13","12345678","Mike", "kyriakou","mikemike@gmail.com");
         owner.setUsername("Mike14");
         assertEquals("Mike14",owner.getUsername());
    }

    @Test
    public void getPhoneNumber() {
        Customer customer= new Customer("Thanos1","12345678","Mike", "kyriakou","mikemike@gmail.com","6911223344");
        customer.setPhoneNumber("6911223355");
        assertEquals("6911223355",customer.getPhoneNumber().getTelephoneNumber());
    }

    @Test void getAddress() {}
}
