package gr.aueb.reserveat.persistence;

import gr.aueb.resreveat.domain.*;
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
        em.createNativeQuery("delete from users").executeUpdate();
        tx.commit();
    }

    public void prepareData() {

        eraseData();

        Owner user = new Owner("thanos23" , "123456789", "thanos" , "thanos" , "thanosthanos@gmail.com");
        Owner user1 = new Owner("thanos24" , "232323239" ,"thanos" , "thanos" , "thanosthanos@gmail.com");
        Owner user2 = new Owner("thano12","34895266988","Thanos","georgakopoulos","thanos32@gmail.com");

        Owner owner1 = new Owner ("ioanna","alex4335","Ioanna", "Alexopoulou","ioannaalexopoulou@gmail.com");

        FloorManager manager1 = new FloorManager("admin" , "admindjdof" , "admin" , "admin" , "admin");

        Customer costumer1  = new Customer("George12","george231299","Thanos","Georgakopoulos","ggeorgakopoulos@gmail.com","210238466","papaflesa 2");

        EntityTransaction tx = em.getTransaction();
        tx.begin();
        em.persist(user);
        em.persist(user1);
        em.persist(user2);
        em.persist(manager1);
        em.persist(owner1);
        em.persist(costumer1);
        tx.commit();
        em.close();


    }
}

