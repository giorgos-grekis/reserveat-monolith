package gr.aueb.reserveat.resouce;
import static io.restassured.RestAssured.given;
import gr.aueb.reserveat.IntegrationBase;
import gr.aueb.resreveat.dto.LoginRequest;
import gr.aueb.resreveat.representation.UserRepresentation;
import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

@QuarkusTest
public class AuthResourceTest extends IntegrationBase {

    @Test
    public void testLoginSuccess() {
        LoginRequest request = new LoginRequest();
        request.username = "thanos23";
        request.password = "123456789";

        UserRepresentation userRep = given()
                .contentType(ContentType.JSON)
                .body(request)
                .when()
                .post("/login")
                .then()
                .statusCode(200)
                .extract().as(UserRepresentation.class);


        Assertions.assertEquals("thanos23", userRep.username);
    }

    @Test
    public void testLoginFailure() {
        LoginRequest request = new LoginRequest();
        request.username = "invalidUser";
        request.password = "wrongPassword";

        given()
                .contentType(ContentType.JSON)
                .body(request)
                .when()
                .post("/login")
                .then()
                .statusCode(401);
    }
}
