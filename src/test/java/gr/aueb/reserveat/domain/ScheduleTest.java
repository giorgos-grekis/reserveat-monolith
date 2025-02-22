package gr.aueb.reserveat.domain;

import gr.aueb.resreveat.domain.Day;
import gr.aueb.resreveat.domain.GeneralSchedule;
import gr.aueb.resreveat.domain.SpecialSchedule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalTime;
import java.time.MonthDay;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ScheduleTest {
    GeneralSchedule gs;
    SpecialSchedule ss;

    @BeforeEach
    public void setUp() {
        LocalTime open = LocalTime.of(12, 0);
        LocalTime close = LocalTime.of(21, 0);
        Day day = Day.MONDAY;
        MonthDay date = MonthDay.of(1, 1);

        gs = new GeneralSchedule(day, open, close);
        ss = new SpecialSchedule(date, open, close);
    }

    @Test
    public void changeOpenCloseTime(){
        LocalTime open = LocalTime.of(12, 0);
        LocalTime close = LocalTime.of(20, 0);

        gs.setOpeningTime(open);
        gs.setClosingTime(close);

        assertEquals(open, gs.getOpeningTime());
        assertEquals(close, gs.getClosingTime());
    }

    @Test
    public void changeScheduleDate(){
        MonthDay date = MonthDay.of(12, 25);
        ss.setDate(date);

        assertEquals(date, ss.getDate());
    }

    @Test
    public void changeScheduleDay(){
        Day day = Day.SUNDAY;
        gs.setDay(day);

        assertEquals(day, gs.getDay());
    }
}
