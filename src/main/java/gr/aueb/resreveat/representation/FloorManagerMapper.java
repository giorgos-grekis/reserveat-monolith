package gr.aueb.resreveat.representation;

import gr.aueb.resreveat.domain.FloorManager;
import gr.aueb.resreveat.domain.Owner;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;

@Mapper(componentModel = "jakarta", injectionStrategy = InjectionStrategy.CONSTRUCTOR, uses = {})
public abstract class FloorManagerMapper {

    public abstract FloorManagerRepresentation toRepresentation(FloorManager floorManager);

    }
