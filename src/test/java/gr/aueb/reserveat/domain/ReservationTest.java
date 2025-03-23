

package gr.aueb.reserveat.domain;
import gr.aueb.resreveat.domain.Reservation;
import gr.aueb.resreveat.domain.Status;
import gr.aueb.resreveat.domain.Table;
import gr.aueb.resreveat.domain.Zone;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class ReservationTest {

    @Test
    public void testDefaultConstructor() {
        Reservation reservation = new Reservation();

        assertNull(reservation.getId(), "Το id θα πρέπει να είναι null αρχικά");
        assertNull(reservation.getPeopleAmount(), "Το peopleAmount θα πρέπει να είναι null αρχικά");
        assertNull(reservation.getTimeZone(), "Το timeZone θα πρέπει να είναι null αρχικά");
        assertNull(reservation.getReservationTime(), "Το reservationTime θα πρέπει να είναι null αρχικά");
        assertNotNull(reservation.getCurrentStatus(), "Το currentStatus θα πρέπει να είναι null αρχικά");
        assertNotNull(reservation.getCreatedAt(), "Το createdAt δεν θα πρέπει να είναι null (αρχικοποιείται από SystemDate.now())");
        assertNull(reservation.getTable(), "Το table θα πρέπει να είναι null αρχικά");
    }

//    @Test
//    public void testParameterizedConstructor() {
//        Table table = new Table(4);
//        Integer peopleAmount = 5;
//        Zone timeZone = Zone.LUNCH;
//        LocalDateTime reservationTime = LocalDateTime.of(2023, 5, 20, 12, 30);
//        Status currentStatus = Status.CONFIRMED;
//
//        Reservation reservation = new Reservation(table, peopleAmount, timeZone, reservationTime, currentStatus);
//
//        assertNull(reservation.getId(), "Το id θα πρέπει να είναι null αν δεν έχει οριστεί");
//        assertEquals(peopleAmount, reservation.getPeopleAmount(), "Το peopleAmount δεν αντιστοιχεί");
//        assertEquals(timeZone, reservation.getTimeZone(), "Το timeZone δεν αντιστοιχεί");
//        assertEquals(reservationTime, reservation.getReservationTime(), "Το reservationTime δεν αντιστοιχεί");
//        assertEquals(currentStatus, reservation.getCurrentStatus(), "Το currentStatus δεν αντιστοιχεί");
//        assertEquals(table, reservation.getTable(), "Το table δεν αντιστοιχεί");
//        assertNotNull(reservation.getCreatedAt(), "Το createdAt δεν θα πρέπει να είναι null");
//    }

    @Test
    public void testSettersAndGetters() {
        Reservation reservation = new Reservation();
        Table table = new Table(6);
        Integer peopleAmount = 3;
        Zone timeZone = Zone.DINNER;
        LocalDateTime reservationTime = LocalDateTime.of(2023, 12, 25, 19, 0);
        Status currentStatus = Status.PENDING;
        LocalDate createdAt = LocalDate.of(2023, 1, 1);

        reservation.setId(100);
        reservation.setPeopleAmount(peopleAmount);
        reservation.setTimeZone(timeZone);
        reservation.setReservationTime(reservationTime);
        reservation.setCurrentStatus(currentStatus);
        reservation.setCreatedAt(createdAt);
        reservation.setTable(table);

        assertEquals(100, reservation.getId());
        assertEquals(peopleAmount, reservation.getPeopleAmount());
        assertEquals(timeZone, reservation.getTimeZone());
        assertEquals(reservationTime, reservation.getReservationTime());
        assertEquals(currentStatus, reservation.getCurrentStatus());
        assertEquals(createdAt, reservation.getCreatedAt());
        assertEquals(table, reservation.getTable());
    }

//    @Test
//    public void testEqualsAndHashCodeWithNullId() {
//
//        Table table = new Table(4);
//        Integer peopleAmount = 2;
//        Zone timeZone = Zone.BREAKFAST;
//        LocalDateTime reservationTime = LocalDateTime.of(2023, 6, 15, 9, 30);
//        Status currentStatus = Status.PENDING;
//        LocalDate createdAt = LocalDate.now();
//
//        Reservation reservation1 = new Reservation(table, peopleAmount, timeZone, reservationTime, currentStatus);
//        reservation1.setCreatedAt(createdAt);
//
//        Reservation reservation2 = new Reservation(table, peopleAmount, timeZone, reservationTime, currentStatus);
//        reservation2.setCreatedAt(createdAt);
//
//        assertEquals(reservation1, reservation2, "Reservations με ίδιες τιμές και null id θα πρέπει να είναι ίσες");
//        assertEquals(reservation1.hashCode(), reservation2.hashCode(), "Τα hashCode θα πρέπει να είναι ίσα");
//
//        reservation2.setPeopleAmount(3);
//        assertNotEquals(reservation1, reservation2, "Reservations με διαφορετικό peopleAmount δεν θα πρέπει να είναι ίσες");
//    }

//    @Test
//    public void testEqualsAndHashCodeWithNonNullId() {
//        Table table = new Table(4);
//        Integer peopleAmount = 4;
//        Zone timeZone = Zone.BRUNCH;
//        LocalDateTime reservationTime = LocalDateTime.of(2023, 7, 10, 11, 0);
//        Status currentStatus = Status.CONFIRMED;
//        LocalDate createdAt = LocalDate.now();
//
//        Reservation reservation1 = new Reservation(table, peopleAmount, timeZone, reservationTime, currentStatus);
//        reservation1.setCreatedAt(createdAt);
//        reservation1.setId(1);
//
//        Reservation reservation2 = new Reservation(table, peopleAmount, timeZone, reservationTime, currentStatus);
//        reservation2.setCreatedAt(createdAt);
//        reservation2.setId(1);
//
//        assertEquals(reservation1, reservation2, "Reservations με ίδιο id και τιμές θα πρέπει να είναι ίσες");
//        assertEquals(reservation1.hashCode(), reservation2.hashCode(), "Τα hashCode θα πρέπει να είναι ίσα");
//
//        reservation2.setCurrentStatus(Status.CANCELLED);
//        assertNotEquals(reservation1, reservation2, "Reservations με διαφορετικό currentStatus δεν θα πρέπει να είναι ίσες");
//    }

//    @Test
//    public void testEqualsWithDifferentTypesAndNull() {
//        Table table = new Table(4);
//        Reservation reservation = new Reservation(table, 2, Zone.DINNER, LocalDateTime.now(), Status.PENDING);
//
//        assertNotEquals(null, reservation, "Reservation δεν πρέπει να είναι ίσο με null");
//
//        assertNotEquals("some string", reservation, "Reservation δεν πρέπει να είναι ίσο με αντικείμενο διαφορετικού τύπου");
//
//        assertEquals(reservation, reservation, "Κάθε αντικείμενο πρέπει να είναι ίσο με τον εαυτό του");
//    }
}
