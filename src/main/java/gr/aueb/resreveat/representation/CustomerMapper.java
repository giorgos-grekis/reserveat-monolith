package gr.aueb.resreveat.representation;

import com.google.i18n.phonenumbers.Phonenumber;
import gr.aueb.resreveat.contacts.EmailAddress;
import gr.aueb.resreveat.contacts.TelephoneNumber;
import gr.aueb.resreveat.domain.Customer;
import jakarta.validation.constraints.Email;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "jakarta", injectionStrategy = InjectionStrategy.CONSTRUCTOR, uses = {})
public abstract class CustomerMapper {

        public static CustomerMapper INSTANCE = Mappers.getMapper(CustomerMapper.class);

        public abstract CustomerRepresentation toRepresentation(Customer customer);

        public abstract List<CustomerRepresentation> toRepresentationList(List<Customer> customer);

        public String mapEmail(EmailAddress email) {
               return email.toString();
       }

       public String mapPhoneNumber(TelephoneNumber phone) {
         return phone.getTelephoneNumber();
       }

}
