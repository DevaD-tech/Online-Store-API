package testcases;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.module.jsv.JsonSchemaValidator;
import routes.Routes;
import utils.ConfigReader;

public class SchemaTests extends BaseClass {

	
	@Test
	public void testProductSchema()
	{
		ConfigReader cg = new ConfigReader();
		int id = cg.getIntProperty("userId");

		given()
				.pathParam("id", id)
				.when()
				.get(Routes.GET_PRODUCT_BY_ID)
				.then()
				.statusCode(200)

			.body(JsonSchemaValidator.matchesJsonSchemaInClasspath("productSchema.json"));
	}
	
	
	@Test
	 public void testCartSchema() {
		ConfigReader cg = new ConfigReader();
		int id = cg.getIntProperty("userId");

		given()
				.pathParam("id", id)
				.when()
				.get(Routes.GET_A_SINGLE_CART)
				.then()
				.statusCode(200)
            	.body(JsonSchemaValidator.matchesJsonSchemaInClasspath("cartSchema.json"));
    }
	
	@Test
	public void testUserSchema()
	{
		ConfigReader cg = new ConfigReader();
		int userId=cg.getIntProperty("userId");
		given()
			.pathParam("id",userId)
		.when()
			.get(Routes.GET_USER_BY_ID)
		.then()
			.body(JsonSchemaValidator.matchesJsonSchemaInClasspath("userSchema.json"));
		
	}
	
	
	
}
