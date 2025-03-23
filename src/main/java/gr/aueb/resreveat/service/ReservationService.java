package gr.aueb.resreveat.service;


import gr.aueb.resreveat.domain.*;
import gr.aueb.resreveat.dto.StatusUpdateRequest;
import gr.aueb.resreveat.persistence.*;
import gr.aueb.resreveat.representation.ReservationMapper;
import gr.aueb.resreveat.representation.ReservationRepresentation;
import gr.aueb.resreveat.util.SystemDate;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.ForbiddenException;
import jakarta.ws.rs.NotAuthorizedException;
import jakarta.ws.rs.core.Response;

import java.time.LocalDate;
import java.util.List;

@RequestScoped
public class ReservationService {

    @Inject
    ReservationRepository reservationRepository;

    @Inject
    ReservationMapper reservationMapper;

    @Inject
    TableRepository tableRepository;

    @Inject
    RestaurantRepository restaurantRepository;

    @Inject
    FloorManagerRepository floorManagerRepository;


        public List<Reservation> superUserGetAllReservations(String username, String password) {
        //  Αν δεν δοθούν στοιχεία, απορρίπτουμε το αίτημα
        if (username == null || password == null) {
            throw new NotAuthorizedException("Missing username or password.");
        }

        //  Αν τα credentials δεν είναι "userUser"
        if (!"superUser".equals(username) || !"superUser".equals(password)) {
            throw new ForbiddenException("Access denied");
        }

        return reservationRepository.findAllReservations();
    }


    @Transactional
    public ReservationRepresentation createReservation(ReservationRepresentation reservationRep) {
//        // Αναζητάμε το τραπέζι με το id
//        Table table = tableRepository.findById(reservationRep.tableId);
//        if (table == null) {
//            throw new RuntimeException("Table not found");
//        }
//
//        // Αναζητούμε το εστιατόριο με το id
//        Restaurant restaurant = restaurantRepository.findById(reservationRep.restaurantId);
//        if (restaurant == null) {
//            throw new RuntimeException("Restaurant not found");
//        }

        // Αναζητούμε το εστιατόριο με το id
        Restaurant restaurant = restaurantRepository.findById(reservationRep.restaurantId);
        if (restaurant == null) {
            throw new RuntimeException("Restaurant not found");
        }


        // Παίρνουμε την ημερομηνία από το reservationTime
        LocalDate reservationDate = reservationRep.reservationTime.toLocalDate();

        // Βρίσκουμε διαθέσιμο τραπέζι
        Zone timeZone = Zone.valueOf(reservationRep.timeZone);
        Table availableTable = tableRepository.findAvailableTable(restaurant, timeZone, reservationDate);

        // **Διόρθωση:** Προσθήκη ελέγχου αν το `availableTable` είναι `null`
        if (availableTable == null) {
            throw new RuntimeException("No available tables for the selected time zone on this date");
        }

        // Ελέγχουμε αν υπάρχει άλλη κράτηση για το ίδιο τραπέζι την ίδια ώρα και zone
        // Ελέγχουμε αν υπάρχει άλλη κράτηση για το ίδιο τραπέζι και την ίδια ζώνη
//        boolean isTableReserved = reservationRepository.existsByTableAndTimeZone(table, Zone.valueOf(reservationRep.timeZone));
//        if (isTableReserved) {
//            throw new RuntimeException("This table is already reserved for the selected time zone");
//        }

        Reservation reservation = reservationMapper.toModel(reservationRep);
        reservationMapper.connectToEntities(reservationRep, reservation);


        reservation.setTable(availableTable);

        // σημερινή ημερομηνία
        reservation.setCreatedAt(SystemDate.now());

        // Ορισμός status σε PENDING
        reservation.setCurrentStatus(Status.PENDING);

        reservationRepository.save(reservation);
        return reservationMapper.toRepresentation(reservation);
    }


    @Transactional
    public Response updateReservationStatus(Integer reservationId, StatusUpdateRequest newStatus, String username) {
        // Ελέγχουμε αν ο χρήστης είναι αυθεντικοποιημένος και είναι FLOOR_MANAGER

        if (newStatus == null || newStatus.currentStatus == null) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Missing status value")
                    .build();
        }

        System.out.printf("username: %s%n", username);
        if (username == null || !isFloorManager(username)) {
            return Response.status(Response.Status.FORBIDDEN)
                    .entity("You do not have permission to change the status")
                    .build();
        }

        // Μετατρέπουμε το String σε Enum
        Status status;
        try {
            status = Status.valueOf(newStatus.currentStatus.toUpperCase());
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Invalid status value")
                    .build();
        }

        // Βρίσκουμε την κράτηση
        Reservation reservation = reservationRepository.findById(reservationId);
        if (reservation == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Reservation not found")
                    .build();
        }

        // Ενημερώνουμε το status της κράτησης
        reservation.setCurrentStatus(status);

        // Αποθηκεύουμε τη νέα κατάσταση
        reservationRepository.save(reservation);


        ReservationRepresentation reservationRepresentation =  reservationMapper.toRepresentation(reservation);

        return Response.ok(reservationRepresentation).build();
    }



    // Έλεγχος αν ο χρήστης είναι FLOOR_MANAGER
    private boolean isFloorManager(String username) {
        return floorManagerRepository.findByUsername(username) != null; // Αν υπάρχει FloorManager με το username, είναι FLOOR_MANAGER
    }

}
