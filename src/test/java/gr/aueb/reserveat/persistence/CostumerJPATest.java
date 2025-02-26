package gr.aueb.reserveat.persistence;

import gr.aueb.resreveat.domain.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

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
                () -> assertEquals(existingTable.getId(), savedReservation.getTable().getId(), "Λάθος πίνακας"),
                () -> assertEquals(Zone.DINNER, savedReservation.getTimeZone()),
                () -> assertEquals(Status.PENDING, savedReservation.getCurrentStatus(), "Λάθος status"),
                () -> assertEquals(existingTable.getId(), savedReservation.getTable().getId()),
                () -> assertEquals(customer.getUsername(), savedReservation.getCustomer().getUsername(), "Λάθος πελάτης")
        );

    }

    @Test
    public void costumerJPATest() {
        List<Customer> costumerresult =em.createQuery("select c from Customer c", Customer.class).getResultList();
        assertEquals(2, costumerresult.size());
    }


}
