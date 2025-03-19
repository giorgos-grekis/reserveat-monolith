package gr.aueb.resreveat.resouce;

import gr.aueb.resreveat.domain.Table;
import jakarta.enterprise.context.RequestScoped;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriBuilder;

import java.net.URI;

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

//    @PUT
//    @Transactional
//    public Response create (BorrowerRepresentation representation) {
//        if (representation.borrowerNo == null) {
//            throw new RuntimeException();
//        }
//
//        Borrower borrower = borrowerMapper.toModel(representation);
//        borrowerRepository.persist(borrower);
//        URI uri = UriBuilder.fromResource(BorrowerResource.class).path(String.valueOf(borrower.getBorrowerNo())).build();
//        return Response.created(uri).entity(borrowerMapper.toRepresentation(borrower)).build();
//    }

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
