package gr.aueb.resreveat.representation;

import gr.aueb.resreveat.domain.Owner;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;

import java.util.List;
@Mapper(componentModel = "jakarta", injectionStrategy = InjectionStrategy.CONSTRUCTOR, uses = {})
public abstract class OwnerMapper {

    public abstract OwnerRepresentation toRepresentation(Owner Owner);

  // public abstract List<OwnerRepresentation> toRepresentationList(List<Owner> Owner); Σκεφτομαι πως δεν χρειαζεται σαν list οι OWNERS.


    //Ποια μαγαζια εχει καθε owner. Χρειαζεται να ενωθει με τον restaurant.

}
