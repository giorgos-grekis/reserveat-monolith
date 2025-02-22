package gr.aueb.reserveat.persistence;

import gr.aueb.resreveat.contacts.Address;
import gr.aueb.resreveat.contacts.ZipCode;
import gr.aueb.resreveat.domain.*;
import gr.aueb.resreveat.persistence.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.time.LocalTime;
import java.time.MonthDay;
import java.util.concurrent.ScheduledExecutorService;

public class Initializer {

    private EntityManager em;

    public Initializer() {
        em = JPAUtil.getCurrentEntityManager();
    }

    private void eraseData() {
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        em.createNativeQuery("delete from users").executeUpdate();

        em.createNativeQuery("delete from peak_zones").executeUpdate();
        em.createNativeQuery("delete from schedules").executeUpdate();
        em.createNativeQuery("delete from restaurants").executeUpdate();

        tx.commit();
    }

    public void prepareData() {

        eraseData();

        // ADDRESS
        Address address = new Address("Papagou", "90", "Athens", new ZipCode("15772"), "Greece");

        // RESTAURANT
        Restaurant r1 = new Restaurant("mike-restaurant", "greek-cyprus-cuisine", address, "phone");
        Restaurant r2 = new Restaurant("george-restaurant", "italian-cuisine", address, "anotherPhone");

        // SCHEDULE
        GeneralSchedule s1 = new GeneralSchedule(Day.MONDAY, LocalTime.of(12, 0), LocalTime.of(20, 30));
        GeneralSchedule s2 = new GeneralSchedule(Day.SUNDAY, LocalTime.of(12, 0), LocalTime.of(22, 30));
        SpecialSchedule s3 = new SpecialSchedule(MonthDay.of(12, 25), LocalTime.of(9, 0), LocalTime.of(16, 0));
        r2.addSchedule(s2);
        r1.addSchedule(s3);

        // PEAK ZONE
        PeakZone pz1 = new PeakZone(Season.SUMMER, null, null, null);
        PeakZone pz2 = new PeakZone(null, Day.MONDAY, LocalTime.of(12, 0), LocalTime.of(16, 0));
        r1.addPeakZone(pz1);
        r1.addPeakZone(pz2);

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
        em.persist(r1);

        em.persist(r2);
        em.persist(s1);
        em.persist(s2);
        em.persist(s3);

        tx.commit();
        em.close();

    }

}

