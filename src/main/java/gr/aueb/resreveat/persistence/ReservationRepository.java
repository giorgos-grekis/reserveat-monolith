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


    public Reservation findById(Integer id) {
        return find("id", id).firstResult();
    }

    public void save(Reservation reservation) {
        persist(reservation);
    }

    public void deleteById(Integer id) {
        delete("id", id);
    }
}
