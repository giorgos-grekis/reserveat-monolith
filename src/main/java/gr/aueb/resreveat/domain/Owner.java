package gr.aueb.resreveat.domain;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@DiscriminatorValue("OWNER")
public class Owner extends Admin{

//    @OneToMany(mappedBy = "owner", fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST})
//    private Set<Restaurant> ownedRestaurants = new HashSet<Restaurant>();

    public Owner() {}

    public Owner(String username, String password, String firstName, String lastName, String email) {
        super(username, password, firstName, lastName, email);
    }

//    public Set<Restaurant> getOwnedRestaurants() {
//        return new HashSet<>(ownedRestaurants);
//    }
//
//    public void addOwnedRestaurant(Restaurant restaurant) {
//        ownedRestaurants.add(restaurant);
//    }
//
//    public void removeOwnedRestaurant(Restaurant restaurant) {
//        ownedRestaurants.remove(restaurant);
//    }

}



