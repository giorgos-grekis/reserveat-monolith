package gr.aueb.resreveat.representation;

import io.quarkus.runtime.annotations.RegisterForReflection;

import java.time.LocalTime;

@RegisterForReflection
public class ScheduleRepresentation {
    public String openingTime;
    public String closingTime;
}
