package gr.aueb.reserveat.domain;

import gr.aueb.resreveat.contacts.Address;
import gr.aueb.resreveat.contacts.ZipCode;
import gr.aueb.resreveat.domain.Customer;
import gr.aueb.resreveat.domain.Owner;
import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class UserTest {

    @Test
    public void getUsername() {
        Owner owner = new Owner("Mike13", "12345678", "Mike", "Kyriakou", "kyriakou@gmail.com");
        owner.setUsername("Mike14");
        assertEquals("Mike14", owner.getUsername());
    }

    @Test
    public void getPhoneNumber() {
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
   // @Test
//   public void getPassword(){
//        Owner owner4 = new Owner("Maria1","","Maria","Kandili","Kandili21@yahoo.com");
//        owner4.setPassword("");
//        assertThrows(IllegalArgumentException.class, () -> {owner4.matchesPassword(null);});
//   }

//    @Test
//    public void getUsername(){
//        Owner owner5 = new Owner("Nikol","576849385","Nikol","Aggelopoulou","Aggelopoulos@gmail.com");
//        owner5.setUsername("");
//        assertEquals("", owner5.getUsername());
//    }
}