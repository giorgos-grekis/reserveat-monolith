package gr.aueb.resreveat.representation;

import gr.aueb.resreveat.contacts.EmailAddress;
import io.quarkus.runtime.annotations.RegisterForReflection;
import jakarta.validation.constraints.Email;
@RegisterForReflection
public class CustomerRepresentation {
    public String username;
    public String firstName;
    public String lastName;
    public String email;
}
