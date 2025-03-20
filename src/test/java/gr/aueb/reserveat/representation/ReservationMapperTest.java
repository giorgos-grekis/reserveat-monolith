//package gr.aueb.resreveat.representation;
package gr.aueb.resreveat.representation;

import gr.aueb.resreveat.domain.Reservation;
import gr.aueb.resreveat.domain.Table;
import gr.aueb.resreveat.domain.Customer;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ReservationMapperTest  {

    private final ReservationMapper reservationMapper = Mappers.getMapper(ReservationMapper.class);

    @Test
    void testToRepresentation() {
        Table table = new Table();
        table.setId(1);

        Customer customer = new Customer();
        customer.setUsername("john_doe");

        Reservation reservation = new Reservation();
        reservation.setId(100);
        reservation.setTable(table);
        reservation.setCustomer(customer);

        ReservationRepresentation representation = reservationMapper.toRepresentation(reservation);

        assertNotNull(representation);
        assertEquals(reservation.getId(), representation.id);
        assertEquals(reservation.getTable().getId(), representation.tableId);
        assertEquals(reservation.getCustomer().getUsername(), representation.customerUsername);
    }

//    @Test
//    void testToModel() {
//        ReservationRepresentation representation = new ReservationRepresentation();
//        representation.id = 100;
//        representation.tableId = 1;
//        representation.customerUsername = "john_doe";
//
//        Reservation reservation = reservationMapper.toModel(representation);
//
//        assertNotNull(reservation);
//        assertEquals(representation.id, reservation.getId());
//        assertNull(reservation.getTable()); // Δεδομένου ότι το mapping αγνοεί το table
//        assertNull(reservation.getCustomer()); // Δεδομένου ότι το mapping αγνοεί το customer
//    }

    @Test
    void testToRepresentationList() {
        Table table = new Table();
        table.setId(1);

        Customer customer = new Customer();
        customer.setUsername("john_doe");

        Reservation reservation = new Reservation();
        reservation.setId(100);
        reservation.setTable(table);
        reservation.setCustomer(customer);

        List<Reservation> reservations = Collections.singletonList(reservation);
        List<ReservationRepresentation> representations = reservationMapper.toRepresentationList(reservations);

        assertNotNull(representations);
        assertEquals(1, representations.size());
        assertEquals(reservation.getId(), representations.get(0).id);
        assertEquals(reservation.getTable().getId(), representations.get(0).tableId);
        assertEquals(reservation.getCustomer().getUsername(), representations.get(0).customerUsername);
    }
}
