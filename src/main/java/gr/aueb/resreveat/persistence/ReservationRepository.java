package gr.aueb.resreveat.persistence;

import gr.aueb.resreveat.domain.Reservation;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.RequestScoped;

import java.util.List;

@RequestScoped
public class ReservationRepository implements PanacheRepositoryBase<Reservation, String> {

    public List<Reservation> findAllReservations() {
        return listAll();
    }
}
