package gr.aueb.resreveat.representation;

import io.quarkus.runtime.annotations.RegisterForReflection;

@RegisterForReflection
public class CustomerRepresentation extends UserRepresentation {
    public String phoneNumber;
}
