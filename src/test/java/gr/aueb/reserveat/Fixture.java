package gr.aueb.reserveat;
import gr.aueb.resreveat.representation.TableRepresentation;

public class Fixture {

    public static TableRepresentation getTableRepresentation() {
        TableRepresentation tableRepresentation = new TableRepresentation();
        tableRepresentation.id = 1;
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

    public static String API_ROOT  = "http://localhost:8081";
}