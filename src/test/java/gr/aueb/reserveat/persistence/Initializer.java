package gr.aueb.reserveat.persistence;

import gr.aueb.resreveat.contacts.Address;
import gr.aueb.resreveat.contacts.TelephoneNumber;
import gr.aueb.resreveat.contacts.ZipCode;
import gr.aueb.resreveat.domain.*;
import gr.aueb.resreveat.persistence.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.time.LocalTime;
import java.time.MonthDay;

public class Initializer {

    private EntityManager em;

    public Initializer() {
        em = JPAUtil.getCurrentEntityManager();
    }

    private void eraseData() {
        EntityTransaction tx = em.getTransaction();
        tx.begin();


        em.createNativeQuery("DELETE FROM reservations").executeUpdate();
        em.createNativeQuery("DELETE FROM reviews").executeUpdate();
        em.createNativeQuery("DELETE FROM peak_zones").executeUpdate();
        em.createNativeQuery("DELETE FROM schedules").executeUpdate();
        em.createNativeQuery("DELETE FROM tables").executeUpdate();
        em.createNativeQuery("DELETE FROM restaurants").executeUpdate();
        em.createNativeQuery("DELETE FROM users").executeUpdate();


        tx.commit();
    }

    public void prepareData() {

        eraseData();

        // ADDRESS
        Address address = new Address("Papagou", "90", "Athens", "15772", "Greece");

        // RESTAURANT
        Restaurant r1 = new Restaurant("mike-restaurant", "greek-cyprus-cuisine", address, "2102384661");
        Restaurant r2 = new Restaurant("george-restaurant", "italian-cuisine", address, "2102384662");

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

        // USERS
        Owner user = new Owner("thanos23" , "123456789", "thanos" , "thanos" , "thanos32@gmail.com");
        Owner user1 = new Owner("thanos24" , "232323239" ,"thanos" , "thanos", "george1@gmail.com");
        Owner user2 = new Owner("thano12","34895266988","Thanos","georgakopoulos","thanos2312@gmail.com");
        Owner owner1 = new Owner ("ioanna","alex4335","Ioanna", "Alexopoulou", "ioanna@gmail.com");
        FloorManager manager1 = new FloorManager("admin" , "admin4556" , "admin" , "admin","admin14@gmail.com");
        Customer costumer1  = new Customer("George12","george231299","Thanos","Korinos","ggeorgakopoulos.56@gmail.com","2102384661");
        Customer customer8 = new Customer("Kostas1", "1tugiktorpe","Kostas", "Papadopoulos","kostaspap1@gmail.com");

        r1.setOwner(user);
        r2.setOwner(user);
        r1.setManager(manager1);

        // TELEPHONE NUMBER
        TelephoneNumber number1 = new TelephoneNumber("99112233", "cy");
        costumer1.setPhoneNumber(number1);

        // REVIEWS
        Review rw1 = new Review("The food was good",Rating.VERY_GOOD);
        rw1.setCustomer(customer8);

        // Table
        Table tableWithCapacityFourR1 = new Table(1,4, r1);
        r1.addTable(tableWithCapacityFourR1);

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
        em.persist(pz1);
        em.persist(pz2);
        em.persist(customer8);
        em.persist(tableWithCapacityFourR1);

        tx.commit();
        em.close();

    }

}

