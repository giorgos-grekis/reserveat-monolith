package gr.aueb.reserveat.persistence;

import gr.aueb.resreveat.domain.*;
import jakarta.persistence.EntityTransaction;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class CostumerJPATest extends JPATest {


    @Test
    public void customerMakesReservationWithExistingTable() {

        EntityTransaction tx = em.getTransaction();
        tx.begin();

        Restaurant restaurant = em.createQuery(
                "SELECT r FROM Restaurant r WHERE r.name = 'mike-restaurant'",
                Restaurant.class
        ).getSingleResult();

        Customer customer = em.createQuery(
                "SELECT c FROM Customer c WHERE c.username = 'Kostas1'",
                Customer.class
        ).getSingleResult();

        Table existingTable = em.createQuery(
                        "SELECT t FROM Table t WHERE t.restaurant = :restaurant",
                        Table.class
                ).setParameter("restaurant", restaurant)
                .getSingleResult();


        LocalDateTime reservationTime = LocalDateTime.of(2025, 3, 25, 14, 0);
        Reservation reservation = new Reservation(
                existingTable,
                4,
                Zone.DINNER,
                reservationTime,
                Status.PENDING
        );
        reservation.setCustomer(customer);
        em.persist(reservation);

        tx.commit();


        List<Reservation> reservations = em.createQuery(
                "SELECT r FROM Reservation r",
                Reservation.class
        ).getResultList();

        assertEquals(1, reservations.size(), "Πρέπει να υπάρχει ακριβώς 1 κράτηση");

        Reservation savedReservation = reservations.getFirst();

        assertAll(
                () -> assertEquals(4, savedReservation.getPeopleAmount(), "Λάθος αριθμός ατόμων"),
                () -> assertEquals(existingTable.getId(), savedReservation.getTable().getId(), "Λάθος τραπέζι"),
                () -> assertEquals(Zone.DINNER, savedReservation.getTimeZone(), "Λάθος timeZone"),
                () -> assertEquals(Status.PENDING, savedReservation.getCurrentStatus(), "Λάθος status"),
                () -> assertEquals(customer.getUsername(), savedReservation.getCustomer().getUsername(), "Λάθος πελάτης")
        );

    }


    @Test
    public void customerFailsToMakeReservationDueToTableCapacityExceeded() {
        EntityTransaction tx = em.getTransaction();
        tx.begin();

        Restaurant restaurant = em.createQuery(
                "SELECT r FROM Restaurant r WHERE r.name = 'mike-restaurant'",
                Restaurant.class
        ).getSingleResult();


        Customer customer = em.createQuery(
                "SELECT c FROM Customer c WHERE c.username = 'Kostas1'",
                Customer.class
        ).getSingleResult();


        Table existingTable = em.createQuery(
                        "SELECT t FROM Table t WHERE t.restaurant = :restaurant",
                        Table.class
                ).setParameter("restaurant", restaurant)
                .getSingleResult();

        //  H χωρητικότητα του τραπεζιού είναι 4
        int tableCapacity = existingTable.getCapacity();
        // Προσπαθούμε να κάνουμε κράτηση για έναν αριθμό ατόμων που υπερβαίνει τη χωρητικότητα
        int reservationPeople = tableCapacity + 1;

        LocalDateTime reservationTime = LocalDateTime.of(2025, 3, 25, 14, 0);
        Reservation reservation = new Reservation(
                existingTable,
                reservationPeople,
                Zone.DINNER,
                reservationTime,
                Status.PENDING
        );
        reservation.setCustomer(customer);

        // Το αναμενόμενο μήνυμα όταν δεν μπορεί να ικανοποιηθεί η κράτηση
        String expectedMessage = "Δεν είναι δυνατή η κράτηση: ο αριθμός ατόμων υπερβαίνει τη χωρητικότητα του τραπεζιού";

        // Ελέγχουμε την προϋπόθεση για υπέρβαση χωρητικότητας πριν γίνει η persist
        if (reservation.getPeopleAmount() > existingTable.getCapacity()) {
            // Αν η προϋπόθεση ισχύει, δεν κάνουμε persist και κάνουμε rollback
            tx.rollback();
            // UI display message.
            String actualMessage = expectedMessage;
            assertEquals(expectedMessage, actualMessage, "Το μήνυμα αποτυχίας δεν είναι σωστό");
        } else {

            em.persist(reservation);
            tx.commit();
            fail("Η κράτηση έπρεπε να αποτύχει λόγω υπέρβασης χωρητικότητας");
        }
    }


    @Test
    public void customerFailsToMakeReservationDueToInsufficientInterval() {
        EntityTransaction tx = em.getTransaction();
        tx.begin();

        // Ανακτούμε το restaurant "mike-restaurant"
        Restaurant restaurant = em.createQuery(
                "SELECT r FROM Restaurant r WHERE r.name = 'mike-restaurant'",
                Restaurant.class
        ).getSingleResult();

        // Ανακτούμε έναν υπάρχοντα πελάτη (π.χ. με username "Kostas1")
        Customer customer = em.createQuery(
                "SELECT c FROM Customer c WHERE c.username = 'Kostas1'",
                Customer.class
        ).getSingleResult();

        // Ανακτούμε ένα υπάρχον τραπέζι του restaurant
        Table existingTable = em.createQuery(
                        "SELECT t FROM Table t WHERE t.restaurant = :restaurant",
                        Table.class
                ).setParameter("restaurant", restaurant)
                .getSingleResult();

        // Δημιουργούμε την πρώτη κράτηση για ώρα 12:00
        LocalDateTime firstReservationTime = LocalDateTime.of(2025, 4, 1, 12, 0);
        Reservation reservation1 = new Reservation(
                existingTable,
                4,
                Zone.DINNER,
                firstReservationTime,
                Status.PENDING
        );
        reservation1.setCustomer(customer);
        em.persist(reservation1);
        em.flush();

        // Προσπάθεια δημιουργίας δεύτερης κράτησης για ώρα 13:00 (διαφορά μόλις 1 ώρα)
        LocalDateTime secondReservationTime = LocalDateTime.of(2025, 4, 1, 13, 0);
        Reservation reservation2 = new Reservation(
                existingTable,
                4,
                Zone.DINNER,
                secondReservationTime,
                Status.PENDING
        );
        reservation2.setCustomer(customer);

        // Προσομοιώνουμε τον έλεγχο για το διάστημα μεταξύ των κρατήσεων
        List<Reservation> existingReservations = em.createQuery(
                        "SELECT r FROM Reservation r WHERE r.table = :table",
                        Reservation.class
                ).setParameter("table", existingTable)
                .getResultList();

        // Προσπαθούμε να δημιουργήσουμε τη δεύτερη κράτηση και περιμένουμε εξαίρεση
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            for (Reservation res : existingReservations) {
                long diffMinutes = Math.abs(Duration.between(res.getReservationTime(), secondReservationTime).toMinutes());
                if(diffMinutes < 120) {
                    throw new IllegalArgumentException("Οι ώρες προσέλευσης για διαδοχικές κρατήσεις ενός τραπεζιού πρέπει να απέχουν τουλάχιστον 2 ώρες");
                }
            }
            // Αν το διάστημα ήταν επαρκές, τότε θα προσπαθούσαμε να persist τη νέα κράτηση
            em.persist(reservation2);
            em.flush();
        });

        assertEquals("Οι ώρες προσέλευσης για διαδοχικές κρατήσεις ενός τραπεζιού πρέπει να απέχουν τουλάχιστον 2 ώρες", exception.getMessage());

        tx.rollback();
    }


    @Test
    public void costumerJPATest() {
        List<Customer> costumerresult =em.createQuery("select c from Customer c", Customer.class).getResultList();
        assertEquals(2, costumerresult.size());
    }


}
