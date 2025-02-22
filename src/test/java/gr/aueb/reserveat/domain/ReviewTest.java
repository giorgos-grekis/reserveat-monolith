package gr.aueb.reserveat.domain;

import gr.aueb.resreveat.domain.Review;
import gr.aueb.resreveat.domain.Rating;
import gr.aueb.resreveat.util.SystemDate;
import gr.aueb.reserveat.persistence.JPATest;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


public class ReviewTest extends JPATest {

    private Review review;

    @BeforeEach
    void setUp() {

        review = new Review("Great service!", Rating.EXCELLENT);
        review.setCreatedAt(SystemDate.now());
        em.persist(review);
        em.flush();
    }

    @Test
    void testSaveAndFindById() {
        Review found = em.find(Review.class, review.getId());
        assertNotNull(found);
        assertEquals("Great service!", found.getComment());
        assertEquals(Rating.EXCELLENT, found.getRating());
        assertEquals(SystemDate.now(), found.getCreatedAt());
    }

    @Test
    void testUpdateReview() {
        review.setComment("Updated comment");
        review.setRating(Rating.GOOD);
        em.merge(review);
        em.flush();

        Review updated = em.find(Review.class, review.getId());
        assertEquals("Updated comment", updated.getComment());
        assertEquals(Rating.GOOD, updated.getRating());
    }

    @Test
    void testDeleteReview() {
        em.remove(review);
        em.flush();

        Review deleted = em.find(Review.class, review.getId());
        assertNull(deleted);
    }

    @Test
    void testReviewWithNullComment() {
        Review nullCommentReview = new Review(null, Rating.AVERAGE);
        em.persist(nullCommentReview);
        em.flush();

        Review found = em.find(Review.class, nullCommentReview.getId());
        assertNotNull(found);
        assertNull(found.getComment());
        assertEquals(Rating.AVERAGE, found.getRating());
    }
}
