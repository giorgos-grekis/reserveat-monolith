package gr.aueb.reserveat.persistence;

import gr.aueb.resreveat.domain.Owner;
import gr.aueb.resreveat.domain.Restaurant;
import org.junit.jupiter.api.Test;

import jakarta.persistence.Query;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class RestaurantJPATest extends JPATest {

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
