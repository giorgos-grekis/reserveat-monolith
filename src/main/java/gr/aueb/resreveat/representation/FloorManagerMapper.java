package gr.aueb.resreveat.representation;

import gr.aueb.resreveat.contacts.EmailAddress;
import gr.aueb.resreveat.domain.FloorManager;
import gr.aueb.resreveat.domain.Owner;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "jakarta", injectionStrategy = InjectionStrategy.CONSTRUCTOR, uses = {})
public abstract class FloorManagerMapper {

    public static final FloorManagerMapper INSTANCE = Mappers.getMapper(FloorManagerMapper.class);

    public abstract FloorManagerRepresentation toRepresentation(FloorManager floorManager);

    public String mapEmail(EmailAddress email) {
        return email.toString();
    }

    }
