package gr.aueb.resreveat.domain;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

import java.time.LocalTime;
import java.time.MonthDay;

@Entity
@DiscriminatorValue("SPECIAL")
public class SpecialSchedule extends Schedule {

    @Column(name = "date")
    private MonthDay date;


    public SpecialSchedule() {}

    public SpecialSchedule(MonthDay date, LocalTime openTime, LocalTime closeTime) {
        super(openTime, closeTime);
        this.date = date;
    }

    public SpecialSchedule(MonthDay date, LocalTime openTime, LocalTime closeTime, Restaurant restaurant) {
        super(openTime, closeTime, restaurant);
        this.date = date;
    }

    public MonthDay getDate() {
        return date;
    }

    public void setDate(MonthDay date) {
        this.date = date;
    }

    @Override
    public String toString() {
        return String.format("Special Schedule: Date: %s/%s, %s", date.getDayOfMonth(), date.getMonthValue(), super.toString());
    }
}
