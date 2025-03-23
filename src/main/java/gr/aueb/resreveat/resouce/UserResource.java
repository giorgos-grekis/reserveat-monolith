package gr.aueb.resreveat.resouce;

import static gr.aueb.resreveat.resouce.ReserveatUri.USER;

import gr.aueb.resreveat.domain.Customer;
import gr.aueb.resreveat.domain.FloorManager;
import gr.aueb.resreveat.domain.Owner;
import gr.aueb.resreveat.domain.User;
import gr.aueb.resreveat.dto.CreateAdminUserRequest;
import gr.aueb.resreveat.dto.CustomerUserRequest;
import gr.aueb.resreveat.persistence.UserRepository;
import gr.aueb.resreveat.representation.CustomerMapper;
import gr.aueb.resreveat.representation.CustomerRepresentation;
import gr.aueb.resreveat.representation.UserMapper;
import gr.aueb.resreveat.representation.UserRepresentation;
import gr.aueb.resreveat.service.UserService;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;





@Path(USER)
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RequestScoped
public class UserResource {


    @Inject
    UserService userService;

    @Inject
    UserRepository userRepository;

    @Inject
    CustomerMapper customerMapper;

    @Inject
    UserMapper userMapper;

    // superUser can get all users
    @GET
    public Response getAllUsers(@HeaderParam("X-Username") String username,
                                @HeaderParam("X-Password") String password) {
        try {
            List<User> users = userService.superUserGetAllUsers(username, password);

            // Μετατροπή χρηστών σε UserRepresentation χρησιμοποιώντας το mapper
            List<UserRepresentation> userRepresentations = users.stream()
                    .map(UserMapper.INSTANCE::toRepresentation)
                    .collect(Collectors.toList());

            return Response.ok(userRepresentations).build();

        } catch (ForbiddenException e) {
            return Response.status(Response.Status.FORBIDDEN).entity(e.getMessage()).build();
        } catch (NotAuthorizedException e) {
            return Response.status(Response.Status.UNAUTHORIZED).entity(e.getMessage()).build();
        }
    }


    // a specific user can get profile
    @GET
    @Path("/{username}")
    public Response getUserByUsername(@PathParam("username") String username,
                                      @HeaderParam("X-Username") String authUsername,
                                      @HeaderParam("X-Password") String authPassword) {
        try {
            User user = userService.getUserByUsername(username, authUsername, authPassword).orElse(null);

            if (user == null) {
                return Response.status(Response.Status.NOT_FOUND).build();
            }

            UserRepresentation userRep = userMapper.toRepresentation(user);

            return  Response.status(Response.Status.CREATED).entity(userRep).build();


        } catch (ForbiddenException e) {
            return Response.status(Response.Status.FORBIDDEN).entity(e.getMessage()).build();
        } catch (NotAuthorizedException e) {
            return Response.status(Response.Status.UNAUTHORIZED).entity(e.getMessage()).build();
        }
    }



    // create admin or floor_manager
    @POST
    @Path("/admin")
    @Transactional
    public Response createAdminUser(CreateAdminUserRequest request) {
        if (!request.getUserType().equalsIgnoreCase("owner") &&
                !request.getUserType().equalsIgnoreCase("floor_manager")) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Invalid user_type. Must be 'owner' or 'floor_manager'.")
                    .build();
        }

        User user;
        if (request.getUserType().equalsIgnoreCase("owner")) {
            user = new Owner(request.getUsername(), request.getPassword(), request.getFirstName(),
                    request.getLastName(), request.getEmail());
        } else {
            user = new FloorManager(request.getUsername(), request.getPassword(), request.getFirstName(),
                    request.getLastName(), request.getEmail());
        }

        userRepository.persist(user);

        UserRepresentation userRepresentation = userMapper.toRepresentation(user);

        URI uri = UriBuilder.fromResource(UserResource.class).path(String.valueOf(user.getUsername())).build();

        return Response.created(uri).status(Response.Status.CREATED).entity(userRepresentation).build();
    }


    @POST
    @Path("/customer")
    @Transactional
    public Response createCustomerUser(CustomerUserRequest request) {
        if (!request.getUserType().equalsIgnoreCase("customer")) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Invalid user_type. Must be customer.")
                    .build();
        }

        Customer user;

        user = new Customer(request.getUsername(), request.getPassword(), request.getFirstName(),
                    request.getLastName(), request.getEmail(), request.getPhoneNumber());

        userRepository.persist(user);

        CustomerRepresentation customerRepresentation = customerMapper.toRepresentation(user);

        URI uri = UriBuilder.fromResource(UserResource.class).path(String.valueOf(user.getUsername())).build();

        return Response.created(uri).status(Response.Status.CREATED).entity(customerRepresentation).build();
    }




}



