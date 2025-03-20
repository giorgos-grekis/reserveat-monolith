package gr.aueb.resreveat.representation;

import io.quarkus.runtime.annotations.RegisterForReflection;


@RegisterForReflection
public class SpecialScheduleRepresentation extends ScheduleRepresentation {
    public String date;
}
