
package tests;

import base.BaseTest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.JsonUtils;

import static io.restassured.RestAssured.given;

public class CreateUserTest extends BaseTest {

    @Test
    public void createUserAPI() {

        Response response = given()
                .header("Content-Type", "application/json")
                .body(JsonUtils.getSamplePayload())
                .when()
                .post("/users")
                .then()
                .extract().response();

        Assert.assertEquals(response.statusCode(), 201);
    }
}
