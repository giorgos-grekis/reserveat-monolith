package gr.aueb.resreveat.persistence;

import gr.aueb.resreveat.domain.GeneralSchedule;
import gr.aueb.resreveat.domain.Schedule;
import gr.aueb.resreveat.domain.SpecialSchedule;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import io.quarkus.panache.common.Parameters;
import jakarta.enterprise.context.RequestScoped;
import jakarta.transaction.Transactional;

import java.util.List;

@RequestScoped
public class ScheduleRepository implements PanacheRepositoryBase<Schedule, Integer> {


    @Transactional
    public List<Schedule> findAllSchedules() {
        return find("select s from Schedule s").list();
    }

    @Transactional
    public List<Schedule> findScheduleForRestaurant(int id) {
        return find("select s from Schedule s where s.restaurant.id = :id",
                Parameters.with("id", id))
                .list();
    }

    @Transactional
    public void insertGeneralSchedule(GeneralSchedule schedule) {
        persist(schedule);
    }

    @Transactional
    public void insertSpecificSchedule(SpecialSchedule schedule) {
        persist(schedule);
    }

    @Transactional
    public void insertSchedule(Schedule schedule) {
        persist(schedule);
    }
}
