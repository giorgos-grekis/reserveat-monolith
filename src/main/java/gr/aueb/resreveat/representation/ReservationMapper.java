package gr.aueb.resreveat.representation;

import gr.aueb.resreveat.domain.Reservation;
import gr.aueb.resreveat.domain.Table;
import gr.aueb.resreveat.domain.Customer;
import gr.aueb.resreveat.persistence.CustomerRepository;
import gr.aueb.resreveat.persistence.TableRepository;
import org.mapstruct.*;

import jakarta.inject.Inject;
import java.util.List;

@Mapper(componentModel = "jakarta",
        injectionStrategy = InjectionStrategy.CONSTRUCTOR)
public abstract class ReservationMapper {

    @Inject
    protected TableRepository tableRepository;

    @Inject
    protected CustomerRepository customerRepository;

    @Mapping(target = "tableId", source = "table.id")
    @Mapping(target = "customerUsername", source = "customer.username")
    public abstract ReservationRepresentation toRepresentation(Reservation reservation);

    @Mapping(target = "table", ignore = true)
    @Mapping(target = "customer", ignore = true)
    @Mapping(target = "timeZone", expression = "java(Zone.valueOf(representation.timeZone))")
    @Mapping(source = "timeZone", target = "timeZone")
//    @Mapping(target = "currentStatus", expression = "java(Status.valueOf(representation.currentStatus))")
    @Mapping(target = "createdAt", expression = "java(SystemDate.now())")
    public abstract Reservation toModel(ReservationRepresentation representation);

    public abstract List<ReservationRepresentation> toRepresentationList(List<Reservation> reservations);

    @AfterMapping
    protected void connectToEntities(ReservationRepresentation representation, @MappingTarget Reservation reservation) {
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
    }
}
