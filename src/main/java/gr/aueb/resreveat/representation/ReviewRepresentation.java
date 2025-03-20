package gr.aueb.resreveat.representation;

import io.quarkus.runtime.annotations.RegisterForReflection;
import java.time.LocalDate;

@RegisterForReflection
public class ReviewRepresentation {
    public Integer id;
    public String comment;
    public String rating;
    public LocalDate createdAt;
    public Integer restaurantId;
    public String customerUsername;
}
