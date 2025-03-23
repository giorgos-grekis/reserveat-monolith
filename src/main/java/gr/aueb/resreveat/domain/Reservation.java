// TODO: add status to Reservation

package gr.aueb.resreveat.domain;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import gr.aueb.resreveat.util.SystemDate;
import jakarta.json.bind.annotation.JsonbTransient;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;

@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")
@Entity
@jakarta.persistence.Table(name="reservations")
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column
    private Integer id;

    @Column(name = "people_amount", nullable = false)
    private Integer peopleAmount;

    @Enumerated(EnumType.STRING)
    @Column(name = "time_zone", nullable = false)
    private Zone timeZone;

    //  LocalDateTime or LocalDate
    @Column(name = "reservation_time", nullable = false)
    private LocalDateTime reservationTime;

    @Enumerated(EnumType.STRING)
    @Column(name = "current_status", nullable = false)
    private Status currentStatus;

    // To LocalDateTime mou dinei kai to time, mporei na uparxei theme me to LocalDate
    @Column(name = "created_at", nullable = false)
    private LocalDate createdAt = SystemDate.now();

    @JsonbTransient
    @ManyToOne
    @JoinColumn(name = "table_id", nullable = false)
    private gr.aueb.resreveat.domain.Table table;

    @JsonbTransient
    @ManyToOne
    @JoinColumn(name = "restaurant_id", nullable = false)
    private gr.aueb.resreveat.domain.Restaurant restaurant;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer" , nullable = false)
    private Customer customer;

//    public Reservation() {
//    }

    public Reservation() {
        this.currentStatus = Status.PENDING;
    }

    public Reservation(Table table, Integer peopleAmount, Zone timeZone, LocalDateTime reservationTime, Status currentStatus, Restaurant restaurant) {
        this.table = table;
        this.peopleAmount = peopleAmount;
        this.timeZone = timeZone;
        this.reservationTime = reservationTime;
        this.currentStatus = currentStatus;
        this.restaurant = restaurant;
    }

    public Restaurant getRestaurant() {return restaurant;}

    public void setRestaurant(Restaurant restaurant) {this.restaurant = restaurant;}

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getPeopleAmount() {
        return peopleAmount;
    }

    public void setPeopleAmount(Integer peopleAmount) {
        this.peopleAmount = peopleAmount;
    }

    public Zone getTimeZone() {
        return timeZone;
    }

    public void setTimeZone(Zone timeZone) {
        this.timeZone = timeZone;
    }

    public LocalDateTime getReservationTime() {
        return reservationTime;
    }

    public void setReservationTime(LocalDateTime reservationTime) {
        this.reservationTime = reservationTime;
    }

    public Status getCurrentStatus() {
        return currentStatus;
    }

    public void setCurrentStatus(Status currentStatus) {
        this.currentStatus = currentStatus;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }

    public Table getTable() {
        return table;
    }

    public void setTable(Table table) {
        this.table = table;
    }

    public Customer getCustomer() {return customer;}

    public void setCustomer(Customer customer) {this.customer = customer;}



    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Reservation reservation = (Reservation) o;

        if (id != null) return id.equals(reservation.id) && Objects.equals(reservationTime, reservation.reservationTime) &&
                Objects.equals(table, reservation.table) &&
                Objects.equals(peopleAmount, reservation.peopleAmount) &&
                currentStatus == reservation.currentStatus;

        return Objects.equals(reservationTime, reservation.reservationTime) &&
                Objects.equals(table, reservation.table) &&
                Objects.equals(peopleAmount, reservation.peopleAmount) &&
                currentStatus == reservation.currentStatus;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, peopleAmount, timeZone, reservationTime, currentStatus, createdAt, table);
    }
}
