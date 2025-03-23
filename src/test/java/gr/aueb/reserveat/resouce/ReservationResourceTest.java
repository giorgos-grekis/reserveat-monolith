package gr.aueb.reserveat.resouce;
import gr.aueb.reserveat.IntegrationBase;
import gr.aueb.resreveat.representation.ReservationRepresentation;
import io.quarkus.test.junit.QuarkusTest;
import static io.restassured.RestAssured.given;

import io.restassured.common.mapper.TypeRef;
import io.restassured.http.ContentType;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

@QuarkusTest
public class ReservationResourceTest extends IntegrationBase {

    @Test
    public void getAllReservations_validUser_returnsReservations() {
        List<ReservationRepresentation> reservations = given()
                .header("X-Username", "superUser")
                .header("X-Password", "superUser")
                .when().get("/reservations")
                .then()
                .statusCode(200)
                .extract().as(new TypeRef<List<ReservationRepresentation>>() {});

        Assertions.assertNotNull(reservations);

        Assertions.assertTrue(reservations.size() > 0);
    }

    @Test
    public void getAllReservations_invalidUser_returnsAccessDenied() {
        given()
                .header("X-Username", "wrongUser")
                .header("X-Password", "wrongPass")
                .when().get("/reservations")
                .then()
                .statusCode(403)
                .body(Matchers.equalTo("Access denied"));
    }

    @Test
    public void getAllReservations_UnauthorizedUser_returnsUnauthorized() {
        given()
                .when().get("/reservations")
                .then()
                .statusCode(401)
                .body(Matchers.equalTo("HTTP 401 Unauthorized"));
    }

    // username  (Customer)
    @Test
    public void createReservation_validRequest_returnsCreatedReservation() {

        String body = """
        {
          "peopleAmount": 4,
          "timeZone": "BREAKFAST",
          "reservationTime": "2025-03-22T20:30:00",
          "customerUsername": "George12",
          "restaurantId": "2"
        }
        """;

        ReservationRepresentation created = given()
                .contentType(ContentType.JSON)
                .body(body)
                .when().post("/reservations")
                .then()
                .statusCode(201)
                .extract().as(ReservationRepresentation.class);



        Assertions.assertNotNull(created, "Η κράτηση δεν πρέπει να είναι null");
        Assertions.assertNotNull(created.id, "Το ID της κράτησης δεν πρέπει να είναι null");
        Assertions.assertEquals(4, created.peopleAmount, "Ο αριθμός των ατόμων δεν ταιριάζει");
        Assertions.assertEquals("BREAKFAST", created.timeZone, "Η χρονική ζώνη δεν ταιριάζει");
        Assertions.assertEquals("George12", created.customerUsername, "Το username του πελάτη δεν ταιριάζει");
        Assertions.assertEquals(2, created.restaurantId, "Το ID του εστιατορίου δεν ταιριάζει");

        LocalDateTime expectedTime = LocalDateTime.parse("2025-03-22T20:30:00");
        Assertions.assertEquals(expectedTime, created.reservationTime, "Η ημερομηνία και ώρα κράτησης δεν ταιριάζει");
    }

    // username (Not a customer)
    @Test
    public void createReservation_invalidCustomerUsername_returnsBadRequest() {
        String body = """
            {
              "peopleAmount": 4,
              "timeZone": "BREAKFAST",
              "reservationTime": "2025-03-22T20:30:00",
              "customerUsername": "admin",
              "restaurantId": "2"
            }
            """;

        given()
                .contentType(ContentType.JSON)
                .body(body)
                .when().post("/reservations")
                .then()
                .statusCode(400)
                .body(Matchers.equalTo("Error creating reservation: Customer not found"));
    }

