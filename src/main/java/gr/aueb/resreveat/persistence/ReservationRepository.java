package gr.aueb.resreveat.persistence;

import gr.aueb.resreveat.domain.Reservation;
import gr.aueb.resreveat.domain.Table;
import gr.aueb.resreveat.domain.Zone;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.RequestScoped;

import java.util.List;

@RequestScoped
public class ReservationRepository implements PanacheRepositoryBase<Reservation, String> {

    // Ελέγχουμε αν υπάρχει κράτηση για το ίδιο τραπέζι και την ίδια χρονική ζώνη (timeZone)
//    public boolean existsByTableAndTimeZone(Table table, Zone timeZone) {
//        Long count = find("table = ?1 and timeZone = ?2", table, timeZone).count();
//        return count > 0;
//    }
    public List<Reservation> findAllReservations() {
        return listAll();
    }

    public Reservation findById(Integer id) {
        return find("id", id).firstResult();
    }

    public void save(Reservation reservation) {
        persist(reservation);
    }

//    public void deleteById(Integer id) {
//        delete("id", id);
//    }
}
