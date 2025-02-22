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
        Customer customer= new Customer("Thanos1","12345678","Mike", "kyriakou","mikemike@gmail.com","7485948" ,"Xiou 2");
        customer.setPhoneNumber("524536698");
        assertEquals("524536698",customer.getPhoneNumber());
    }

    @Test void getAddress() {}
}
