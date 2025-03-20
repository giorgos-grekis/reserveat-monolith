package gr.aueb.resreveat.representation;

import gr.aueb.resreveat.domain.Rating;
import gr.aueb.resreveat.domain.Review;
import gr.aueb.resreveat.domain.Restaurant;
import gr.aueb.resreveat.domain.Customer;
import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

@QuarkusTest
class ReviewMapperTest {

    @Inject
    ReviewMapper reviewMapper;

    @Test
    void testToRepresentation() {
        // Δημιουργία Review
        Restaurant restaurant = new Restaurant();

        Customer customer = new Customer();
        customer.setUsername("john_doe");

        Review review = new Review();
        review.setId(1);
        review.setComment("Excellent service!");
        review.setRating(Rating.GOOD);
        review.setCreatedAt(LocalDate.of(2024, 3, 20));
        review.setRestaurant(restaurant);
        review.setCustomer(customer);

        // Mapping σε ReviewRepresentation
        ReviewRepresentation representation = reviewMapper.toRepresentation(review);

        assertNotNull(representation);
        assertEquals(1, representation.id);
        assertEquals("Excellent service!", representation.comment);
//        assertEquals(Rating.GOOD, representation.rating);
        assertEquals("john_doe", representation.customerUsername);
    }

}
