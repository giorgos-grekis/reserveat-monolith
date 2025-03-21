package gr.aueb.resreveat.resouce;

import gr.aueb.resreveat.domain.Table;
import gr.aueb.resreveat.service.ExampleService;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriBuilder;

import java.net.URI;

@Path("/test")
@RequestScoped
public class ExampleResource {
    @Inject
    ExampleService exampleService;

    @GET
    public String Response () {
        return "ok";
    }

    @PUT
    @Path("/table")
    @Transactional
    public Response createTable(Table table) {
        Table savedTable = exampleService.createTable(table);
        URI uri = UriBuilder.fromResource(ExampleService.class).path(String.valueOf(savedTable.getId())).build();
        return Response.created(uri).entity(savedTable.getId()).build();
    }



    @PUT
    @Transactional
    public Response create (Table table) {
        if (table.getId() == null) {
            throw new RuntimeException();
        }

        URI uri = UriBuilder.fromResource(Table.class).path(String.valueOf(table.getId())).build();
        return Response.created(uri).entity(table.getId()).build();
    }

}
