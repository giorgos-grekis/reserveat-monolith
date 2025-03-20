package gr.aueb.resreveat.representation;

import io.quarkus.runtime.annotations.RegisterForReflection;

@RegisterForReflection
public class OwnerRepresentation {
    public String username;
    public String firstName;
    public String lastName;
    public String email;
}
