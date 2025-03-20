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

    public abstract GeneralScheduleRepresentation toRepresentation(GeneralSchedule generalSchedule);

    public abstract SpecialScheduleRepresentation toRepresentation(SpecialSchedule specialSchedule);

    public abstract List<GeneralScheduleRepresentation> toRepresentationListGeneral(List<GeneralSchedule> generalSchedules);

    public abstract List<SpecialScheduleRepresentation> toRepresentationListSpecial(List<SpecialSchedule> specialSchedules);

    protected String mapDate(MonthDay date){
        return String.format("%02d/%02d", date.getDayOfMonth(), date.getMonthValue());
    }
}
