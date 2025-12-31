package testcases;

import io.restassured.http.ContentType;
import io.restassured.mapper.ObjectMapperType;
import org.testng.annotations.Test;
import payloads.Payloads;
import pojo.Auth;
import routes.Routes;
import utils.ConfigReader;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;

public class LoginTest extends BaseClass{

@Test
    public void invalidLogin()
    {

        Auth loginPayload=Payloads.authPayload();
        given()
                .contentType(ContentType.JSON)
                .body(loginPayload)
                .when().post(Routes.LOGIN)
                .then().statusCode(401);


    }


    @Test
    public void validLogin()

    {
        ConfigReader cg = new ConfigReader();
        String userName=cg.getProperty("username");
        String userPassword=cg.getProperty("password");

        Auth login = new Auth(userName,userPassword);

        given()
                .contentType(ContentType.JSON)
                .body(login)
                .when().post(Routes.LOGIN)
                .then().statusCode(201);

    }


}
