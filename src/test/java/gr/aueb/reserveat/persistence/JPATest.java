// TODO: Remove this class
package gr.aueb.reserveat.persistence;

import gr.aueb.resreveat.persistence.JPAUtil;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

public class JPATest {
    EntityManager em;

    @BeforeEach
    public void setup() {

        Initializer initializer = new Initializer();
        initializer.prepareData();

        em = JPAUtil.getCurrentEntityManager();

    }

    @AfterEach
    public void tearDown() {
        em.close();
    }
}
