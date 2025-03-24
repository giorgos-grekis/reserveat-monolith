package gr.aueb.resreveat.representation;

import gr.aueb.resreveat.domain.Table;
import org.mapstruct.*;
import java.util.List;



@Mapper(componentModel = "jakarta", injectionStrategy = InjectionStrategy.CONSTRUCTOR)
public abstract class TableMapper {


    @Mapping(target = "restaurant", ignore = true)
    @Mapping(target = "tableNumber", source = "tableNumber")
    @Mapping(target = "capacity", source = "capacity")
//    @Mapping(target = "id", source = "id")
    public abstract Table toModel(TableRepresentation representation);

    public abstract List<TableRepresentation> toRepresentationList(List<Table> tables);

}
