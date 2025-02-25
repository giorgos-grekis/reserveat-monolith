//package gr.aueb.reserveat.persistence;
//
//import gr.aueb.resreveat.domain.PeakZone;
//import org.junit.jupiter.api.Test;
//import jakarta.persistence.Query;
//
//
//import java.util.List;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//
//public class PeakZoneJPATest extends JPATest{
//
//    @Test
//    public void listPeakZones(){
//        List<PeakZone> allPeakZones = em.createQuery("select pz from PeakZone pz", PeakZone.class).getResultList();
//
//        assertEquals(2, allPeakZones.size());
//    }
//
//    public void listPeakZonesForRestaurant(){
//        Query query = em.createQuery("select pz from PeakZone pz where pz.restaurant.name =: restaurant", PeakZone.class);
//        query.setParameter("restaurant", "mike-restaurant");
//        List<PeakZone> allPeakZones = query.getResultList();
//
//        assertEquals(2, allPeakZones.size());
//
//    }
//
//}
