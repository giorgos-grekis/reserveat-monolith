package gr.aueb.resreveat.resouce;

import jakarta.enterprise.context.RequestScoped;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@Path("/test")
@RequestScoped
public class TestResource {
    @GET
//    @Path("{bookId:[0-9]*}")
//    @Produces(MediaType.APPLICATION_JSON)
//    @Transactional
    public String Response () {
        return "ok";
    }
}
