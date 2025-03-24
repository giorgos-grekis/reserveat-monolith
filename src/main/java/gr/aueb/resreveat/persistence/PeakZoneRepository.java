package gr.aueb.resreveat.persistence;

import gr.aueb.resreveat.domain.PeakZone;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import io.quarkus.panache.common.Parameters;
import jakarta.enterprise.context.RequestScoped;
import jakarta.transaction.Transactional;

import java.util.List;

@RequestScoped
public class PeakZoneRepository implements PanacheRepositoryBase<PeakZone, Integer> {

    @Transactional
    public List<PeakZone> getPeakZoneForRestaurant(Integer restaurantId) {
        return find("select pz from PeakZone pz where pz.restaurant.id = :restaurantId",
                Parameters.with("restaurantId", restaurantId))
                .list();
    }

//    @Transactional
//    public List<PeakZone> getAllPeakZones() {
//        return find("select z from PeakZone z").list();
//    }

    @Transactional
    public void insertPeakZone(PeakZone peakZone) {
        persist(peakZone);
    }
}
