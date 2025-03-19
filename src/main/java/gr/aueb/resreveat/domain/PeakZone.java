package gr.aueb.resreveat.domain;

import jakarta.persistence.*;

import java.time.LocalTime;

@Entity
@jakarta.persistence.Table(name = "peak_zones")
public class PeakZone {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @Enumerated(EnumType.STRING)
    @Column(name = "season")
    private Season season;

    @Enumerated(EnumType.STRING)
    @Column(name = "peak_day")
    private Day day;

    @Column(name = "time_from")
    private LocalTime timeFrom;

    @Column(name = "time_to")
    private LocalTime timeTo;

    @ManyToOne
    @JoinColumn(name = "restaurant_id")
    private Restaurant restaurant;

    public PeakZone() {}

    public PeakZone(Season season, Day day, LocalTime timeFrom, LocalTime timeTo) {
        this.season = season;
        this.day = day;
        this.timeFrom = timeFrom;
        this.timeTo = timeTo;
    }

//    public Restaurant getRestaurant() {
//        return restaurant;
//    }
//
//    public void setRestaurant(Restaurant restaurant) {
//        this.restaurant = restaurant;
//    }

    @Override
    public String toString() {
//        if(restaurant != null) {
//            return String.format("Peak Zone: %s, Season = %s, Day = %s, Time Zone = %s - %s",restaurant, season, day, timeFrom, timeTo);
//        }
        return String.format("Peak Zone, Season = %s, Day = %s, Time Zone = %s - %s", season, day, timeFrom, timeTo);
    }
}
