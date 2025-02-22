package gr.aueb.resreveat.domain;

import jakarta.persistence.*;

import java.sql.Time;
import java.time.LocalTime;

@Entity
@DiscriminatorValue("GENERAL")
public class GeneralSchedule extends Schedule {

    @Enumerated(EnumType.STRING)
    @Column(name = "schedule_day")
    private Day day;

    public GeneralSchedule() {}

    public GeneralSchedule(Day day, LocalTime openTime, LocalTime closeTime) {
        super(openTime, closeTime);
        this.day = day;
    }

    public GeneralSchedule(Day day, LocalTime openTime, LocalTime closeTime, Restaurant restaurant) {
        super(openTime, closeTime, restaurant);
        this.day = day;
    }

    public Day getDay() {
        return day;
    }

    public void setDay(Day day) {
        this.day = day;
    }

    @Override
    public String toString() {
        return String.format("GeneralSchedule: Day: %s, %s", day, super.toString());
    }

}
