package gr.aueb.resreveat.resouce;

import static gr.aueb.resreveat.resouce.ReserveatUri.USER;
import gr.aueb.resreveat.domain.User;
import gr.aueb.resreveat.service.UserService;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;


//USER
//CREATE CUSTOMER - POST /users/customer
//Body Parameters:
//        {
//username: String,
//password: String,
//fist_name: String,
//last_name: String,
//email: String,
//address: String ,
//phone_number: String
//            }
//
//
//CREATE ADMIN - POST /users/admin
//Body Parameters:
//        {
//username: String,
//password: String,
//fist_name: String,
//last_name: String,
//email: String,
//role: ENUM('owner', 'floor_manager')
//            }
//
//
//FIND USER - GET /users/{id}
//
//
//LIST USERS - GET /users
//Query Parameters: role

@Path(USER)
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RequestScoped
public class UserResource {


    @Inject
    UserService userService;

    @GET
    public Response getAllUsers(@HeaderParam("X-Username") String username,
                                @HeaderParam("X-Password") String password) {
        try {
            List<User> users = userService.superUserGetAllUsers(username, password);
            return Response.ok(users).build();
        } catch (ForbiddenException e) {
            return Response.status(Response.Status.FORBIDDEN).entity(e.getMessage()).build();
        } catch (NotAuthorizedException e) {
            return Response.status(Response.Status.UNAUTHORIZED).entity(e.getMessage()).build();
        }
    }

//    @Inject
//    UserService userService;
//    @GET
//    public List<User> getUsers() {
//        return userService.getAllUsers();
//    }


}
