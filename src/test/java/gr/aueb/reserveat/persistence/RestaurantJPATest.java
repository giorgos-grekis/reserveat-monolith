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



    // Table
//    @Test
//    public void testAddTable() {
//        EntityTransaction tx = em.getTransaction();
//        tx.begin();
//
//        Restaurant restaurant = em.createQuery(
//                        "select r from Restaurant r where r.name = :name",
//                        Restaurant.class
//                ).setParameter("name", "mike-restaurant")
//                .getSingleResult();
//
//        int initialTableCount = restaurant.getTables().size();
//        System.out.println("Αρχικός αριθμός τραπεζιών: " + initialTableCount);
//
//        Table newTable = new Table(1,4, restaurant);
//        restaurant.addTable(newTable);
//
//        em.flush();
//
//        int afterAdditionCount = restaurant.getTables().size();
//        System.out.println("Αριθμός τραπεζιών μετά την προσθήκη: " + afterAdditionCount);
//        assertEquals(initialTableCount + 1, afterAdditionCount);
//    }

//    @Test
//    public void removeATable() {
//        EntityTransaction tx = em.getTransaction();
//        tx.begin();
//
//        Restaurant restaurant = em.createQuery(
//                        "select r from Restaurant r where r.name = :name",
//                        Restaurant.class
//                ).setParameter("name", "mike-restaurant")
//                .getSingleResult();
//        List<Table> tables = new ArrayList<>(restaurant.getTables());
//
//
//        restaurant.removeTable(tables.get(0));
//
//        em.flush();
//
//        int finalCount = restaurant.getTables().size();
//        System.out.println("Αριθμός τραπεζιών μετά την αφαίρεση: " + finalCount);
//        assertEquals(0, finalCount);
//
//        tx.commit();
//    }

//    @Test
//    public void listAllRestaurants() {
//        List<Restaurant> restaurantList = em.createQuery("select r from Restaurant r", Restaurant.class).getResultList();
//        System.out.println(restaurantList);
//        assertEquals(2, restaurantList.size());
//    }

//    @Test
//    public void findRestaurantOwner(){
//        Query query = em.createQuery("select r.owner from Restaurant r where r.name =: name");
//        query.setParameter("name", "mike-restaurant");
//        Owner owner = (Owner) query.getSingleResult();
//
//        assertEquals("thanos23", owner.getUsername());
//    }

}
