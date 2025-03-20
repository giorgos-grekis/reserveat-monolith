package gr.aueb.resreveat.representation;

import io.quarkus.runtime.annotations.RegisterForReflection;

@RegisterForReflection
public class TableRepresentation {

    public Integer id;
    public Integer tableNumber;
    public Integer capacity;
//    public Integer restaurantId;  // Αποθηκεύουμε μόνο το ID αντί για ολόκληρο το Restaurant
}
