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
        Customer customer1 = new Customer("Thanos1", "12345678", "Mike", "Mike", "thanos34@gmail.com", "6984584453", new Address("Xiou","2","Athens",new ZipCode("13671"),"Greece"));
        customer1.setPhoneNumber("524536698");
        assertEquals("524536698", customer1.getPhoneNumber());
    }

    @Test
    public void getFirstName(){
        Owner owner2 = new Owner("Andrew71" , "andrew4214","andrew","Georgakopoulos","andrewgeorg@gmail.com");
        owner2.setFirstName("Andrew");
        assertEquals("Andrew", owner2.getFirstName());
    }
    @Test
    public void getLastName(){
        Owner owner3 = new Owner("Andrew72" , "andrew4234","andew","Georgakopolos","andrewgeorg@gmail.com");
        owner3.setLastName("Georgakopoulos");
        assertEquals("Georgakopoulos", owner3.getLastName());
    }
}
