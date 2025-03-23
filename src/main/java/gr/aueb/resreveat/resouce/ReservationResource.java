package gr.aueb.resreveat.resouce;

import static gr.aueb.resreveat.resouce.ReserveatUri.RESERVATION;

import gr.aueb.resreveat.domain.Reservation;
import gr.aueb.resreveat.domain.Status;
import gr.aueb.resreveat.domain.User;
import gr.aueb.resreveat.dto.StatusUpdateRequest;
import gr.aueb.resreveat.representation.ReservationMapper;
import gr.aueb.resreveat.representation.ReservationRepresentation;
import gr.aueb.resreveat.representation.UserMapper;
import gr.aueb.resreveat.representation.UserRepresentation;
import gr.aueb.resreveat.service.ReservationService;
import gr.aueb.resreveat.service.UserService;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;
import java.util.stream.Collectors;

//RESERVATION
//CREATE - POST /reservations
//Body Parameters:
//        {
//people_amount: Integer,
//time_zone: ENUM - Zone,
//datetime: String,
//restaurant_id: Integer,
//_requestor: String (username)
//            }
//
//
//FIND - GET /reservations/{id} ??????????
//Query Parameter: _requestor
//
//Note: Check access - requestor has the reservation or requestor is reataurant admin
//
//

//CHANGE STATUS - PUT /reservations/{id}
//Body Parameters: _requestor, status



@Path(RESERVATION)
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RequestScoped
public class ReservationResource {

    @Inject
    ReservationService reservationService;


    @GET
    public Response getAllReservations(@HeaderParam("X-Username") String username,
                                @HeaderParam("X-Password") String password) {
        try {
            List<Reservation> reservations = reservationService.superUserGetAllReservations(username, password);


           // Μετατροπή χρηστών σε ReservationRepresentation χρησιμοποιώντας το mapper
            List<ReservationRepresentation> reservationRepresentations = reservations.stream()
                    .map(ReservationMapper.INSTANCE::toRepresentation)
                    .collect(Collectors.toList());

            return Response.ok(reservationRepresentations).build();

//            return Response.ok(reservations).build();

        } catch (ForbiddenException e) {
            return Response.status(Response.Status.FORBIDDEN).entity(e.getMessage()).build();
        } catch (NotAuthorizedException e) {
            return Response.status(Response.Status.UNAUTHORIZED).entity(e.getMessage()).build();
        }
    }


    @POST
    public Response createReservation(ReservationRepresentation reservationRep) {
        try {
            ReservationRepresentation createdReservation = reservationService.createReservation(reservationRep);
            return Response.status(Response.Status.CREATED)
                    .entity(createdReservation)
                    .build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Error creating reservation: " + e.getMessage())
                    .build();
        }
    }


    // PUT /reservations/{id}/status
    @PUT
    @Path("/{id}/status")
    @Consumes("application/json")
    @Produces("application/json")
    public Response updateReservationStatus(@PathParam("id") Integer reservationId,
                                            StatusUpdateRequest newStatusString,
                                            @HeaderParam("X-Username") String authHeader) {
        return reservationService.updateReservationStatus(reservationId, newStatusString, authHeader);
    }



}
