
package gr.aueb.reserveat.domain;

import gr.aueb.resreveat.contacts.Address;
import gr.aueb.resreveat.contacts.ZipCode;
import gr.aueb.resreveat.domain.Customer;
import gr.aueb.resreveat.domain.Rating;
import gr.aueb.resreveat.domain.Restaurant;
import gr.aueb.resreveat.domain.Review;
import gr.aueb.resreveat.util.SystemDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;


class ReviewTest {

    private Review review1;
    private Review review2;
    private Review review3;
    private Restaurant restaurant;

    @BeforeEach
    void setUp() {
        restaurant = new Restaurant();
        review1 = new Review("Great service!", Rating.EXCELLENT);
        review1.setId(1);
        review1.setCreatedAt(SystemDate.now());
        review1.setRestaurant(restaurant);

        review2 = new Review("Great service!", Rating.EXCELLENT);
        review2.setId(1);
        review2.setCreatedAt(SystemDate.now());
        review2.setRestaurant(restaurant);

        review3 = new Review("Average food", Rating.GOOD);
        review3.setId(2);
        review3.setCreatedAt(SystemDate.now().minusDays(1));
        review3.setRestaurant(restaurant);
    }

    @Test
    public void testDefaultConstructor() {
        Review review = new Review();

        assertNull(review.getId(), "Το id θα πρέπει να είναι null αρχικά");
        assertNull(review.getComment(), "Το comment θα πρέπει να είναι null αρχικά");
        assertNull(review.getRating(), "Το rating θα πρέπει να είναι null αρχικά");
        assertNotNull(review.getCreatedAt(), "Το createdAt θα πρέπει να έχει τιμή από το SystemDate.now()");
    }

    @Test
    public void testParameterizedConstructor() {
        Review review = new Review("Great service", Rating.GOOD);

        assertNull(review.getId(), "Το id θα πρέπει να είναι null αν δεν έχει οριστεί");
        assertEquals("Great service", review.getComment(), "Το comment δεν αντιστοιχεί");
        assertEquals(Rating.GOOD, review.getRating(), "Το rating δεν αντιστοιχεί");
        assertNotNull(review.getCreatedAt(), "Το createdAt θα πρέπει να έχει τιμή από το SystemDate.now()");
    }

    @Test
    void testConstructor() {
        Review review = new Review("Delicious food", Rating.EXCELLENT);
        assertEquals("Delicious food", review.getComment());
        assertEquals(Rating.EXCELLENT, review.getRating());
        assertNotNull(review.getCreatedAt());
    }

    @Test
    public void testSettersAndGetters() {
        Review review = new Review();
        LocalDate customDate = LocalDate.of(2023, 1, 1);
        review.setId(10);
        review.setComment("Excellent experience");
        review.setRating(Rating.EXCELLENT);
        review.setCreatedAt(customDate);

        assertEquals(10, review.getId(), "Το id δεν αντιστοιχεί");
        assertEquals("Excellent experience", review.getComment(), "Το comment δεν αντιστοιχεί");
        assertEquals(Rating.EXCELLENT, review.getRating(), "Το rating δεν αντιστοιχεί");
        assertEquals(customDate, review.getCreatedAt(), "Το createdAt δεν αντιστοιχεί");
    }

    @Test
    void testGettersAndSetters() {
        Review review = new Review();
        review.setId(10);
        review.setComment("Nice ambiance");
        review.setRating(Rating.GOOD);
        review.setCreatedAt(LocalDate.of(2024, 2, 10));
        review.setRestaurant(restaurant);

        assertEquals(10, review.getId());
        assertEquals("Nice ambiance", review.getComment());
        assertEquals(Rating.GOOD, review.getRating());
        assertEquals(LocalDate.of(2024, 2, 10), review.getCreatedAt());
        assertEquals(restaurant, review.getRestaurant());
    }

    @Test
    public void testEqualsAndHashCodeWithNullId() {
        LocalDate today = LocalDate.now();

        Review review1 = new Review("Nice", Rating.GOOD);
        review1.setCreatedAt(today);

        Review review2 = new Review("Nice", Rating.GOOD);
        review2.setCreatedAt(today);

        // Επειδή και τα δύο id είναι null, η σύγκριση γίνεται με βάση το comment, rating και createdAt
        assertEquals(review1, review2, "Οι δύο κριτικές θα πρέπει να είναι ίσες");
        assertEquals(review1.hashCode(), review2.hashCode(), "Τα hashCode πρέπει να είναι ίσα");

        // Αλλάζουμε το comment και επαληθεύουμε ότι δεν είναι ίσες πλέον
        review2.setComment("Not so nice");
        assertNotEquals(review1, review2, "Οι δύο κριτικές με διαφορετικό comment δεν πρέπει να είναι ίσες");
    }

    @Test
    public void testEqualsAndHashCodeWithNonNullId() {
        LocalDate today = LocalDate.now();

        Review review1 = new Review("Good", Rating.GOOD);
        review1.setCreatedAt(today);
        review1.setId(1);

        Review review2 = new Review("Good", Rating.GOOD);
        review2.setCreatedAt(today);
        review2.setId(1);

        assertEquals(review1, review2, "Οι δύο κριτικές με ίδιο id και τιμές θα πρέπει να είναι ίσες");
        assertEquals(review1.hashCode(), review2.hashCode(), "Τα hashCode πρέπει να είναι ίσα");

        // Αλλάζουμε το rating σε ένα από τα αντικείμενα και ελέγχουμε ότι δεν είναι ίσα πλέον
        review2.setRating(Rating.POOR);
        assertNotEquals(review1, review2, "Οι δύο κριτικές με διαφορετικό rating δεν πρέπει να είναι ίσες");
    }

    @Test
    public void testEqualsWithDifferentTypesAndNull() {
        Review review = new Review("Good", Rating.GOOD);

        assertNotEquals(null, review, "Το review δεν πρέπει να είναι ίσο με null");
        assertNotEquals("string", review, "Το review δεν πρέπει να είναι ίσο με αντικείμενο διαφορετικού τύπου");
        assertEquals(review, review, "Το review πρέπει να είναι ίσο με τον εαυτό του");
    }

    @Test
    public void testCustomer() {
        Review review3 = new Review("Its was nice", Rating.GOOD);
        Customer customer7 = new Customer("Kostas1", "1tugiktorpe","Kostas", "Papadopoulos","kostaspap1@gmail.com","6984698563");

        review3.setCustomer(customer7);

        assertEquals("Its was nice",review3.getComment());
        assertEquals("Kostas1",review3.getCustomer().getUsername());
    }
}
