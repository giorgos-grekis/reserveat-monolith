//package gr.aueb.reserveat.persistence;
//
//import gr.aueb.resreveat.domain.Admin;
//import gr.aueb.resreveat.domain.Owner;
//import org.junit.jupiter.api.Test;
//
//import java.util.List;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//
//public class OwnerJPATest extends JPATest {
//
//    @Test
//    public void ownerJPATest() {
//        List<Owner> ownerresult =em.createQuery("select o from Owner o", Owner.class).getResultList();
//        assertEquals(4, ownerresult.size());
//    }
//}
