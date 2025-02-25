package gr.aueb.resreveat.domain;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;


@Entity
@DiscriminatorValue("FLOORMANAGER")
public class FloorManager extends Admin{

    @OneToOne(mappedBy = "manager")
    private Restaurant restaurant;

    public FloorManager() {}

    public FloorManager(String username, String password, String firstName, String lastName , String email) {
        super(username, password , firstName , lastName ,email );
    }

    public Restaurant getRestaurant() {
        return restaurant;
    }

    public void setRestaurant(Restaurant restaurant) {
        this.restaurant = restaurant;
    }
}
