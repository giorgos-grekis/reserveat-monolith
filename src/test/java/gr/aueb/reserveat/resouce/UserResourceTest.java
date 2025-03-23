package gr.aueb.reserveat.resouce;

import gr.aueb.reserveat.IntegrationBase;
import gr.aueb.resreveat.dto.CreateAdminUserRequest;
import gr.aueb.resreveat.dto.CustomerUserRequest;
import static io.restassured.RestAssured.given;
import gr.aueb.resreveat.representation.UserRepresentation;
import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

@QuarkusTest
public class UserResourceTest extends IntegrationBase {

    @Test
    public void testGetAllUsersSuccess() {
        given()
                .header("X-Username", "superUser")
                .header("X-Password", "superUser")
                .when()
                .get("/users")
                .then()
                .statusCode(200);
    }

    @Test
    public void testGetUserByUsernameSuccess() {
        UserRepresentation userRep = given()
                .header("X-Username", "thanos23")
                .header("X-Password", "123456789")
                .when()
                .get("/users/thanos23")
                .then()
                .statusCode(201)
                .extract().as(UserRepresentation.class);

        Assertions.assertEquals("thanos23", userRep.username);
    }

    @Test
    public void testCreateAdminUserSuccess() {
        CreateAdminUserRequest request = new CreateAdminUserRequest();
        request.setUsername("newOwner");
        request.setPassword("ownerPass");
        request.setFirstName("New");
        request.setLastName("Owner");
        request.setEmail("newowner@gmail.com");
        request.setUserType("owner");

        given()
                .contentType(ContentType.JSON)
                .body(request)
                .when()
                .post("/users/admin")
                .then()
                .statusCode(201);
    }

    @Test
    public void testCreateCustomerUserSuccess() {
        CustomerUserRequest request = new CustomerUserRequest();
        request.setUsername("newCustomer");
        request.setPassword("customerPass");
        request.setFirstName("New");
        request.setLastName("Customer");
        request.setEmail("newcustomer@gmail.com");
        request.setPhoneNumber("1234567890");
        request.setUserType("customer");

        given()
                .contentType(ContentType.JSON)
                .body(request)
                .when()
                .post("/users/customer")
                .then()
                .statusCode(201);
    }
}
