package gr.aueb.resreveat.representation;

import gr.aueb.resreveat.contacts.EmailAddress;
import io.quarkus.runtime.annotations.RegisterForReflection;

@RegisterForReflection
public class FloorManagerRepresentation {
        public String username;
        public String firstName;
        public String lastName;
        public String email;
}
