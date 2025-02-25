//package gr.aueb.reserveat.persistence;
//
//import gr.aueb.resreveat.domain.User;
//import org.junit.jupiter.api.Test;
//
//import java.util.List;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.junit.jupiter.api.Assertions.assertThrows;
//
//public class UserJPATest extends JPATest {
//
//    @Test
//    public void checkUser() {
//
//        List<User> userResult = em.createQuery("select u from User u", User.class).getResultList();
//        assertEquals( 6 , userResult.size());
//
//    }
//}
