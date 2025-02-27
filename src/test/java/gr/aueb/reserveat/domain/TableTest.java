package gr.aueb.reserveat.domain;
import gr.aueb.resreveat.domain.Table;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TableTest {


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



}
