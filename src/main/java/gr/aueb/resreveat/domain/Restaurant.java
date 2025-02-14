package gr.aueb.resreveat.domain;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "restaurants")
public class Restaurant {

    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    @Column(name = "name")
    private String name;

    @Column(name = "cuisine_type")
    private String cuisineType;

    @Column(name = "address")
    private String address;

    @Column(name = "phone_number")
    private String phoneNumber;

    @OneToMany(mappedBy = "restaurant")
    private Set<Schedule> schedules = new HashSet<Schedule>();

    public Restaurant() {}

    public Restaurant(String name, String cuisineType) {
        this.name = name;
        this.cuisineType = cuisineType;
    }

}
