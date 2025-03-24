package gr.aueb.resreveat.resouce;

import static gr.aueb.resreveat.resouce.ReserveatUri.REVIEW;

import gr.aueb.resreveat.domain.Customer;
import gr.aueb.resreveat.domain.Review;
import gr.aueb.resreveat.persistence.ReviewRepository;
import gr.aueb.resreveat.representation.ReviewMapper;
import gr.aueb.resreveat.representation.ReviewRepresentation;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriBuilder;

import java.net.URI;
import java.util.Collections;
import java.util.List;

@Path(REVIEW)
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RequestScoped
public class ReviewResource {

    @Inject
    ReviewRepository reviewRepository;

    @Inject
    ReviewMapper reviewMapper;

    @GET
    @Path("/{id}")
    @Transactional
    public Response getReviewsById(@PathParam("id") Integer id) {

        Review review = reviewRepository.findById(id);
        if (review == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok().entity(reviewMapper.toRepresentation(review)).build();

    }

    @POST
    @Transactional
    public Response createReview(ReviewRepresentation representation) {

        Review review =reviewMapper.toModel(representation);
        reviewRepository.persist(review);
        URI uri = UriBuilder.fromResource(ReviewResource.class).path(String.valueOf(review.getId())).build();
        return Response.created(uri).entity(reviewMapper.toRepresentation(review)).build();
    }

    @GET
    @Transactional
    public  List<ReviewRepresentation> getReviewsByRestaurant(@QueryParam("restaurantId") Integer restaurantId) {
        if (restaurantId == null) {
            return Collections.emptyList();
        }
        return reviewMapper.toRepresentationList(reviewRepository.findByRestaurantId(restaurantId));
    }
}


