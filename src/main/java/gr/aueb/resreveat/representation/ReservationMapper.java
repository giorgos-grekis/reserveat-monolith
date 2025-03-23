// TODO: test ReservationMapper
package gr.aueb.resreveat.representation;

import gr.aueb.resreveat.domain.Reservation;
import gr.aueb.resreveat.domain.Restaurant;
import gr.aueb.resreveat.domain.Table;
import gr.aueb.resreveat.domain.Customer;
import gr.aueb.resreveat.persistence.CustomerRepository;
import gr.aueb.resreveat.persistence.ReservationRepository;
import gr.aueb.resreveat.persistence.RestaurantRepository;
import gr.aueb.resreveat.persistence.TableRepository;
import org.mapstruct.*;

import jakarta.inject.Inject;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "jakarta",
        injectionStrategy = InjectionStrategy.CONSTRUCTOR)
public abstract class ReservationMapper {

    public static final ReservationMapper INSTANCE = Mappers.getMapper(ReservationMapper.class);

    @Inject
    protected TableRepository tableRepository;

    @Inject
    protected CustomerRepository customerRepository;

    @Inject
    protected RestaurantRepository restaurantRepository;

    @Mapping(target = "tableId", source = "table.id")
    @Mapping(target = "restaurantId", source = "restaurant.id")
    @Mapping(target = "customerUsername", source = "customer.username")
    public abstract ReservationRepresentation toRepresentation(Reservation reservation);

    @Mapping(target = "table", ignore = true)
    @Mapping(target = "customer", ignore = true)
    @Mapping(source = "timeZone", target = "timeZone")
    public abstract Reservation toModel(ReservationRepresentation representation);

    public abstract List<ReservationRepresentation> toRepresentationList(List<Reservation> reservations);

    @AfterMapping
    public void connectToEntities(ReservationRepresentation representation, @MappingTarget Reservation reservation) {
        if (representation.tableId != null) {
            Table table = tableRepository.findById(representation.tableId);
            if (table == null) {
                throw new RuntimeException("Table not found");
            }
            reservation.setTable(table);
        }

        if (representation.customerUsername != null) {
            Customer customer = customerRepository.findByUsername(representation.customerUsername);
            if (customer == null) {
                throw new RuntimeException("Customer not found");
            }
            reservation.setCustomer(customer);
        }

        if (representation.restaurantId != null) {
            Restaurant restaurant = restaurantRepository.findById(representation.restaurantId);
            if (restaurant == null) {
                throw new RuntimeException("Restaurant not found");
            }
            reservation.setRestaurant(restaurant);
        }
    }


}
