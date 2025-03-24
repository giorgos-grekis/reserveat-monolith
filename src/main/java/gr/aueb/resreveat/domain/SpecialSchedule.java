package gr.aueb.resreveat.domain;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

import java.io.Serializable;
import java.time.LocalTime;
import java.time.MonthDay;

@Entity
@DiscriminatorValue("SPECIAL")
public class SpecialSchedule extends Schedule{

    @Column(name = "date")
    private String date;


    public SpecialSchedule() {}

    public SpecialSchedule(MonthDay date, LocalTime openTime, LocalTime closeTime) {
        super(openTime, closeTime);
        setDate(date);
    }

    public SpecialSchedule(String date, LocalTime openTime, LocalTime closeTime) {
        super(openTime, closeTime);
        this.date = date;
    }
    public MonthDay getDate() {
        return MonthDay.parse(date);
    }

    public void setDate(MonthDay date) {
        this.date = date.toString();
    }

    @Override
    public String toString() {
        return String.format("Special Schedule: Date: %s/%s, %s", getDate().getDayOfMonth(), getDate().getMonthValue(), super.toString());
    }
}
