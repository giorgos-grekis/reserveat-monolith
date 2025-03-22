package gr.aueb.resreveat.domain;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToOne;

@Entity
@DiscriminatorValue("FLOOR_MANAGER")
public class FloorManager extends Admin {

//    @OneToOne(mappedBy = "manager")
//    private Restaurant restaurant;

    public FloorManager() {}

    public FloorManager(String username, String password, String firstName, String lastName, String email) {
        super(username, password, firstName, lastName, email);
    }

//    public Restaurant getRestaurant() {
//        return restaurant;
//    }

//    public void setRestaurant(Restaurant restaurant) {
//        this.restaurant = restaurant;
//    }

//    // Μέθοδος για ενημέρωση της κατάστασης μιας κράτησης
//    public void updateReservationStatus(Reservation reservation, Status newStatus) {
//        if (reservation == null || newStatus == null) {
//            throw new IllegalArgumentException("Η κράτηση και η νέα κατάσταση δεν πρέπει να είναι null");
//        }
//        // Αν υπάρχει ορισμένο restaurant για τον FloorManager, ελέγχουμε ότι η κράτηση ανήκει σε αυτό
//        if (this.restaurant != null && reservation.getTable() != null) {
//            if (!this.restaurant.equals(reservation.getTable().getRestaurant())) {
//                throw new IllegalArgumentException("Η κράτηση δεν ανήκει στο restaurant που διαχειρίζεται ο FloorManager");
//            }
//        }
//        reservation.setCurrentStatus(newStatus);
//    }
}
