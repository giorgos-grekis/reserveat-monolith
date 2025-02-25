//package gr.aueb.reserveat.persistence;
//
//import gr.aueb.resreveat.domain.Restaurant;
//import org.junit.jupiter.api.Test;
//
//import java.util.List;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//
//
//public class RestaurantJPATest extends JPATest {
//
//    @Test
//    public void listAllRestaurants() {
//        List<Restaurant> restaurantList = em.createQuery("select r from Restaurant r", Restaurant.class).getResultList();
//        System.out.println(restaurantList);
//        assertEquals(2, restaurantList.size());
//    }
//
//}
