package gr.aueb.resreveat.representation;


import gr.aueb.resreveat.domain.Day;
import io.quarkus.runtime.annotations.RegisterForReflection;

import java.time.LocalTime;

@RegisterForReflection
public class GeneralScheduleRepresentation extends ScheduleRepresentation {
    public Day day;
}
