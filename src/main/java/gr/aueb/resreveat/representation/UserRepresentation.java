package gr.aueb.resreveat.representation;

import org.mapstruct.Mapping;

public class UserRepresentation {
    public String username;
    public String firstName;
    public String lastName;
    public String email;
    public String userType; // Αυτή η τιμή θα γεμίσει μέσω του Mapper
}
