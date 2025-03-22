package gr.aueb.resreveat.resouce;

import static gr.aueb.resreveat.resouce.ReserveatUri.USER;
import gr.aueb.resreveat.domain.User;
import gr.aueb.resreveat.service.UserService;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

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
    public List<User> getUsers() {
        return userService.getAllUsers();
    }


}
