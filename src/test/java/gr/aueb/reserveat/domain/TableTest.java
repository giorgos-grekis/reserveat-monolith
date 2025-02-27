package gr.aueb.reserveat.domain;

import gr.aueb.resreveat.domain.DomainException;
import gr.aueb.resreveat.domain.Restaurant;
import gr.aueb.resreveat.domain.Table;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TableTest {

//    private Table table;
//    private Restaurant restaurant;
//
//    @BeforeEach
//    void setUp() {
//        restaurant = new Restaurant();
//        restaurant.setName("Test Restaurant");
//        table = new Table(4, restaurant);
//    }
@Test
public void testSettersAndGetters() {
    Table table = new Table();
    table.setId(10);
    table.setCapacity(8);

    assertEquals(10, table.getId(), "Το id θα πρέπει να είναι 10");
    assertEquals(8, table.getCapacity(), "To capacity θα πρέπει να είναι 8");
}

    @Test
    void testEqualsWithSameCapacity() {
        Table table1 = new Table(4);
        Table table2 = new Table(4);

        assertEquals(table1, table2, "Tables with the same capacity should be equal");
    }

    @Test
    void testEqualsWithDifferentCapacity() {
        Table table1 = new Table(4);
        Table table2 = new Table(6);

        assertNotEquals(table1, table2, "Tables with different capacities should not be equal");
    }

    @Test
    void testEqualsWithSameReference() {
        Table table1 = new Table(4);

        assertEquals(table1, table1, "Same object reference should be equal");
    }

    @Test
    void testEqualsWithNull() {
        Table table1 = new Table(4);

        assertNotEquals(table1, null, "A table should not be equal to null");
    }

    @Test
    void testEqualsWithDifferentClass() {
        Table table1 = new Table(4);
        String differentObject = "Not a Table";

        assertNotEquals(table1, differentObject, "A table should not be equal to an object of a different class");
    }


//    @Test
//    public void testEqualsAndHashCode() {
//
//        Table table1 = new Table(4);
//        table1.setId(1);
//        Table table2 = new Table(4);
//        table2.setId(1);
//
//        assertEquals(table1, table2, "Τα Table με ίδια id και capacity πρέπει να είναι ίσα");
//        assertEquals(table1.hashCode(), table2.hashCode(), "Τα hashCode των ίσων αντικειμένων πρέπει να είναι ίσα");
//
//        table2.setCapacity(6);
//        assertNotEquals(table1, table2, "Τα Table με διαφορετική capacity δεν πρέπει να είναι ίσα");
//
//
//        assertEquals(table1, table1, "Κάθε αντικείμενο πρέπει να είναι ίσο με τον εαυτό του");
//        assertNotEquals(table1, null, "Κανένα αντικείμενο δεν πρέπει να είναι ίσο με null");
//        assertNotEquals(table1, "κάποιο string", "Δεν πρέπει να θεωρείται ίσο αντικείμενο διαφορετικού τύπου");
//    }


//    @Test
//    public void testDefaultConstructor() {
//        Table table = new Table();
//
//        assertNull(table.getId(), "Το id θα πρέπει να είναι null αρχικά");
//        assertNull(table.getCapacity(), "To capacity θα πρέπει να είναι null αρχικά");
//    }
//
//    @Test
//    public void testParameterizedConstructor() {
//        Table table = new Table(4);
//
//        assertNull(table.getId(), "Το id θα πρέπει να είναι null αν δεν έχει οριστεί");
//        assertEquals(4, table.getCapacity(), "To capacity θα πρέπει να είναι 4");
//    }
//



//
//    @Test
//    void testGetRestaurant() {
//        assertEquals(restaurant, table.getRestaurant(), "The restaurant should be correctly retrieved");
//    }
//
//    @Test
//    void testSetRestaurant() {
//        Restaurant newRestaurant = new Restaurant();
//        newRestaurant.setName("New Restaurant");
//
//        table.setRestaurant(newRestaurant);
//        assertEquals(newRestaurant, table.getRestaurant(), "The restaurant should be correctly updated");
//    }
//
//

}
