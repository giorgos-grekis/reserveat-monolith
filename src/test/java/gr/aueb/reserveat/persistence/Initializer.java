package gr.aueb.reserveat.persistence;

import gr.aueb.resreveat.persistence.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class Initializer {

    private EntityManager em;

    public Initializer() {
        em = JPAUtil.getCurrentEntityManager();
    }

    private void eraseData() {
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        tx.commit();
    }

    public void prepareData() {

        eraseData();
    }

}

