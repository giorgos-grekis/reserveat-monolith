package gr.aueb.resreveat.resouce;


import gr.aueb.resreveat.domain.User;
import gr.aueb.resreveat.dto.LoginRequest;
import gr.aueb.resreveat.representation.UserMapper;
import gr.aueb.resreveat.representation.UserRepresentation;
import gr.aueb.resreveat.service.AuthService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/login")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class AuthResource {

    @Inject
    AuthService authService;

    @Inject
    UserMapper userMapper;

    @POST
    public Response login(LoginRequest request) {
        try {
            User user = authService.authenticate(request);

            UserRepresentation userRep = userMapper.toRepresentation(user);

            return Response.ok(userRep).build();
        } catch (NotAuthorizedException e) {
            return Response.status(Response.Status.UNAUTHORIZED).entity("Invalid credentials").build();
        }
    }
}
