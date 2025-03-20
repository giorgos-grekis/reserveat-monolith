package gr.aueb.resreveat.representation;

import gr.aueb.resreveat.domain.Table;
import org.mapstruct.*;
import java.util.List;



@Mapper(componentModel = "jakarta", injectionStrategy = InjectionStrategy.CONSTRUCTOR)
public abstract class TableMapper {


    @Mapping(target = "restaurant", ignore = true) // Το Restaurant θα ρυθμιστεί μετά το mapping
    public abstract Table toModel(TableRepresentation representation);

    public abstract List<TableRepresentation> toRepresentationList(List<Table> tables);

}
