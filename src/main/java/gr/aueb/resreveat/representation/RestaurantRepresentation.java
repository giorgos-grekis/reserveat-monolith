package gr.aueb.resreveat.representation;

import io.quarkus.runtime.annotations.RegisterForReflection;

import java.util.List;

@RegisterForReflection
public class RestaurantRepresentation {
    public String name;
    public String address;
    public String phoneNumber;
    public String cuisineType;
    public List<GeneralScheduleRepresentation> generalSchedules;
    public List<SpecialScheduleRepresentation> specialSchedules;
    public List<PeakZoneRepresentation> peakZones;
}