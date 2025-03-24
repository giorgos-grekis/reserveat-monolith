package gr.aueb.reserveat.resource;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import gr.aueb.reserveat.Fixture;
import gr.aueb.reserveat.IntegrationBase;
import gr.aueb.resreveat.domain.Customer;
import gr.aueb.resreveat.representation.CustomerRepresentation;
import gr.aueb.resreveat.representation.ReviewRepresentation;
import gr.aueb.resreveat.resouce.ReserveatUri;
import io.quarkus.test.junit.QuarkusTest;
import io.restassured.common.mapper.TypeRef;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;


@QuarkusTest
public class ReviewResourceTest extends IntegrationBase {

    @Test
    public void findReview() {
        ReviewRepresentation a = when().get(Fixture.API_ROOT + ReserveatUri.REVIEW + "/" + Fixture.Review.id)
                .then()
                .statusCode(200)
                .extract().as(ReviewRepresentation.class);
        Assertions.assertEquals(Fixture.Review.id, a.id);
    }

    @Test
    public void searchReviewForRestaurant() throws JsonMappingException, JsonProcessingException {


        List<ReviewRepresentation> reviews = given().queryParam("restaurantId", 0).
                when().get(Fixture.API_ROOT + ReserveatUri.REVIEW)
                .then()
                .statusCode(200)
                .extract().as(new TypeRef<List<ReviewRepresentation>>() {
                });

        Assertions.assertEquals(1, reviews.size());

    }

    @Test
    public void create() {
        ReviewRepresentation representation = new ReviewRepresentation();

        representation.comment  = "Very quality products";
        representation.rating = "EXCELLENT";
        representation.restaurantId = 0;
        representation.customer = "Kostas1";

        ReviewRepresentation created = given()
                .contentType(ContentType.JSON)
                .body(representation)
                .when().post(Fixture.API_ROOT + ReserveatUri.REVIEW)
                .then().statusCode(201).header("Location", Fixture.API_ROOT + ReserveatUri.REVIEW + "/" + 1 )
                .extract().as(ReviewRepresentation.class);


        Assertions.assertEquals(1, created.id);
    }

}







