package gr.aueb.resreveat.resouce;

import static gr.aueb.resreveat.resouce.ReserveatUri.RESTAURANT;

import gr.aueb.resreveat.domain.Restaurant;
import gr.aueb.resreveat.representation.RestaurantRepresentation;
import gr.aueb.resreveat.request.CreateRestaurant;
import gr.aueb.resreveat.service.RestaurantService;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path(RESTAURANT)
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RequestScoped
public class RestaurantResource {

    @Inject
    RestaurantService restaurantService;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @Transactional
    public Response getRestaurants(@QueryParam("cuisine_type") String cuisine) {
        System.out.println(cuisine);
        List<RestaurantRepresentation> restaurants = restaurantService.getAllRestaurants(cuisine);
        return Response.ok(restaurants).build();
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @Path("/{restaurant_id}")
    @Transactional
    public Response get(@PathParam("restaurant_id") Integer id) {
        return restaurantService.getRestaurant(id);
    }

    @POST
    @Transactional
    public Response createRestaurant(@QueryParam("_requestor") String owner, CreateRestaurant request) {
        return restaurantService.addRestaurant(request.restaurant, request.tables, request.floorManager, owner);
    }

    @GET
    @Path("/test")
    @Transactional
    public RestaurantRepresentation test() {
        RestaurantRepresentation r = new RestaurantRepresentation();
        r.name = "i am a test";
        return r;
    }

}
