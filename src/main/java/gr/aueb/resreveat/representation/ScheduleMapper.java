package gr.aueb.resreveat.representation;

import gr.aueb.resreveat.domain.GeneralSchedule;
import gr.aueb.resreveat.domain.Schedule;
import gr.aueb.resreveat.domain.SpecialSchedule;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.SubclassMapping;
import org.mapstruct.factory.Mappers;

import java.time.LocalTime;
import java.time.MonthDay;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Mapper(componentModel = "jakarta", injectionStrategy = InjectionStrategy.CONSTRUCTOR)
public abstract class ScheduleMapper {

    DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");
    DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM");

    public static final ScheduleMapper INSTANCE = Mappers.getMapper(ScheduleMapper.class);

    public GeneralScheduleRepresentation toRepresentation(GeneralSchedule generalSchedule){
        GeneralScheduleRepresentation representation = new GeneralScheduleRepresentation();
        representation.day = generalSchedule.getDay();
        representation.openingTime = generalSchedule.getOpeningTime().format(timeFormatter);
        representation.closingTime = generalSchedule.getClosingTime().format(timeFormatter);
        return representation;
    }

    public SpecialScheduleRepresentation toRepresentation(SpecialSchedule specialSchedule){
        SpecialScheduleRepresentation representation = new SpecialScheduleRepresentation();
        representation.date = specialSchedule.getDate().format(dateFormatter);
        representation.openingTime = specialSchedule.getOpeningTime().format(timeFormatter);
        representation.closingTime = specialSchedule.getClosingTime().format(timeFormatter);
        return representation;
    }

//    public abstract GeneralScheduleRepresentation toRepresentation(GeneralSchedule generalSchedule);
//
//    public abstract SpecialScheduleRepresentation toRepresentation(SpecialSchedule specialSchedule);

    public abstract List<GeneralScheduleRepresentation> toRepresentationListGeneral(List<GeneralSchedule> generalSchedules);

    public abstract List<SpecialScheduleRepresentation> toRepresentationListSpecial(List<SpecialSchedule> specialSchedules);

    protected String mapDate(MonthDay date){
        return String.format("%02d/%02d", date.getDayOfMonth(), date.getMonthValue());
    }

    protected MonthDay mapDate(String date){
        return MonthDay.parse(date);
    }
    public GeneralSchedule toModel(GeneralScheduleRepresentation representation) {
        if (representation == null) {
            return null;
        }

        String[] timeParts = representation.openingTime.split(":");
        LocalTime open_time = LocalTime.of(Integer.parseInt(timeParts[0]),
                Integer.parseInt(timeParts[1]));

        timeParts = representation.closingTime.split(":");
        LocalTime close_time = LocalTime.of(Integer.parseInt(timeParts[0]),
                Integer.parseInt(timeParts[1]));

        return new GeneralSchedule(representation.day, open_time, close_time);
    }

    public SpecialSchedule toModel(SpecialScheduleRepresentation representation) {
        if (representation == null) {
            return null;
        }

        String[] timeParts = representation.openingTime.split(":");
        LocalTime open_time = LocalTime.of(Integer.parseInt(timeParts[0]),
                Integer.parseInt(timeParts[1]));

        timeParts = representation.closingTime.split(":");
        LocalTime close_time = LocalTime.of(Integer.parseInt(timeParts[0]),
                Integer.parseInt(timeParts[1]));

        return new SpecialSchedule(representation.date, open_time, close_time);
    }

    protected List<GeneralSchedule> toModelListGeneral(List<GeneralScheduleRepresentation> generalScheduleRepresentations){
        if (generalScheduleRepresentations == null) {
            return null;
        }

        List<GeneralSchedule> generalSchedules = new ArrayList<>();
        for(GeneralScheduleRepresentation representation : generalScheduleRepresentations){
            generalSchedules.add(toModel(representation));
        }
        return generalSchedules;
    }

    protected List<SpecialSchedule> toModelListSpecial(List<SpecialScheduleRepresentation> specialScheduleRepresentations){
        if (specialScheduleRepresentations == null) {
            return null;
        }

        List<SpecialSchedule> specialSchedules = new ArrayList<>();
        for(SpecialScheduleRepresentation representation : specialScheduleRepresentations){
            specialSchedules.add(toModel(representation));
        }
        return specialSchedules;
    }



}
