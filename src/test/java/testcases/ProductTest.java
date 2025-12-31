package testcases;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;
import payloads.Payloads;
import pojo.Product;
import routes.Routes;
import utils.ConfigReader;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;


public class ProductTest extends BaseClass {

   @Test
    public void getAllProduct()
    {
            when().get((Routes.GET_ALL_PRODUCTS))
                .then().statusCode(200).log().all();

    }

   @Test
    public void productBasedOnId()

    {
        ConfigReader cg = new ConfigReader();
        int productId= cg.getIntProperty("productId");

        given().pathParams("id",productId)

            .when().get((Routes.GET_PRODUCT_BY_ID))
                .then().log().body();
    }
    @Test
    public void getProductWithLimit()

    {
        given().pathParams("limit",3)
                .when().get((Routes.GET_PRODUCT_WITH_LIMIT))
                .then().statusCode(200)
                .log().all();

    }

@Test
public void getAllCategory()
{
    when().get(Routes.GET_ALL_CATEGORY)
            .then().statusCode(200)
            .log().body();

}
@Test
public void getProductByCategory()

{
    given().pathParams("category","electronics")
            .when().get(Routes.GET_PRODUCT_BY_CATEGORY)
            .then().statusCode(200)
            .body("category",everyItem(equalTo("electronics")));


}

@Test

    public void createProduct()

{

    Product newProduct=Payloads.productPayload();
int id=
    given().contentType(ContentType.JSON)
            .body(newProduct)

            .when().post(Routes.CREATE_PRODUCT)

            .then().statusCode(201)
            .log().body()
            .body("title", equalTo(newProduct.getTitle()))
            .extract().jsonPath().getInt("id");
            System.out.println("id is "+ id);

}
@Test

    public void updateProduct()

{
    ConfigReader cg = new ConfigReader();
    int Id= cg.getIntProperty("productId");

    Product updatedPayload=Payloads.productPayload();

    given()
            .pathParams("id",Id)
            .contentType(ContentType.JSON)
            .body(updatedPayload)

            .when().put(Routes.UPDATE_PRODUCT)
            .then()
            .log().body()
            .body("title",equalTo(updatedPayload.getTitle()));

}

@Test
    public void deleteProduct()

{

    ConfigReader cgR= new ConfigReader();
    int Id= cgR.getIntProperty("productId");
    given()
            .pathParams("id", Id)

            .when().delete(Routes.DELETE_PRODUCT)
            .then().log().body();
}


}
