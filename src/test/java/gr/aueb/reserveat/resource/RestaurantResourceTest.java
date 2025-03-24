package gr.aueb.reserveat.resource;

import gr.aueb.reserveat.Fixture;
import gr.aueb.reserveat.IntegrationBase;
import gr.aueb.resreveat.representation.RestaurantRepresentation;
import gr.aueb.resreveat.request.CreateRestaurant;
import gr.aueb.resreveat.resouce.ReserveatUri;
import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;


import java.util.List;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

@QuarkusTest
public class RestaurantResourceTest extends IntegrationBase {

    @Test
    public void getAllRestaurants() {
        List<RestaurantRepresentation> response =
            when()
                .get(Fixture.API_ROOT + ReserveatUri.RESTAURANT)
            .then()
                .statusCode(200)
                .extract()
                .response().body().jsonPath().getList("");

        assertEquals(1, response.size());
    }

    @Test
    public void gerRestaurantsWithCuisineType() {
        List<RestaurantRepresentation> response =
                given()
                        .queryParam("cuisineType", "greek-cyprus-cuisine")
                    .when()
                        .get(Fixture.API_ROOT + ReserveatUri.RESTAURANT)
                    .then()
                        .statusCode(200)
                        .extract()
                        .response().body().jsonPath().getList("");

        assertEquals(1, response.size());
    }

    @Test
    public void gerRestaurantsWithCuisineTypeNotFound() {
        List<RestaurantRepresentation> response =
                given()
                        .queryParam("cuisine_type", "not-existing-cuisine-type")
                    .when()
                        .get(Fixture.API_ROOT + ReserveatUri.RESTAURANT)
                    .then()
                        .statusCode(200)
                        .extract()
                        .response().body().jsonPath().getList("");

        assertEquals(0, response.size());
    }

    @Test
    public void getRestaurantWithId() {
        RestaurantRepresentation response =
        when()
                .get(Fixture.API_ROOT + ReserveatUri.RESTAURANT + "/0")
                .then()
                .statusCode(200)
                .extract().as(RestaurantRepresentation.class);

        assertEquals("mike-restaurant", response.name);
    }

    @Test
    public void getRestaurantWithIdNotFound() {
        given()
                .when()
                .get(Fixture.API_ROOT + ReserveatUri.RESTAURANT + "/10")
                .then()
                .statusCode(404);
    }

    @Test
    public void postRestaurant() {
        CreateRestaurant restaurant = Fixture.getCreateRestaurantRequest();

        CreateRestaurant response =
        given()
            .contentType(ContentType.JSON)
            .body(restaurant)
            .queryParam("_requestor", "thanos23")
        .when()
            .post(Fixture.API_ROOT + ReserveatUri.RESTAURANT )
        .then()
            .statusCode(200)
            .extract().as(CreateRestaurant.class);

        System.out.println(response);
    }
}
