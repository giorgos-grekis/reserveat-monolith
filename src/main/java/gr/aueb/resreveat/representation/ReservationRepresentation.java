package gr.aueb.resreveat.representation;

import io.quarkus.runtime.annotations.RegisterForReflection;
import java.time.LocalDate;
import java.time.LocalDateTime;

@RegisterForReflection
public class ReservationRepresentation {
    public Integer id;
    public Integer peopleAmount;
    public String timeZone;
    public LocalDateTime reservationTime;
    public String currentStatus;
    public LocalDate createdAt;
    public Integer tableId;
    public String customerUsername;
    public Integer restaurantId;
}