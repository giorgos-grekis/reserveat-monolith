package gr.aueb.resreveat.persistence;

import gr.aueb.resreveat.domain.Restaurant;
import gr.aueb.resreveat.domain.Table;
import gr.aueb.resreveat.domain.Zone;
import io.quarkus.hibernate.orm.panache.PanacheQuery;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.RequestScoped;
import jakarta.persistence.NoResultException;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@RequestScoped
public class TableRepository implements PanacheRepositoryBase<Table, Integer> {
    public Table findById(Integer id) {
        PanacheQuery<Table> query = find("id", id);

        try {
            return query.singleResult();
        } catch(NoResultException ex) {
            return null;
        }
    }


//    public Table findAvailableTable(Restaurant restaurant, Zone timeZone) {
//        PanacheQuery<Table>  query = find("restaurant = ?1 and id not in (select r.table.id from Reservation r where r.timeZone = ?2)", restaurant, timeZone);
//
//        try {
//            return query.firstResult();
//        } catch(NoResultException ex) {
//            return null;
//        }
//    }

    public Table findAvailableTable(Restaurant restaurant, Zone timeZone, LocalDate reservationDate) {
        LocalDateTime startOfDay = reservationDate.atStartOfDay();
        LocalDateTime endOfDay = reservationDate.atTime(LocalTime.MAX);

        PanacheQuery<Table> query = find("restaurant = ?1 and id not in (select r.table.id from Reservation r where r.timeZone = ?2 and r.reservationTime between ?3 and ?4)",
                restaurant, timeZone, startOfDay, endOfDay);

        try {
            return query.firstResult();
        } catch(NoResultException ex) {
            return null;
        }
    }
}
