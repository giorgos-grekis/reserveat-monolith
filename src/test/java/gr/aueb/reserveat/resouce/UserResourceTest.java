package gr.aueb.reserveat.resouce;

import gr.aueb.reserveat.IntegrationBase;
import static io.restassured.RestAssured.given;
import gr.aueb.resreveat.representation.UserRepresentation;
import io.quarkus.test.junit.QuarkusTest;
import io.restassured.http.ContentType;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

@QuarkusTest
public class UserResourceTest extends IntegrationBase {

    //  GetAllUsers => Success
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

    //  GetAllUsers => HTTP 401 Unauthorized
    @Test
    public void testGetAllUsersUnauthorized401() {
        given()
                .when()
                .get("/users")
                .then()
                .statusCode(401)
                .body(Matchers.equalTo("HTTP 401 Unauthorized"));

    }

    // GetAllUsers =>  Access denied
    @Test
    public void testGetAllUsersAccessDenied() {
        given()
                .header("X-Username", "")
                .header("X-Password", "")
                .when()
                .get("/users")
                .then()
                .statusCode(403)
                .body(Matchers.equalTo("Access denied"));
    }

    //  GetUserByUsername => Success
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

    //  GetUserByUsername => HTTP 401 Unauthorized
    @Test
    public void testGetUserByUsernameUnauthorized401() {
        given()
                .when()
                .get("/users/thanos23")
                .then()
                .statusCode(401)
                .body(Matchers.equalTo("HTTP 401 Unauthorized"));
    }

    //  GetUserByUsername => Access denied
    @Test
    public void testGetUserByUsernameAccessDenied() {
        given()
                .header("X-Username", "")
                .header("X-Password", "")
                .when()
                .get("/users/thanos23")
                .then()
                .statusCode(403)
                .body(Matchers.equalTo("Access denied"));
    }

    //  GetUserByUsername => Not Found
    @Test
    public void testGetUserByUsernameNotFound() {
        given()
                .header("X-Username", "wrongUsername")
                .header("X-Password", "wrongUserPassword")
                .when()
                .get("/users/wrongUsername")
                .then()
                .statusCode(404);
    }

    // Create owner => Success
    @Test
    public void testCreateAdminUserSuccess() {
        String request = """
            {
                "username": "new_owner",
                "password": "securePass123",
                "firstName": "John",
                "lastName": "Doe",
                "email": "johndoe@example.com",
                "userType": "owner"
            }
            """;

        given()
                .contentType(ContentType.JSON)
                .body(request)
                .when()
                .post("/users/admin")
                .then()
                .statusCode(201);
    }

    // Create floor manager => Success
    @Test
    public void testCreateFloorManagerUserSuccess() {
        String request = """
            {
                "username": "new_floor_manager",
                "password": "securePass452",
                "firstName": "Anna",
                "lastName": "Lee",
                "email": "annalee@example.com",
                "userType": "floor_manager"
            }
            """;

        given()
                .contentType(ContentType.JSON)
                .body(request)
                .when()
                .post("/users/admin")
                .then()
                .statusCode(201);
    }

    // Create floor manager of owner => Failure
    @Test
    public void testCreateFloorManagerUserOrOwnerFailure() {
        String request = """
            {
                "username": "new_floor_manager",
                "password": "securePass452",
                "firstName": "Anna",
                "lastName": "Lee",
                "email": "annalee@example.com",
                "userType": "customer"
            }
            """;

        given()
                .contentType(ContentType.JSON)
                .body(request)
                .when()
                .post("/users/admin")
                .then()
                .statusCode(400)
                .body(Matchers.equalTo("Invalid user_type. Must be 'owner' or 'floor_manager'."));
    }

    // Create customer => Success
    @Test
    public void testCreateCustomerUserSuccess() {
        String request = """
            {
                "username": "new_customer",
                "password": "securePass452",
                "firstName": "customer",
                "lastName": "customer",
                "email": "customer@customer.com",
                "userType": "customer",
                "phoneNumber": "+306912345678"
            }
            """;

        given()
                .contentType(ContentType.JSON)
                .body(request)
                .when()
                .post("/users/customer")
                .then()
                .statusCode(201);
    }


    // wrong role_type
    @Test
    public void testCreateCustomerUser_invalidUserType_returnsBadRequest() {

        String request = """
            {
                          "username": "new_customer",
                           "password": "securePass452",
                           "firstName": "customer",
                           "lastName": "customer",
                           "email": "customer@customer.com",
                           "userType": "admin",
                           "phoneNumber": "+306912345678"
            }
            """;


        given()
                .contentType(ContentType.JSON)
                .body(request)
                .when()
                .post("/users/customer")
                .then()
                .statusCode(400)
                .body(Matchers.equalTo("Invalid user_type. Must be customer."));
    }
}