    // Restaurant not found
    @Test
    public void createReservation_RestaurantNotFound() {
        String reservationJson = """
    {
      "peopleAmount": 4,
      "timeZone": "BREAKFAST",
      "reservationTime": "2025-03-22T20:30:00",
      "customerUsername": "admin",
      "restaurantId": "50"
    }
    """;

        given()
                .contentType(ContentType.JSON)
                .body(reservationJson)
                .when().post("/reservations")
                .then()
                .statusCode(400)
                .body(Matchers.equalTo("Error creating reservation: Restaurant not found"));
    }


    @Test
    public void createReservation_invalidRequest_returnsBadRequest() {
        given()
                .contentType(ContentType.JSON)
                .body("") // Sending an empty body
                .when().post("/reservations")
                .then()
                .statusCode(400);
    }

    //    X-Username=admin (FLOOR_MANAGER)
    @Test
    public void updateReservationStatus_validRequest_returnsUpdatedStatus() {
        String body = """
        {
          "currentStatus": "COMPLETED"
        }
        """;

        ReservationRepresentation updatedReservation = given()
                .header("X-Username", "admin")
                .contentType(ContentType.JSON)
                .body(body)
                .when().put("/reservations/100/status")
                .then()
                .statusCode(200)
                .extract().as(ReservationRepresentation.class);

        // Επιβεβαιώσεις για την απάντηση
        Assertions.assertNotNull(updatedReservation, "Η απάντηση δεν πρέπει να είναι null");
        Assertions.assertEquals("COMPLETED", updatedReservation.currentStatus, "Το status της κράτησης δεν ενημερώθηκε σωστά");
    }

    @Test
    public void updateReservationStatus_withoutHeaders_returnsForbidden() {
        String body = """
        {
          "currentStatus": "COMPLETED"
        }
        """;

        given()
                .contentType(ContentType.JSON)
                .body(body)
                .when().put("/reservations/100/status")
                .then()
                .statusCode(403)
                .body(Matchers.equalTo("You do not have permission to change the status"));
    }

    //   Invalid status value
    @Test
    public void updateReservationStatus_InvalidStatusValue() {
        String body = """
        {
          "currentStatus": ""
        }
        """;

        given()
                .header("X-Username", "admin")
                .contentType(ContentType.JSON)
                .body(body)
                .when().put("/reservations/100/status")
                .then()
                .statusCode(400)
                .body(Matchers.equalTo("Invalid status value"));
    }

    //   Not have permission to change the status
    @Test
    public void updateReservationStatus_NotHavePermissionToChangeTheStatus() {
        String body = """
        {
           "currentStatus": "COMPLETED"
        }
        """;

        given()
                .header("X-Username", "admi")
                .contentType(ContentType.JSON)
                .body(body)
                .when().put("/reservations/100/status")
                .then()
                .statusCode(403)
                .body(Matchers.equalTo("You do not have permission to change the status"));
    }

    //   Reservation not found
    @Test
    public void updateReservationStatus_ReservationNotFound() {
        String body = """
        {
          "currentStatus": "COMPLETED"
        }
        """;

        given()
                .header("X-Username", "admin")
                .contentType(ContentType.JSON)
                .body(body)
                .when().put("/reservations/50/status")
                .then()
                .statusCode(404)
                .body(Matchers.equalTo("Reservation not found"));
    }

    // Missing status value
    @Test
    public void updateReservationStatus_MissingStatusValue() {
        String body = """
        {}
        """;

        given()
                .header("X-Username", "admin")
                .contentType(ContentType.JSON)
                .body(body)
                .when().put("/reservations/50/status")
                .then()
                .statusCode(400)
                .body(Matchers.equalTo("Missing status value"));
    }

    // X-Username=Kostas (not a FLOOR_MANAGER)
    @Test
    public void updateReservationStatus_withWrongHeaders_returnsForbidden() {
        String body = """
        {
          "currentStatus": "COMPLETED"
        }
        """;

        given()
                .header("X-Username", "Kostas")
                .contentType(ContentType.JSON)
                .body(body)
                .when().put("/reservations/100/status")
                .then()
                .statusCode(403)
                .body(Matchers.equalTo("You do not have permission to change the status"));
    }

}
