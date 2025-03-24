package gr.aueb.resreveat.domain;

import gr.aueb.resreveat.util.SystemDate;
import jakarta.persistence.*;
import jakarta.persistence.Table;

import java.time.LocalDate;
import java.util.Objects;

@Entity
@Table(name = "reviews")
public class Review {


    @Id
    @Column(name="id")
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @Column(name="comment")
    private String comment;

    @Enumerated(EnumType.STRING)
    @Column(name="rating")
    private Rating rating;

    @Column(name="created_at")
    private LocalDate createdAt = SystemDate.now();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "restaurant_id", nullable = false)
    private Restaurant restaurant;

    @ManyToOne(fetch = FetchType.LAZY , optional = false)
    @JoinColumn(name="customer" ,nullable=false)
    private Customer customer;

    public Review() {
    }

    public Review(String comment, Rating rating) {
        this.comment = comment;
        this.rating = rating;
    }



    //   Getters and Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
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

    // TODO: Maybe remove setCreatedAt because we won't want to change this after creation.
    public void setCreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }

    public Restaurant getRestaurant() {
        return restaurant;
    }

    public void setRestaurant(Restaurant restaurant) {
        this.restaurant = restaurant;
    }

    public Customer getCustomer() {return customer;}

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;

        if (o == null || getClass() != o.getClass()) return false;

        Review review = (Review) o;


        if (id != null) return  id.equals(review.id) && Objects.equals(comment, review.comment) &&
                rating == review.rating &&
                Objects.equals(createdAt, review.createdAt);

        return Objects.equals(comment, review.comment) &&
                rating == review.rating &&
                Objects.equals(createdAt, review.createdAt);

    }

    @Override
    public int hashCode() {
        return Objects.hash(id, comment, rating, createdAt);
    }

//    public boolean validate() {
//        return false;
//    }
}
