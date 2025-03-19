package gr.aueb.reserveat.domain;

import gr.aueb.resreveat.contacts.Address;
import gr.aueb.resreveat.contacts.TelephoneNumber;
import gr.aueb.resreveat.contacts.ZipCode;
import gr.aueb.resreveat.domain.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalTime;
import java.time.MonthDay;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class RestaurantTest {

    private Restaurant restaurant;
    GeneralSchedule gs1;
    GeneralSchedule gs2;
    SpecialSchedule ss1;
    PeakZone pz1;
    PeakZone pz2;
    private Review review1, review2;
    private Table table1, table2;
    Owner owner;

    @BeforeEach
    public void setUp() {
        Address address = new Address("Papagou", "90", "Athens", "15772", "Greece");

        this.restaurant = new Restaurant("mike-restaurant", "greek-cyprus-cuisine");

        this.gs1 = new GeneralSchedule(Day.MONDAY, LocalTime.of(12, 0), LocalTime.of(20, 30));
        this.gs2 = new GeneralSchedule(Day.SATURDAY, LocalTime.of(9, 0), LocalTime.of(23, 30));
        this.ss1 = new SpecialSchedule(MonthDay.of(12, 25), LocalTime.of(10, 0), LocalTime.of(15, 30));
        restaurant.addSchedule(gs1);
        restaurant.addSchedule(gs2);
        restaurant.addSchedule(ss1);

        this.pz1 = new PeakZone(Season.SUMMER, null, null, null);
        this.pz2 = new PeakZone(null, Day.MONDAY, LocalTime.of(12, 0), LocalTime.of(16, 0));
        restaurant.addPeakZone(pz1);
        restaurant.addPeakZone(pz2);

        review1 = new Review( "Excellent!", Rating.EXCELLENT);
        review2 = new Review( "Average", Rating.GOOD);
        restaurant.addReview(review1);
        restaurant.addReview(review2);

        table1 = new Table(1, restaurant);
        table2 = new Table(2, restaurant);
        restaurant.addTable(table1);
        restaurant.addTable(table2);

        this.owner = new Owner("Mike13","12345678","Mike", "kyriakou","mikemike@gmail.com");
        restaurant.setOwner(owner);
    }

    @Test
    public void getSchedules(){
        Set<Schedule> allSchedules = restaurant.getSchedules();

        assertEquals(3, allSchedules.size());
    }

    @Test
    public void addSameDaySchedule(){
        GeneralSchedule testGS1 = new GeneralSchedule(Day.MONDAY, LocalTime.of(9, 0), LocalTime.of(23, 30));
        GeneralSchedule testGS2 = new GeneralSchedule(Day.TUESDAY, LocalTime.of(9, 0), LocalTime.of(23, 30));
        restaurant.addSchedule(testGS1);
        restaurant.addSchedule(testGS2);

        assertEquals(4, restaurant.getSchedules().size());
    }

    @Test
    public void addSameDateSchedule(){
        SpecialSchedule testSS1 = new SpecialSchedule(MonthDay.of(12, 25), LocalTime.of(10, 0), LocalTime.of(16, 30));
        SpecialSchedule testSS2 = new SpecialSchedule(MonthDay.of(1, 25), LocalTime.of(10, 0), LocalTime.of(16, 30));
        restaurant.addSchedule(testSS1);
        restaurant.addSchedule(testSS2);

        assertEquals(4, restaurant.getSchedules().size());
    }

    @Test
    public void getOpeningClosingTimeForDay(){
        GeneralSchedule testGS1 = new GeneralSchedule(Day.MONDAY, LocalTime.of(9, 0), LocalTime.of(23, 30));
        restaurant.addSchedule(testGS1);

        assertEquals(LocalTime.of(9,0), restaurant.getOpenTimeForDay(Day.MONDAY));
        assertEquals(LocalTime.of(23, 30), restaurant.getCloseTimeForDay(Day.MONDAY));
    }

    @Test
    public void getOpeningClosingTimeForDate(){
        SpecialSchedule testSS1 = new SpecialSchedule(MonthDay.of(12, 25), LocalTime.of(10, 0), LocalTime.of(16, 30));
        restaurant.addSchedule(testSS1);

        assertEquals(LocalTime.of(10,0), restaurant.getOpenTimeForDate(MonthDay.of(12, 25)));
        assertEquals(LocalTime.of(16, 30), restaurant.getCloseTimeForDate(MonthDay.of(12, 25)));
    }

    @Test
    public void getNullTime(){
        assertNull(restaurant.getOpenTimeForDay(Day.WEDNESDAY));
        assertNull(restaurant.getOpenHoursForDate(MonthDay.of(11, 25)));
    }

    @Test
    public void removeSchedules(){
        restaurant.removeAllSchedules();

        assertEquals(0, restaurant.getSchedules().size());
    }

    @Test
    public void removeScheduleForDay(){
        restaurant.removeScheduleForDay(Day.MONDAY);

        assertEquals(2, restaurant.getSchedules().size());
    }

    @Test
    public void removeScheduleForDate(){
        restaurant.removeScheduleForDate(MonthDay.of(12, 25));

        assertEquals(2, restaurant.getSchedules().size());

    }

    @Test
    public void getPeakZones(){
        assertEquals(2, restaurant.getPeakZones().size());
    }

    @Test
    public void removePeakZone(){
        restaurant.removePeakZone(pz1);

        assertEquals(1, restaurant.getPeakZones().size());
        assertNull(pz1.getRestaurant());
    }

    @Test
    public void removeAllPeakZones(){
        restaurant.removeAllPeakZones();

        assertEquals(0, restaurant.getPeakZones().size());
        assertNull(pz1.getRestaurant());
        assertNull(pz2.getRestaurant());
    }

    @Test
    public void changeName(){
        restaurant.setName("thanos-restaurant");

        assertEquals("thanos-restaurant", restaurant.getName());
    }

    @Test
    public void changeCuisineType(){
        String type = "this type";
        restaurant.setCuisineType(type);

        assertEquals(type, restaurant.getCuisineType());
    }

    @Test
    public void setAddress(){
        String zipCode = "12343";
        Restaurant my_res = new Restaurant("mike-restaurant", "greek-cyprus-cuisine");
        Address address = new Address("Test", "90", "Athens", zipCode, "Greece");
        my_res.setAddress(address);

        assertEquals(address, my_res.getAddress());
        assertEquals(zipCode, my_res.getAddress().getZipCode().getCode());
    }

    @Test
    public void getRestaurantOwner(){
        Owner o = restaurant.getOwner();

        assertEquals(o, restaurant.getOwner());
    }

    @Test
    public void changeRestaurantOwner(){
        Owner o = new Owner("newowner", "1212121232", "New", "Owner", "newowner@gmail.com");
        restaurant.setOwner(o);

        assertEquals(o, restaurant.getOwner());
    }

//    @Test
//    public void setRestaurantFloorManager(){
//        FloorManager floorManager = new FloorManager("Mike13","12345678","Mike", "kyriakou","mikemike@gmail.com");
////        restaurant.setManager(floorManager);
//
//        assertEquals(floorManager, restaurant.getManager());
//    }

    @Test
    public void setTelephoneNumber(){
        TelephoneNumber number = new TelephoneNumber("2101234567");
        restaurant.setTelephoneNumber(number);

        assertEquals(number, restaurant.getTelephoneNumber());
    }

    @Test
    public void setInvalidTelephoneNumber(){
        assertThrows(IllegalArgumentException.class, () -> restaurant.setTelephoneNumber("123"));
    }



    @Test
    public void testGettersAndSetters() {
        assertEquals("mike-restaurant", restaurant.getName());

        restaurant.setName("Updated Name");
        assertEquals("Updated Name", restaurant.getName());
        assertEquals("greek-cyprus-cuisine", restaurant.getCuisineType());

        restaurant.setCuisineType("Italian");
        assertEquals("Italian", restaurant.getCuisineType());
    }

    @Test
    public void testSchedules() {
        assertEquals(3, restaurant.getSchedules().size());
        restaurant.removeScheduleForDay(Day.MONDAY);
        assertEquals(2, restaurant.getSchedules().size());
        restaurant.removeScheduleForDate(MonthDay.of(12, 25));
        assertEquals(1, restaurant.getSchedules().size());
        restaurant.removeAllSchedules();
        assertEquals(0, restaurant.getSchedules().size());
    }


    @Test
    public void testPeakZones() {
        assertEquals(2, restaurant.getPeakZones().size());
        restaurant.removePeakZone(pz1);
        assertEquals(1, restaurant.getPeakZones().size());
        restaurant.removeAllPeakZones();
        assertEquals(0, restaurant.getPeakZones().size());
    }

    @Test
    public void testReviews() {
        assertEquals(2, restaurant.getReviews().size());
        restaurant.removeReview(review1);
        assertEquals(1, restaurant.getReviews().size());
    }

    @Test
    public void testTables() {
        assertEquals(2, restaurant.getTables().size());
        restaurant.removeTable(table1);
        assertEquals(1, restaurant.getTables().size());
    }

    @Test
    public void testToString() {
        assertTrue(restaurant.toString().contains("mike-restaurant"));
    }

    @Test
    public void testSetAddressWithParameters() {
        String street = "Test Street";
        String number = "123";
        String city = "Test City";
        ZipCode zipCode = new ZipCode("54321");
        String country = "Test Country";

        restaurant.setAddress(street, number, city, zipCode, country);

        Address expectedAddress = new Address(street, number, city, zipCode, country);
        assertEquals(expectedAddress, restaurant.getAddress());
    }

}
