package gr.aueb.resreveat.representation;

import gr.aueb.resreveat.domain.GeneralSchedule;
import gr.aueb.resreveat.domain.Schedule;
import gr.aueb.resreveat.domain.SpecialSchedule;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.SubclassMapping;
import org.mapstruct.factory.Mappers;

import java.time.MonthDay;
import java.util.List;

@Mapper(componentModel = "jakarta", injectionStrategy = InjectionStrategy.CONSTRUCTOR)
public abstract class ScheduleMapper {

    public static final ScheduleMapper INSTANCE = Mappers.getMapper(ScheduleMapper.class);

    @SubclassMapping(source = GeneralSchedule.class, target = GeneralScheduleRepresentation.class)
    @SubclassMapping(source = SpecialSchedule.class, target = SpecialScheduleRepresentation.class)
    public abstract ScheduleRepresentation toRepresentation(Schedule schedule);

    public abstract GeneralScheduleRepresentation toRepresentation(GeneralSchedule generalSchedule);

    public abstract SpecialScheduleRepresentation toRepresentation(SpecialSchedule specialSchedule);

    public abstract List<ScheduleRepresentation> toRepresentationList(List<? extends Schedule> schedules);

    public String dateMapper(MonthDay date){
        return String.format("%02d/%02d", date.getDayOfMonth(), date.getMonthValue());
    }
}
