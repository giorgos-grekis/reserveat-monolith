package gr.aueb.resreveat.domain;

import gr.aueb.resreveat.contacts.Address;
import gr.aueb.resreveat.contacts.TelephoneNumber;
import gr.aueb.resreveat.contacts.ZipCode;
import jakarta.persistence.*;

import java.time.LocalTime;
import java.time.MonthDay;
import java.util.*;

@Entity
@jakarta.persistence.Table(name = "restaurants")
public class Restaurant {

    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @Column(name = "name")
    private String name;

    @Column(name = "cuisine_type")
    private String cuisineType;

    @Embedded
    public Address address;

    @Embedded
    private TelephoneNumber phoneNumber;


    @OneToMany(mappedBy = "restaurant", fetch = FetchType.LAZY, cascade = {CascadeType.PERSIST, CascadeType.REMOVE})
    private Set<Schedule> schedules = new HashSet<Schedule>();

    @OneToMany(mappedBy = "restaurant")
    private Set<PeakZone> peakZones = new HashSet<PeakZone>();

    @OneToMany(mappedBy = "restaurant", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Review> reviews = new HashSet<>();

    @OneToMany(mappedBy = "restaurant", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Table> tables = new HashSet<>();

    @ManyToOne
    @JoinColumn(name = "owner")
    private Owner owner;

    @OneToOne
    @JoinColumn(name = "manager")
    private FloorManager manager;

    public Restaurant() {}

    public Restaurant(String name, String cuisineType) {
        this.name = name;
        this.cuisineType = cuisineType;
    }

    public Restaurant(String name, String cuisineType, Address address, String phoneNumber) {
        this.name = name;
        this.cuisineType = cuisineType;
        this.address = address;
        this.phoneNumber = new TelephoneNumber(phoneNumber);
    }

    public Integer getId() {
        return id;
    }

    public String getName(){
        return this.name;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getCuisineType(){
        return this.cuisineType;
    }

    public void setCuisineType(String cuisineType){
        this.cuisineType = cuisineType;
    }

    public Address getAddress(){
        return this.address;
    }

    public void setAddress(Address address){
        this.address = address;
    }

    public void setAddress(String street, String number, String city, ZipCode zipcode, String country){
        this.address = new Address(street, number, city, zipcode, country);
    }

    public Owner getOwner() {
        return owner;
    }

    public void setOwner(Owner owner) {
        if(this.owner != null){
            this.owner.removeOwnedRestaurant(this);
        }
        this.owner = owner;
        owner.addOwnedRestaurant(this);
    }

    public FloorManager getManager() {
        return manager;
    }

//    public void setManager(FloorManager manager) {
//        if (this.manager != null) {
//            this.manager.setRestaurant(null);
//        }
//        this.manager = manager;
//        this.manager.setRestaurant(this);
//    }

    public Set<Schedule> getSchedules() {
        return new HashSet<>(schedules);
    }

    public void addSchedule(Schedule schedule) {
        if (schedule instanceof GeneralSchedule generalSchedule) {
            this.addGeneralSchedule(generalSchedule);
        }
        else if(schedule instanceof SpecialSchedule specialSchedule) {
            this.addSpecialSchedule(specialSchedule);
        }
        schedule.setRestaurant(this);
    }

    private void addGeneralSchedule(GeneralSchedule schedule) {
        schedules.removeIf(s -> s instanceof GeneralSchedule generalSchedule && generalSchedule.getDay().equals(schedule.getDay()));
        schedules.add(schedule);
    }

    private void addSpecialSchedule(SpecialSchedule schedule) {
        schedules.removeIf(s -> s instanceof SpecialSchedule specialSchedule && specialSchedule.getDate().equals(schedule.getDate()));
        schedules.add(schedule);
    }

    public void removeAllSchedules() {
        for (Schedule s: schedules) {
            s.setRestaurant(null);
        }
        schedules.clear();
    }

    public void removeScheduleForDay(Day day) {
        Iterator<Schedule> iterator = schedules.iterator();
        while (iterator.hasNext()) {
            Schedule s = iterator.next();
            if (s instanceof GeneralSchedule generalSchedule && generalSchedule.getDay().equals(day)) {
                s.setRestaurant(null);
                iterator.remove();
            }
        }
    }

    public void removeScheduleForDate(MonthDay date) {
        Iterator<Schedule> iterator = schedules.iterator();
        while (iterator.hasNext()) {
            Schedule s = iterator.next();
            if (s instanceof SpecialSchedule specialSchedule && specialSchedule.getDate().equals(date)) {
                s.setRestaurant(null);
                iterator.remove();
            }
        }
    }

    private GeneralSchedule getScheduleForDay(Day day) {
        for(Schedule schedule : schedules) {
            if (!(schedule instanceof GeneralSchedule generalSchedule)) continue;

            if (generalSchedule.getDay().equals(day)) return generalSchedule;
        }
        return null;
    }

    public Map<String, LocalTime> getOpenHoursForDay(Day day){
        GeneralSchedule schedule = getScheduleForDay(day);
        if(schedule == null) return null;
        return Map.of("openTime",schedule.getOpeningTime(), "closeTime", schedule.getClosingTime());
    }

    public LocalTime getOpenTimeForDay(Day day) {
        Map<String, LocalTime> openHoursForDay = getOpenHoursForDay(day);
        if (openHoursForDay == null) return null;
        return openHoursForDay.get("openTime");
    }

    public LocalTime getCloseTimeForDay(Day day) {
        Map<String, LocalTime> openHoursForDay = getOpenHoursForDay(day);
        if (openHoursForDay == null) return null;
        return openHoursForDay.get("closeTime");
    }

    public SpecialSchedule getScheduleForDate(MonthDay date) {
        for(Schedule schedule : schedules) {
            if (!(schedule instanceof SpecialSchedule specialSchedule)) continue;

            if (specialSchedule.getDate().equals(date)) return specialSchedule;
        }
        return null;
    }

    public Map<String, LocalTime> getOpenHoursForDate(MonthDay date){
        SpecialSchedule schedule = getScheduleForDate(date);
        if(schedule == null) return null;
        return Map.of("openTime",schedule.getOpeningTime(), "closeTime", schedule.getClosingTime());
    }

    public LocalTime getOpenTimeForDate(MonthDay date) {
        Map<String, LocalTime> openHoursForDate = getOpenHoursForDate(date);
        if (openHoursForDate == null) return null;
        return openHoursForDate.get("openTime");
    }

    public LocalTime getCloseTimeForDate(MonthDay date) {
        Map<String, LocalTime> openHoursForDate = getOpenHoursForDate(date);
        if (openHoursForDate == null) return null;
        return openHoursForDate.get("closeTime");
    }

    public Set<PeakZone> getPeakZones() {
        return new HashSet<>(peakZones);
    }

    public void addPeakZone(PeakZone peakZone) {
        this.peakZones.add(peakZone);
        peakZone.setRestaurant(this);
    }

    public void removePeakZone(PeakZone peakZone) {
        this.peakZones.remove(peakZone);
        peakZone.setRestaurant(null);
    }

    public void removeAllPeakZones() {
        for (PeakZone peakZone : peakZones) {
            peakZone.setRestaurant(null);
        }
        peakZones.clear();
    }

    // Review Methods
    public Set<Review> getReviews() {
        return reviews;
    }

    public void addReview(Review review) {
        reviews.add(review);
        review.setRestaurant(this);
    }

    public void removeReview(Review review) {
        reviews.remove(review);
        review.setRestaurant(null);
    }

    // Table Methods
    public Set<Table> getTables() {
        return tables;
    }

    public void addTable(Table table) {
        tables.add(table);
        table.setRestaurant(this);
    }

    public void removeTable(Table table) {
        tables.remove(table);
        table.setRestaurant(null);
    }


    public TelephoneNumber getTelephoneNumber() {
        return this.phoneNumber;
    }

    public void setTelephoneNumber(String telephoneNumber) {
        this.phoneNumber = new TelephoneNumber(telephoneNumber);
    }

    public void setTelephoneNumber(TelephoneNumber telephoneNumber) {
        this.phoneNumber = telephoneNumber;
    }

    @Override
    public String toString() {
        return String.format("Restaurant Name: %s, %s", name, address);
    }

}
