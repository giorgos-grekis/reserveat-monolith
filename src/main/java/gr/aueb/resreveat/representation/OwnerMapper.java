package gr.aueb.resreveat.representation;

import gr.aueb.resreveat.contacts.EmailAddress;
import gr.aueb.resreveat.domain.Owner;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;
@Mapper(componentModel = "jakarta", injectionStrategy = InjectionStrategy.CONSTRUCTOR, uses = {})
public abstract class OwnerMapper {

    public static final OwnerMapper INSTANCE = Mappers.getMapper(OwnerMapper.class);;

    public abstract OwnerRepresentation toRepresentation(Owner Owner);

    public String mapEmail(EmailAddress email) {
        return email.toString();
    }

}
