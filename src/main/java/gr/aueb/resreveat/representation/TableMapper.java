package gr.aueb.resreveat.representation;

import gr.aueb.resreveat.domain.Table;
import gr.aueb.resreveat.domain.Restaurant;
//import gr.aueb.resreveat.persistence.RestaurantRepository;
import jakarta.inject.Inject;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "jakarta",
        injectionStrategy = InjectionStrategy.CONSTRUCTOR
//        , uses = {RestaurantMapper.class}
)
public abstract class TableMapper {

//    @Inject
//    RestaurantRepository restaurantRepository;

    @Mapping(target = "restaurantId", source = "restaurant.id")  // Μετατροπή του restaurant σε id
    public abstract TableRepresentation toRepresentation(Table table);

    @Mapping(target = "restaurant", ignore = true) // Το restaurant θα γίνει set μετά το mapping
    public abstract Table toModel(TableRepresentation representation);

    public abstract List<TableRepresentation> toRepresentationList(List<Table> tables);

//    @AfterMapping
//    protected void connectToRestaurant(TableRepresentation representation, @MappingTarget Table table) {
//        if (representation.restaurantId != null) {
//            Restaurant restaurant = restaurantRepository.findById(representation.restaurantId);
//            if (restaurant == null) {
//                throw new RuntimeException("Restaurant not found with ID: " + representation.restaurantId);
//            }
//            table.setRestaurant(restaurant);
//        }
//    }
}
