package gr.aueb.reserveat.domain;

import gr.aueb.resreveat.contacts.Address;
import gr.aueb.resreveat.contacts.ZipCode;
import gr.aueb.resreveat.domain.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CostumerTest {

    @Test
    public void getAddress() {
        Customer customer = new Customer("Stavros77", "Kandilis23@", "Stavros", "Kandilis", "kandilis77@gmail.com", "6972296607", new Address("Filokleous", "12", "Axarnai", new ZipCode("13671"), "Greece"));
        customer.setAddress(new Address("Filokleous", "10", "Axarnai", new ZipCode("13675"), "Greece"));
        assertEquals(new Address("Filokleous", "10", "Axarnai", new ZipCode("13675"), "Greece"), customer.getAddress());
    }

    @Test
    public void get() {
        Customer customer = new Customer("Stavros77", "Kandilis23@", "Stavros", "Kandilis", "kandilis77@gmail.com", "6972296607", new Address("Filokleous", "12", "Axarnai", new ZipCode("13671"), "Greece"));
        customer.setAddress(new Address("Filokleous", "10", "Axarnai", new ZipCode("13675"), "Greece"));
        assertEquals(new Address("Filokleous", "10", "Axarnai", new ZipCode("13675"), "Greece"), customer.getAddress());
    }

    @Test
    public void addReview() {
        Customer customer2 = new Customer("Stavros62", "Kandilis23@gmail.com", "Stavros", "Kondilis", "kandilis77@gmail.com", "6972296607", new Address("Filokle", "11", "Plaka", new ZipCode("13671"), "Greece"));
        Review review2 = new Review("",Rating.FAIR);
        Review review3 = new Review("No so good as previous years",Rating.FAIR);
        customer2.addReview(review2);
        customer2.addReview(review3);
        customer2.removeReview(review2);
        assertEquals(review2.getRating(),Rating.FAIR);
        assertEquals(1, customer2.getReview().size());


    }

    @Test
    public void addReservation() {
        Customer customer2 = new Customer("Stavros62", "Kandilis23@gmail.com", "Stavros", "Kondilis", "kandilis77@gmail.com", "6972296607", new Address("Filokle", "11", "Plaka", new ZipCode("13671"), "Greece"));
        Reservation reservation2 = new Reservation(new Table(2),4,Zone.DINNER , LocalDateTime.of(2024,11,23,14,30),Status.PENDING);
        customer2.addReservation(reservation2);
        customer2.removeReservation(reservation2);
        assertEquals(0, customer2.getReservation().size());
    }


}
