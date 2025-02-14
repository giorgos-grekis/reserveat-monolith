package gr.aueb.reserveat.persistence;

import gr.aueb.resreveat.domain.GeneralSchedule;
import gr.aueb.resreveat.domain.Schedule;
import gr.aueb.resreveat.domain.SpecialSchedule;
import jakarta.persistence.Query;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ScheduleJPATest extends JPATest {

    @Test
    public void listAllSchedules() {
        List<Schedule> schedules = em.createQuery("select s from Schedule s", Schedule.class).getResultList();
        System.out.println(schedules);
        assertEquals(3, schedules.size());
    }

    @Test
    public void listGeneralSchedules() {
        List<GeneralSchedule> schedules = em.createQuery("select gs from GeneralSchedule gs", GeneralSchedule.class).getResultList();
        System.out.println(schedules);
        assertEquals(2, schedules.size());
    }

    @Test
    public void listSpecificSchedules() {
        List<SpecialSchedule> schedules = em.createQuery("select s from SpecialSchedule s", SpecialSchedule.class).getResultList();
        assertEquals(1, schedules.size());
    }

    @Test
    public void getScheduleForRestaurant() {
        Query query = em.createQuery("select s from Schedule s where s.restaurant.name=:restaurant");
        query.setParameter("restaurant", "mike-restaurant");
        List<Schedule> schedules = query.getResultList();
        System.out.println(schedules);
        assertEquals(1, schedules.size());
    }
}
