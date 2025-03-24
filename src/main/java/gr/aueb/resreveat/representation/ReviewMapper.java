package gr.aueb.resreveat.representation;

import gr.aueb.resreveat.domain.Review;
import gr.aueb.resreveat.domain.Restaurant;
import gr.aueb.resreveat.domain.Customer;
import gr.aueb.resreveat.persistence.RestaurantRepository;
import gr.aueb.resreveat.persistence.CustomerRepository;
import org.mapstruct.*;

import jakarta.inject.Inject;
import java.util.List;

@Mapper(componentModel = "jakarta",
        injectionStrategy = InjectionStrategy.CONSTRUCTOR)
public abstract class ReviewMapper {

    @Inject
    protected RestaurantRepository restaurantRepository;

    @Inject
    protected CustomerRepository customerRepository;

    @Mapping(target = "restaurantId", source = "restaurant.id")
    @Mapping(target = "customerUsername", source = "customer.username")
    public abstract ReviewRepresentation toRepresentation(Review review);

    // Μετατρέπει το ReviewRepresentation σε Review, αγνοώντας προσωρινά τα πεδία restaurant και customer.
    @Mapping(target = "restaurant", ignore = true)
    @Mapping(target = "customer", ignore = true)
    @Mapping(target = "createdAt", expression = "java(gr.aueb.resreveat.util.SystemDate.now())")
    public abstract Review toModel(ReviewRepresentation representation);

    public abstract List<ReviewRepresentation> toRepresentationList(List<Review> reviews);

    // Μετά τη μετατροπή, φορτώνει τις σχετικές οντότητες Restaurant και Customer από τα restaurantId και customerUsername.
    @AfterMapping
    protected void connectToEntities(ReviewRepresentation representation, @MappingTarget Review review) {
        if (representation.restaurantId != null) {
            Restaurant restaurant = restaurantRepository.findById(representation.restaurantId);
            if (restaurant == null) {
                throw new RuntimeException("Restaurant not found");
            }
            review.setRestaurant(restaurant);
        }

        if (representation.customerUsername != null) {
            Customer customer = customerRepository.findByUsername(representation.customerUsername);
            if (customer == null) {
                throw new RuntimeException("Customer not found");
            }
            review.setCustomer(customer);
        }
    }
}
