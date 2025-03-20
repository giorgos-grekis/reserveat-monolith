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
}