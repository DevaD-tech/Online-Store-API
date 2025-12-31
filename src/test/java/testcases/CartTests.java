package testcases;
import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.everyItem;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.lessThanOrEqualTo;
import static org.hamcrest.Matchers.notNullValue;
import java.util.List;
import org.testng.ITestContext;
import org.testng.annotations.Test;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payloads.Payloads;
import pojo.Cart;
import routes.Routes;
import utils.ConfigReader;

public class CartTests extends BaseClass{

    @Test
    public void testGetAllCarts() {
        given()
                .when()
                .get(Routes.GET_ALL_CARTS)
                .then()
                .statusCode(200)
                .body("size()", greaterThan(0)); // Validate that the response is not empty
    }

     @Test
    public void testGetUserCart() {
         ConfigReader cg = new ConfigReader();
        int id = cg.getIntProperty("userId");

        given()
                .pathParam("id", id)
                .when()
                .get(Routes.GET_A_SINGLE_CART)
                .then()
                .statusCode(200);
                //.body("id", everyItem(equalTo(id))); // Validate that the response contains the correct user ID
    }


    @Test
    public void testDeleteCart() {
        ConfigReader cg = new ConfigReader();
        int cartId = cg.getIntProperty("cartId");
        given()
                .pathParam("id", cartId)
                .when()
                .delete(Routes.DELETE_CART)
                .then()
                .statusCode(200); // Validate that the response status code is 204 (No Content)
    }

}



