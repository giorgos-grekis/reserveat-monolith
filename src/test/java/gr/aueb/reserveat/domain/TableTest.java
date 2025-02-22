package gr.aueb.reserveat.domain;

import gr.aueb.resreveat.domain.DomainException;
import gr.aueb.resreveat.domain.Table;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TableTest {

    @Test
    public void testDefaultConstructor() {
        Table table = new Table();

        assertNull(table.getId(), "Το id θα πρέπει να είναι null αρχικά");
        assertNull(table.getCapacity(), "To capacity θα πρέπει να είναι null αρχικά");
    }

    @Test
    public void testParameterizedConstructor() {
        Table table = new Table(4);

        assertNull(table.getId(), "Το id θα πρέπει να είναι null αν δεν έχει οριστεί");
        assertEquals(4, table.getCapacity(), "To capacity θα πρέπει να είναι 4");
    }

    @Test
    public void testSettersAndGetters() {
        Table table = new Table();
        table.setId(10);
        table.setCapacity(8);

        assertEquals(10, table.getId(), "Το id θα πρέπει να είναι 10");
        assertEquals(8, table.getCapacity(), "To capacity θα πρέπει να είναι 8");
    }

    @Test
    public void testEqualsAndHashCode() {

        // Δημιουργούμε δύο αντικείμενα Table με τις ίδιες τιμές
        Table table1 = new Table(4);
        table1.setId(1);
        Table table2 = new Table(4);
        table2.setId(1);

        // Ελέγχουμε ότι τα δύο αντικείμενα θεωρούνται ίσα και τα hashCode τους είναι ίσα
        assertEquals(table1, table2, "Τα Table με ίδια id και capacity πρέπει να είναι ίσα");
        assertEquals(table1.hashCode(), table2.hashCode(), "Τα hashCode των ίσων αντικειμένων πρέπει να είναι ίσα");

        // Αλλάζουμε την capacity του table2 και ελέγχουμε ότι πλέον δεν είναι ίσα
        table2.setCapacity(6);
        assertNotEquals(table1, table2, "Τα Table με διαφορετική capacity δεν πρέπει να είναι ίσα");

        // Έλεγχος ότι κάθε αντικείμενο είναι ίσο με τον εαυτό του
        assertEquals(table1, table1, "Κάθε αντικείμενο πρέπει να είναι ίσο με τον εαυτό του");

        // Έλεγχος ότι το equals δεν θεωρεί το null ίσο με ένα αντικείμενο
        assertNotEquals(table1, null, "Κανένα αντικείμενο δεν πρέπει να είναι ίσο με null");

        // Έλεγχος ότι το equals επιστρέφει false όταν συγκρίνουμε αντικείμενα διαφορετικών τύπων
        assertNotEquals(table1, "κάποιο string", "Δεν πρέπει να θεωρείται ίσο αντικείμενο διαφορετικού τύπου");
    }


}
