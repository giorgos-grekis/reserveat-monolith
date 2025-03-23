package gr.aueb.reserveat.persistence;

import gr.aueb.resreveat.domain.Owner;
import gr.aueb.resreveat.domain.Restaurant;
import gr.aueb.resreveat.domain.Table;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Query;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class OwnerJPATest extends JPATest {

//    @Test
//    public void ownerRecordsTablesWithNumbering() {
//        EntityTransaction tx = em.getTransaction();
//        tx.begin();
//
//        Restaurant restaurant = em.createQuery(
//                        "SELECT r FROM Restaurant r WHERE r.name = :name", Restaurant.class)
//                .setParameter("name", "mike-restaurant")
//                .getSingleResult();
//
//        Table table1 = new Table(1, 4, restaurant);
//        Table table2 = new Table(2, 4, restaurant);
//        Table table3 = new Table(3, 4, restaurant);
//
//        restaurant.addTable(table1);
//        restaurant.addTable(table2);
//        restaurant.addTable(table3);
//
//        em.persist(table1);
//        em.persist(table2);
//        em.persist(table3);
//
//        em.flush();
//        tx.commit();
//
//        Restaurant updatedRestaurant = em.find(Restaurant.class, restaurant.getId());
//        Set<Table> tables = updatedRestaurant.getTables();
//
//        assertTrue(tables.stream().anyMatch(t -> t.getTableNumber().equals(1)), "Το τραπέζι με αρίθμηση 1 θα πρέπει να υπάρχει");
//        assertTrue(tables.stream().anyMatch(t -> t.getTableNumber().equals(2)), "Το τραπέζι με αρίθμηση 2 θα πρέπει να υπάρχει");
//        assertTrue(tables.stream().anyMatch(t -> t.getTableNumber().equals(3)), "Το τραπέζι με αρίθμηση 3 θα πρέπει να υπάρχει");
//    }

//    @Test
//    public void ownerJPATest() {
//        List<Owner> ownerresult =em.createQuery("select o from Owner o", Owner.class).getResultList();
//        assertEquals(4, ownerresult.size());
//    }

//    @Test
//    public void getRestaurantsForOwner(){
//        Query query = em.createQuery("select r from Restaurant r where r.owner.username =: username", Restaurant.class);
//        query.setParameter("username", "thanos23");
//        List<Restaurant> restaurantList = query.getResultList();
//
//        assertEquals(2, restaurantList.size());
//    }
}
