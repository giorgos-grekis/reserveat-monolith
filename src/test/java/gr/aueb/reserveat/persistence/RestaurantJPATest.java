package gr.aueb.reserveat.persistence;

import gr.aueb.resreveat.domain.*;
import jakarta.persistence.EntityTransaction;
import org.junit.jupiter.api.Test;

import jakarta.persistence.Query;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


import static org.junit.jupiter.api.Assertions.*;


public class RestaurantJPATest extends JPATest {


    // FloorManager
//    @Test
//    public void testOwnerAssignsNewFloorManager() {
//        EntityTransaction tx = em.getTransaction();
//        tx.begin();
//
//        Restaurant restaurant = em.createQuery(
//                        "SELECT r FROM Restaurant r WHERE r.name = :name", Restaurant.class)
//                .setParameter("name", "mike-restaurant")
//                .getSingleResult();
//
//        FloorManager oldManager = restaurant.getManager();
//
//        FloorManager newManager = new FloorManager("newManager", "password123", "New", "Manager", "new.manager@example.com");
//        em.persist(newManager);
//
////        restaurant.setManager(newManager);
//        em.flush();
//
//        assertNotNull(restaurant.getManager(), "Το restaurant πρέπει να έχει υπεύθυνο");
//        assertEquals(newManager.getUsername(), restaurant.getManager().getUsername(), "Ο νέος υπεύθυνος δεν ανατέθηκε σωστά");
//
////        assertNotNull(newManager.getRestaurant(), "Ο νέος υπεύθυνος πρέπει να έχει συσχετιστεί με το restaurant");
////        assertEquals(restaurant.getId(), newManager.getRestaurant().getId(), "Το restaurant του νέου υπεύθυνου δεν είναι σωστό");
//
////        if (oldManager != null) {
////            assertNull(oldManager.getRestaurant(), "Ο παλαιός υπεύθυνος πρέπει να μην υπάρχει στο restaurant");
////        }
//
//        tx.commit();
//    }

//    @Test
//    public void testFloorManagerUpdatesReservationStatus() {
//        EntityTransaction tx = em.getTransaction();
//        tx.begin();
//
//        Restaurant restaurant = em.createQuery("select r from Restaurant r where r.name = :name", Restaurant.class)
//                .setParameter("name", "mike-restaurant")
//                .getSingleResult();
//
//        FloorManager manager = restaurant.getManager();
//        assertNotNull(manager, "Ο FloorManager πρέπει να έχει οριστεί στο restaurant");
//
//        Table table = new Table(1,4, restaurant);
//        restaurant.addTable(table);
//        em.flush();
//
//        Customer customer = em.createQuery("select c from Customer c where c.username = :username", Customer.class)
//                .setParameter("username", "George12")
//                .getSingleResult();
//
//        Reservation reservation = new Reservation(table, 3, Zone.LUNCH, LocalDateTime.now(), Status.PENDING);
//        reservation.setCustomer(customer);
////        customer.addReservation(reservation);
//
//        em.persist(reservation);
//        em.flush();
//
//        Reservation resFromDb = em.find(Reservation.class, reservation.getId());
//        assertEquals(Status.PENDING, resFromDb.getCurrentStatus(), "Η αρχική κατάσταση πρέπει να είναι PENDING");
//
//        // Ο FloorManager ενημερώνει την κράτηση σε CONFIRMED
//        manager.updateReservationStatus(resFromDb, Status.CONFIRMED);
//        em.flush();
//
//        Reservation confirmedReservation = em.find(Reservation.class, reservation.getId());
//        assertEquals(Status.CONFIRMED, confirmedReservation.getCurrentStatus(), "Η κατάσταση πρέπει να ενημερωθεί σε CONFIRMED");
//
//        // Ο FloorManager ενημερώνει την κράτηση σε CANCELLED
//        manager.updateReservationStatus(confirmedReservation, Status.CANCELLED);
//        em.flush();
//
//        Reservation cancelledReservation = em.find(Reservation.class, reservation.getId());
//        assertEquals(Status.CANCELLED, cancelledReservation.getCurrentStatus(), "Η κατάσταση πρέπει να ενημερωθεί σε CANCELLED");
//
//        tx.commit();
//    }

    // Table
    @Test
    public void testAddTable() {
        EntityTransaction tx = em.getTransaction();
        tx.begin();

        Restaurant restaurant = em.createQuery(
                        "select r from Restaurant r where r.name = :name",
                        Restaurant.class
                ).setParameter("name", "mike-restaurant")
                .getSingleResult();

        int initialTableCount = restaurant.getTables().size();
        System.out.println("Αρχικός αριθμός τραπεζιών: " + initialTableCount);

        Table newTable = new Table(1,4, restaurant);
        restaurant.addTable(newTable);

        em.flush();

        int afterAdditionCount = restaurant.getTables().size();
        System.out.println("Αριθμός τραπεζιών μετά την προσθήκη: " + afterAdditionCount);
        assertEquals(initialTableCount + 1, afterAdditionCount);
    }

    @Test
    public void removeATable() {
        EntityTransaction tx = em.getTransaction();
        tx.begin();

        Restaurant restaurant = em.createQuery(
                        "select r from Restaurant r where r.name = :name",
                        Restaurant.class
                ).setParameter("name", "mike-restaurant")
                .getSingleResult();
        List<Table> tables = new ArrayList<>(restaurant.getTables());


        restaurant.removeTable(tables.get(0));

        em.flush();

        int finalCount = restaurant.getTables().size();
        System.out.println("Αριθμός τραπεζιών μετά την αφαίρεση: " + finalCount);
        assertEquals(0, finalCount);

        tx.commit();
    }

    @Test
    public void listAllRestaurants() {
        List<Restaurant> restaurantList = em.createQuery("select r from Restaurant r", Restaurant.class).getResultList();
        System.out.println(restaurantList);
        assertEquals(2, restaurantList.size());
    }

    @Test
    public void findRestaurantOwner(){
        Query query = em.createQuery("select r.owner from Restaurant r where r.name =: name");
        query.setParameter("name", "mike-restaurant");
        Owner owner = (Owner) query.getSingleResult();

        assertEquals("thanos23", owner.getUsername());
    }

}
