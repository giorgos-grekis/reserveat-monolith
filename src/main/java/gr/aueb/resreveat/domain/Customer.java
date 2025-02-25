package gr.aueb.resreveat.domain;

import gr.aueb.resreveat.contacts.Address;
import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
public class Customer extends User {

    private String phoneNumber;
    @Embedded
    private Address address;

    @OneToMany(mappedBy = "customer", cascade = {CascadeType.PERSIST,CascadeType.REMOVE}, fetch = FetchType.LAZY)
    private Set<Review> review = new HashSet<Review>();

    @OneToMany(mappedBy = "customer",cascade = {CascadeType.PERSIST}, fetch = FetchType.LAZY)
    private Set<Reservation> reservation = new HashSet<Reservation>();

    public Customer() {
    }

    public Customer(String username, String password, String firstName, String lastName, String email) {
        super(username, password, firstName, lastName,email);
    }

    public Customer(String username, String password, String firstName, String lastName, String email, String phoneNumber, Address address) {
        super(username, password, firstName, lastName, email);
        this.phoneNumber = phoneNumber;
        this.address = address == null ? new Address() : address;

    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public Address getAddress() {
        return address;
    }

   public Set<Review> getReview(){
        return new HashSet<>(review);
   }

    public void addReview(Review review) {
        if (review == null) return;
        this.review.add(review);
        review.setCustomer(this);
    }

    public void removeReview(Review review) {
        if (review == null || !this.review.contains(review)) return;
        this.review.remove(review);
        review.setCustomer(null);
    }

    public Set<Reservation> getReservation() {
        return new HashSet<>(reservation);
    }

    public void addReservation(Reservation reservation) {
        if (reservation == null) return;
        this.reservation.add(reservation);
        reservation.setCustomer(this);
    }

    public void removeReservation(Reservation reservation) {
        if (reservation == null || !this.reservation.contains(reservation)) return;
        this.reservation.remove(reservation);
        reservation.setCustomer(null);
    }
}


