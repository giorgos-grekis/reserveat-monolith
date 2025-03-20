package gr.aueb.resreveat.representation;

import gr.aueb.resreveat.domain.Customer;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "jakarta", injectionStrategy = InjectionStrategy.CONSTRUCTOR, uses = {})
public abstract class CustomerMapper {

        public abstract CustomerRepresentation toRepresentation(Customer customer);

        public abstract List<CustomerRepresentation> toRepresentationList(List<Customer> customer);
}
