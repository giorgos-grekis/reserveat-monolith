package gr.aueb.resreveat.domain;

import gr.aueb.resreveat.util.SystemDate;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.Objects;

@Entity
@Table(name = "review")
public class Review {

    // TODO: add relationship with Customer
    // TODO: add relationship with Restaurant


    @Id
    @Column(name="id")
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name="comment")
    private String comment;

    @Enumerated(EnumType.STRING)
    @Column(name="rating")
    private Rating rating;

    @Column(name="created_at")
    private LocalDate createdAt = SystemDate.now();

    public Review() {
    }

    public Review(String comment, Rating rating) {
        this.comment = comment;
        this.rating = rating;
    }

    //   Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public Rating getRating() {
        return rating;
    }

    public void setRating(Rating rating) {
        this.rating = rating;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Review review = (Review) o;
        return Objects.equals(id, review.id) && Objects.equals(comment, review.comment) && rating == review.rating && Objects.equals(createdAt, review.createdAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, comment, rating, createdAt);
    }
}
