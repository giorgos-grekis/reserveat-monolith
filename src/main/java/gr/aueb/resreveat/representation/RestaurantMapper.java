package gr.aueb.resreveat.representation;

import gr.aueb.resreveat.contacts.Address;
import gr.aueb.resreveat.contacts.EmailAddress;
import gr.aueb.resreveat.contacts.TelephoneNumber;
import gr.aueb.resreveat.domain.*;
import jakarta.inject.Inject;
import org.mapstruct.*;
import org.mapstruct.factory.Mappers;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "jakarta", injectionStrategy = InjectionStrategy.CONSTRUCTOR)
public abstract class RestaurantMapper {
    @Inject
    ScheduleMapper scheduleMapper;

    @Inject
    PeakZoneMapper peakZoneMapper;

    @Mapping(target = "phoneNumber", source = "telephoneNumber", qualifiedByName = "mapPhone")
    @Mapping(target = "generalSchedules", source = "generalSchedules", qualifiedByName = "mapGeneralSchedules")
    @Mapping(target = "specialSchedules", source = "specialSchedules", qualifiedByName = "mapSpecialSchedules")
    public abstract RestaurantRepresentation toRepresentation(Restaurant restaurant);

    @Mapping(target="telephoneNumber", source="phoneNumber")
    public abstract Restaurant toModel(RestaurantRepresentation representation);

    public abstract List<RestaurantRepresentation> toRepresentationList(List<Restaurant> restaurants);


    protected String mapAddress(Address address) {
        if (address == null) {
            return null;
        }
        return address.toString();
    }

    protected Address mapAddress(String address) {
        if (address == null) {
            return null;
        }

        List<String> addressFields = Arrays.stream(address.split(","))
                .map(String::trim)
                .toList();

        return new Address(addressFields.get(0),
                            addressFields.get(1),
                            addressFields.get(2),
                            addressFields.get(3),
                            addressFields.get(4)
        );
    }

    protected List<Schedule> mapSchedule(String schedule) {
        return new ArrayList<Schedule>();
    }

    @Named("mapPhone")
    protected String mapPhone(TelephoneNumber phone){
        return phone.getTelephoneNumber();
    }

    protected TelephoneNumber mapPhone(String phone){
        return new TelephoneNumber(phone);
    }

    protected List<GeneralSchedule> toModelListGeneral(List<GeneralScheduleRepresentation> generalSchedules) {
        return scheduleMapper.toModelListGeneral(generalSchedules);
    }

    protected List<SpecialSchedule> toModelListSpecial(List<SpecialScheduleRepresentation> specialSchedules) {
        return scheduleMapper.toModelListSpecial(specialSchedules);
    }

    @Named("mapGeneralSchedules")
    protected List<GeneralScheduleRepresentation> mapGeneralSchedules(List<GeneralSchedule> generalSchedules) {
        return scheduleMapper.toRepresentationListGeneral(generalSchedules);
    }

    @Named("mapSpecialSchedules")
    protected List<SpecialScheduleRepresentation> mapSpecialSchedules(List<SpecialSchedule> specialSchedules) {
        return scheduleMapper.toRepresentationListSpecial(specialSchedules);
    }

    protected List<PeakZoneRepresentation> mapPeakZones(List<PeakZone> peakZones) {
        return peakZoneMapper.toRepresentationList(peakZones);
    }

    protected List<PeakZone> mapPeakZonesToModel(List<PeakZoneRepresentation> peakZones) {
        return peakZoneMapper.toModelList(peakZones);
    }

}
