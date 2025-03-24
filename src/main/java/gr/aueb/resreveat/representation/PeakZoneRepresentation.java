package gr.aueb.resreveat.representation;

import io.quarkus.runtime.annotations.RegisterForReflection;

@RegisterForReflection
public class PeakZoneRepresentation {
    public String season;
    public String day;
    public String timeFrom;
    public String timeTo;
}
