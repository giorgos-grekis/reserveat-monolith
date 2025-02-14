package gr.aueb.reserveat.persistence;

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

        em.createNativeQuery("delete from schedules").executeUpdate();
        em.createNativeQuery("delete from restaurants").executeUpdate();

        tx.commit();
    }

    public void prepareData() {

        eraseData();

        //RESTAURANT
        Restaurant r1 = new Restaurant("mike-restaurant", "greek-cyprus-cuisine");
        Restaurant r2 = new Restaurant("george-restaurant", "italian-cuisine");

        //SCHEDULE
        GeneralSchedule s1 = new GeneralSchedule(Day.WEEKDAYS, LocalTime.of(12, 0), LocalTime.of(20, 30));
        GeneralSchedule s2 = new GeneralSchedule(Day.WEEKEND, LocalTime.of(12, 0), LocalTime.of(22, 30), r2);
        Schedule s3 = new SpecialSchedule(MonthDay.of(12, 25), LocalTime.of(9, 0), LocalTime.of(16, 0), r1);


        EntityTransaction tx = em.getTransaction();
        tx.begin();

        em.persist(r1);
        em.persist(r2);

        em.persist(s1);
        em.persist(s2);
        em.persist(s3);

        tx.commit();
        em.close();

    }

}

