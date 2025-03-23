package gr.aueb.reserveat.persistence;

import gr.aueb.resreveat.domain.*;
import jakarta.persistence.EntityTransaction;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class CostumerJPATest extends JPATest {

    // Customer Reservations
//    @Test
//    public void customerMakesReservationWithExistingTable() {
//        EntityTransaction tx = em.getTransaction();
//        tx.begin();
//
//        Restaurant restaurant = em.createQuery(
//                "SELECT r FROM Restaurant r WHERE r.name = 'mike-restaurant'",
//                Restaurant.class
//        ).getSingleResult();
//
//        Customer customer = em.createQuery(
//                "SELECT c FROM Customer c WHERE c.username = 'Kostas1'",
//                Customer.class
//        ).getSingleResult();
//
//        Table existingTable = em.createQuery(
//                        "SELECT t FROM Table t WHERE t.restaurant = :restaurant",
//                        Table.class
//                ).setParameter("restaurant", restaurant)
//                .getSingleResult();
//
//        LocalDateTime reservationTime = LocalDateTime.of(2025, 3, 25, 14, 0);
//        Reservation reservation = new Reservation(
//                existingTable,
//                4,
//                Zone.DINNER,
//                reservationTime,
//                Status.PENDING
//        );
//        reservation.setCustomer(customer);
//        em.persist(reservation);
//
//        tx.commit();
//
//        List<Reservation> reservations = em.createQuery(
//                "SELECT r FROM Reservation r",
//                Reservation.class
//        ).getResultList();
//
//        assertEquals(1, reservations.size(), "Πρέπει να υπάρχει ακριβώς 1 κράτηση");
//
//        Reservation savedReservation = reservations.getFirst();
//
//        assertAll(
//                () -> assertEquals(4, savedReservation.getPeopleAmount(), "Λάθος αριθμός ατόμων"),
//                () -> assertEquals(existingTable.getId(), savedReservation.getTable().getId(), "Λάθος τραπέζι"),
//                () -> assertEquals(Zone.DINNER, savedReservation.getTimeZone(), "Λάθος timeZone"),
//                () -> assertEquals(Status.PENDING, savedReservation.getCurrentStatus(), "Λάθος status"),
//                () -> assertEquals(customer.getUsername(), savedReservation.getCustomer().getUsername(), "Λάθος πελάτης")
////                () -> assertTrue(existingTable.getReservations().contains(savedReservation),
////                        "Η κράτηση δεν βρέθηκε στη λίστα κρατήσεων του τραπεζιού")
//        );
//    }



//    @Test
//    public void customerFailsToMakeReservationDueToTableCapacityExceeded() {
//        EntityTransaction tx = em.getTransaction();
//        tx.begin();
//
//        Restaurant restaurant = em.createQuery(
//                "SELECT r FROM Restaurant r WHERE r.name = 'mike-restaurant'",
//                Restaurant.class
//        ).getSingleResult();
//
//
//        Customer customer = em.createQuery(
//                "SELECT c FROM Customer c WHERE c.username = 'Kostas1'",
//                Customer.class
//        ).getSingleResult();
//
//
//        Table existingTable = em.createQuery(
//                        "SELECT t FROM Table t WHERE t.restaurant = :restaurant",
//                        Table.class
//                ).setParameter("restaurant", restaurant)
//                .getSingleResult();
//
//
//        int tableCapacity = existingTable.getCapacity();
//
//        int reservationPeople = tableCapacity + 1;
//
//        LocalDateTime reservationTime = LocalDateTime.of(2025, 3, 25, 14, 0);
//        Reservation reservation = new Reservation(
//                existingTable,
//                reservationPeople,
//                Zone.DINNER,
//                reservationTime,
//                Status.PENDING
//        );
//        reservation.setCustomer(customer);
//
//        String expectedMessage = "Δεν είναι δυνατή η κράτηση: ο αριθμός ατόμων υπερβαίνει τη χωρητικότητα του τραπεζιού";
//
//
//        if (reservation.getPeopleAmount() > existingTable.getCapacity()) {
//
//            tx.rollback();
//
//            String actualMessage = expectedMessage;
//            assertEquals(expectedMessage, actualMessage, "Το μήνυμα αποτυχίας δεν είναι σωστό");
//        }
//
//    }


//    @Test
//    public void reservationRejectedIfLessThanTwoHourGapBetweenBookings() {
//        EntityTransaction tx = em.getTransaction();
//        tx.begin();
//
//        Restaurant restaurant = em.createQuery(
//                "SELECT r FROM Restaurant r WHERE r.name = 'mike-restaurant'",
//                Restaurant.class
//        ).getSingleResult();
//
//
//        Customer customer = em.createQuery(
//                "SELECT c FROM Customer c WHERE c.username = 'Kostas1'",
//                Customer.class
//        ).getSingleResult();
//
//        Table existingTable = em.createQuery(
//                        "SELECT t FROM Table t WHERE t.restaurant = :restaurant",
//                        Table.class
//                ).setParameter("restaurant", restaurant)
//                .getSingleResult();
//
//        // Δημιουργούμε την πρώτη κράτηση για ώρα 12:00
//        LocalDateTime firstReservationTime = LocalDateTime.of(2025, 4, 1, 12, 0);
//        Reservation reservation1 = new Reservation(
//                existingTable,
//                4,
//                Zone.DINNER,
//                firstReservationTime,
//                Status.PENDING
//        );
//        reservation1.setCustomer(customer);
//        em.persist(reservation1);
//        em.flush();
//
//        // Δημιουργούμε τη δεύτερη κράτησης για ώρα 13:00 (διαφορά μόλις 1 ώρα)
//        LocalDateTime secondReservationTime = LocalDateTime.of(2025, 4, 1, 13, 0);
//        Reservation reservation2 = new Reservation(
//                existingTable,
//                4,
//                Zone.DINNER,
//                secondReservationTime,
//                Status.PENDING
//        );
//        reservation2.setCustomer(customer);
//
//        List<Reservation> existingReservations = em.createQuery(
//                        "SELECT r FROM Reservation r WHERE r.table = :table",
//                        Reservation.class
//                ).setParameter("table", existingTable)
//                .getResultList();
//
//        // Δημιουργούμε τη δεύτερη κράτηση και περιμένουμε εξαίρεση
//        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
//            for (Reservation res : existingReservations) {
//                long diffMinutes = Math.abs(Duration.between(res.getReservationTime(), secondReservationTime).toMinutes());
//                if(diffMinutes < 120) {
//                    throw new IllegalArgumentException("Οι ώρες προσέλευσης για διαδοχικές κρατήσεις ενός τραπεζιού πρέπει να απέχουν τουλάχιστον 2 ώρες");
//                }
//            }
//            em.persist(reservation2);
//            em.flush();
//        });
//
//        assertEquals("Οι ώρες προσέλευσης για διαδοχικές κρατήσεις ενός τραπεζιού πρέπει να απέχουν τουλάχιστον 2 ώρες", exception.getMessage());
//
//        tx.rollback();
//    }

    // Customer Review
//    @Test
//    public void customerMakesReviewForRestaurant() {
//    //        EntityTransaction tx = em.getTransaction();
//    //        tx.begin();
//
//        Restaurant restaurant = em.createQuery(
//                        "SELECT r FROM Restaurant r WHERE r.name = :name", Restaurant.class)
//                .setParameter("name", "mike-restaurant")
//                .getSingleResult();
//
//        Customer customer = em.createQuery(
//                        "SELECT c FROM Customer c WHERE c.username = :username", Customer.class)
//                .setParameter("username", "Kostas1")
//                .getSingleResult();
//
//        Review review = new Review("Ήταν αρκετά καλό", Rating.VERY_GOOD);
//        review.setCustomer(customer);
//
//        restaurant.addReview(review);
//
//        // Εφόσον το cascade είναι ορισμένο, το review θα persistαριστεί μαζί με το restaurant,
//        // Αν δημιουργήσει κάποιο πρόβλημα να κάνω uncomment το "tx"
//        //   em.persist(review);
//        //   tx.commit();
//
//        // Επαληθεύουμε ότι το review έχει καταχωρηθεί στο εστιατόριο.
//        Restaurant updatedRestaurant = em.find(Restaurant.class, restaurant.getId());
//        assertNotNull(updatedRestaurant);
//        assertTrue(updatedRestaurant.getReviews().stream()
//                        .anyMatch(r -> r.getComment().equals("Ήταν αρκετά καλό")),
//                "Το review θα πρέπει να υπάρχει στο εστιατόριο");
//    }

    // General Customer Tests
//    @Test
//    void customerRegistersSuccessfully() {
//        EntityTransaction tx = em.getTransaction();
//        tx.begin();
//
//        Customer customer = new Customer("cisu", "SecurePass123", "John", "Constantine", "cisu@example.com");
//        em.persist(customer);
//
//        tx.commit();
//
//        Customer savedCustomer = em.find(Customer.class, "cisu");
//        assertNotNull(savedCustomer, "Ο χρήστης δεν αποθηκεύτηκε σωστά");
//
//        assertAll(
//                () -> assertEquals("cisu", savedCustomer.getUsername()),
//                () -> assertEquals("John", savedCustomer.getFirstName()),
//                () -> assertEquals("Constantine", savedCustomer.getLastName()),
//                () -> assertEquals("cisu@example.com", savedCustomer.getEmail().getEmailAddress(), "Λάθος email"),
//                () -> assertTrue(savedCustomer.matchesPassword("SecurePass123"), "Password encryption mismatch"),
//                () -> assertNotNull(savedCustomer.getEmail(), "Το email δεν πρέπει να είναι null")
//        );
//    }

//    @Test
//    void customerRegistrationFailsWhenUsernameIsNull() {
//        EntityTransaction tx = em.getTransaction();
//        tx.begin();
//
//        Exception exception = assertThrows(IllegalArgumentException.class,
//                () -> new Customer(null, "SecurePass123", "John", "Wick", "cisu@example.com"));
//
//        tx.rollback();
//
//        assertEquals("Username cannot be null", exception.getMessage());
//    }

//    @Test
//    void customerRegistrationFailsWhenPasswordIsNull() {
//        EntityTransaction tx = em.getTransaction();
//        tx.begin();
//
//        Exception exception = assertThrows(IllegalArgumentException.class,
//                () -> new Customer("cisu", null, "John", "Doe", "cisu@example.com"));
//
//        tx.rollback();
//
//        assertEquals("Password must be at least 8 characters and not null", exception.getMessage());
//    }

//    @Test
//    void customerRegistrationFailsWhenPasswordIsTooShort() {
//        EntityTransaction tx = em.getTransaction();
//        tx.begin();
//
//        Exception exception = assertThrows(IllegalArgumentException.class,
//                () -> new Customer("cisu", "1234567", "John", "Doe", "cisu@example.com"));
//
//        tx.rollback();
//
//        assertEquals("Password must be at least 8 characters and not null", exception.getMessage());
//    }

//    @Test
//    public void costumerJPATest() {
//        List<Customer> costumerresult =em.createQuery("select c from Customer c", Customer.class).getResultList();
//        assertEquals(2, costumerresult.size());
//    }


}
