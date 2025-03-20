package gr.aueb.resreveat.representation;

import io.quarkus.runtime.annotations.RegisterForReflection;

import java.util.List;

@RegisterForReflection
public class RestaurantRepresentation {
    public Integer id;
    public String name;
    public String address;
    public String phone;
    public String email;
    public String cuisine;
    public List<GeneralScheduleRepresentation> generalSchedules;
    public List<SpecialScheduleRepresentation> specialSchedules;
}
