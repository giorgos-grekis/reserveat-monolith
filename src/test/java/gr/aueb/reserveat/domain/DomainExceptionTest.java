package gr.aueb.reserveat.domain;

import gr.aueb.resreveat.domain.DomainException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DomainExceptionTest {

    @Test
    public void testDefaultConstructor() {
        DomainException exception = new DomainException();
        // Η προεπιλεγμένη κατασκευή δεν περνά μήνυμα, οπότε getMessage() θα πρέπει να επιστρέφει null.
        assertNull(exception.getMessage(), "Ο default constructor δεν πρέπει να ορίζει μήνυμα.");
    }

    @Test
    public void testParameterizedConstructor() {
        String errorMessage = "An error occurred";
        DomainException exception = new DomainException(errorMessage);
        // Ελέγχουμε ότι το μήνυμα που περνάμε στον constructor αποθηκεύεται σωστά.
        assertEquals(errorMessage, exception.getMessage(), "Το μήνυμα της εξαίρεσης δεν αντιστοιχεί.");
    }
}
