// TODO: Remove this class

package gr.aueb.reserveat.persistence;

import gr.aueb.resreveat.persistence.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


public class JPAUtilTest {



//    @Test
//    public void testGetCurrentEntityManager(){
//        EntityManager em = JPAUtil.getCurrentEntityManager();
//        assertNotNull(em);
//    }



//    @Test
//    void testGetEntityManagerFactory_NotNull() {
//        EntityManagerFactory emf = JPAUtil.getEntityManagerFactory();
//        assertNotNull(emf);
//    }

//    @Test
//    void testGetCurrentEntityManager_NotNull() {
//        EntityManager em1 = JPAUtil.getCurrentEntityManager();
//        EntityManager em2 = JPAUtil.getCurrentEntityManager();
//
//        assertNotNull(em1);
//        assertSame(em1, em2);
//    }

//    @Test
//    void testCreateEntityManager_AlwaysNewInstance() {
//        EntityManager em1 = JPAUtil.createEntityManager();
//        EntityManager em2 = JPAUtil.createEntityManager();
//
//        assertNotNull(em1);
//        assertNotNull(em2);
//        assertNotSame(em1, em2);
//    }

//    @Test
//    void testTransactional_RunsSuccessfully() {
//        JPAUtil.transactional(() -> {
//            EntityManager em = JPAUtil.getCurrentEntityManager();
//            EntityTransaction tx = em.getTransaction();
//            assertTrue(tx.isActive());
//        });
//    }

}
