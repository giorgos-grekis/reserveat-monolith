package gr.aueb.reserveat.resouce;
import static io.restassured.RestAssured.given;
import gr.aueb.reserveat.IntegrationBase;
import gr.aueb.resreveat.representation.UserRepresentation;
import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

@QuarkusTest
public class AuthResourceTest extends IntegrationBase {

    @Test
    public void testLoginSuccess() {
        String body = """
            {
                "username": "thanos23",
                "password": "123456789"
            }
            """;

        UserRepresentation userRep = given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post("/login")
                .then()
                .statusCode(200)
                .extract().as(UserRepresentation.class);


        Assertions.assertEquals("thanos23", userRep.username);
    }

    @Test
    public void testLoginFailure() {

        String body = """
            {
                "username": "invalidUser",
                "password": "wrongPassword"
            }
            """;

        given()
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post("/login")
                .then()
                .statusCode(401);
    }
}
