
package tests;

import base.BaseTest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class GetUsersTest extends BaseTest {

    @Test
    public void validateUsersAPI() {

        Response response = given()
                .when()
                .get("/users?page=2")
                .then()
                .extract().response();

        Assert.assertEquals(response.statusCode(), 200);
    }
}
