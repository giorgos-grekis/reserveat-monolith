package gr.aueb.reserveat;
import gr.aueb.resreveat.domain.Day;
import gr.aueb.resreveat.representation.*;
import gr.aueb.resreveat.request.CreateRestaurant;

import java.util.Collections;
import java.util.List;

public class Fixture {

    public static String API_ROOT  = "http://localhost:8081";

    public static TableRepresentation getTableRepresentation() {
        TableRepresentation tableRepresentation = new TableRepresentation();
//        tableRepresentation.id = 1;
        tableRepresentation.tableNumber = 5;
        tableRepresentation.capacity = 4;
        return tableRepresentation;
    }

    public static class Review {

        public static int id = 0;
        public static String comment = "The food was good";
        public static String rating = "VERY_GOOD";
        public static String created_at ="2025-05-01";
        public static String customer ="Kostas1";
        public static Integer restaurant_id= 0;
    }

    public static CreateRestaurant getCreateRestaurantRequest() {
        GeneralScheduleRepresentation generalSchedule = new GeneralScheduleRepresentation();
        generalSchedule.openingTime = "12:00:00";
        generalSchedule.closingTime = "18:00:00";
        generalSchedule.day = Day.MONDAY;

        SpecialScheduleRepresentation specialSchedule = new SpecialScheduleRepresentation();
        specialSchedule.openingTime = "11:00:00";
        specialSchedule.closingTime = "20:00:00";
        specialSchedule.date = "--12-25";

        // Creating peak zones
        PeakZoneRepresentation peakZone1 = new PeakZoneRepresentation();
        peakZone1.day = "SUNDAY";

        PeakZoneRepresentation peakZone2 = new PeakZoneRepresentation();
        peakZone2.season = "SUMMER";

        // Creating RestaurantRepresentation
        RestaurantRepresentation restaurant = new RestaurantRepresentation();
        restaurant.name = "my-res";
        restaurant.phoneNumber = "6911223344";
        restaurant.cuisineType = "no type";
        restaurant.address = "Str, 3, athens, 12345, Greece";
        restaurant.generalSchedules = List.of(generalSchedule);
        restaurant.specialSchedules = List.of(specialSchedule);
        restaurant.peakZones = List.of(peakZone1, peakZone2);

        // Creating tables
        TableRepresentation table1 = new TableRepresentation();
        table1.tableNumber = 1;
        table1.capacity = 4;

        TableRepresentation table2 = new TableRepresentation();
        table2.tableNumber = 2;
        table2.capacity = 4;

        TableRepresentation table3 = new TableRepresentation();
        table3.tableNumber = 3;
        table3.capacity = 6;

        // Creating main object
        CreateRestaurant reservationRequest = new CreateRestaurant();
        reservationRequest.restaurant = restaurant;
        reservationRequest.tables = List.of(table1, table2, table3);
        reservationRequest.floorManager = "admin";

        return reservationRequest;
    }
}