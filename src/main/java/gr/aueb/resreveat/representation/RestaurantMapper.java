package gr.aueb.resreveat.representation;

import gr.aueb.resreveat.contacts.Address;
import gr.aueb.resreveat.domain.Restaurant;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "jakarta", injectionStrategy = InjectionStrategy.CONSTRUCTOR)
public abstract class RestaurantMapper {

    public static final RestaurantMapper INSTANCE = Mappers.getMapper(RestaurantMapper.class);

    public abstract RestaurantRepresentation toRepresentation(Restaurant restaurant);

    protected String mapAddress(Address address) {
        if (address == null) {
            return null;
        }
        return address.toString();
    }
}
