package testcases;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payloads.Payloads;
import routes.Routes;
import utils.ConfigReader;

import java.util.List;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.notNullValue;

public class UserTest extends BaseClass {

    ConfigReader cg = new ConfigReader();

    //1) Fetch all the users
    @org.testng.annotations.Test
    public void testGetAllUsers()
    {
        given()
                .when()
                .get(Routes.GET_ALL_USERS)
                .then()
                .statusCode(200)
                .log().body()
                .contentType(ContentType.JSON)
                .body("size()",greaterThan(0));

    }

    //2)  Test to fetch a specific user by ID
    @org.testng.annotations.Test
    public void testGetUserById()
    {

        int userId= cg.getIntProperty("userId");
        given()
                .pathParam("id",userId)
                .when()
                .get(Routes.GET_USER_BY_ID)
                .then()
                .log().body()
                .statusCode(200);
    }


    //3) Test to fetch a limited number of users
    @org.testng.annotations.Test
    public void testGetUsersWithLimit()
    {
        int limit= cg.getIntProperty("Limit");
        given()
                .pathParam("limit",limit)
                .when()
                .get(Routes.GET_USERS_WITH_LIMIT)
                .then()
                .statusCode(200)
                .log().body()
                .body("size()",equalTo(limit));

    }

    //4) Test to fetch users sorted in descending order
    @org.testng.annotations.Test
    void testGetUsersSorted()
    {
        Response response=given()
                .pathParam("order", "desc")
                .when()
                .get(Routes.GET_USERS_SORTED)
                .then()
                .statusCode(200)
                .extract().response();

        List<Integer> userIds=response.jsonPath().getList("id", Integer.class);


    }

    //5) Test to fetch users sorted in ascending order
    @org.testng.annotations.Test
    void testGetUsersSortedAsc()
    {
        Response response=given()
                .pathParam("order", "asc")
                .when()
                .get(Routes.GET_USERS_SORTED)
                .then()
                .statusCode(200)
                .extract().response();

        List<Integer> userIds=response.jsonPath().getList("id", Integer.class);

    }



    //6) Test to create a new user

    @org.testng.annotations.Test
    public void testCreateUser()
    {
        pojo.User newUser= Payloads.userPayload();

        int id=given()
                .contentType(ContentType.JSON)
                .body(newUser)
                .when()
                .post(Routes.CREATE_USER)
                .then()
                .log().body()
                .statusCode(201)
                .body("id", notNullValue())
                .extract().jsonPath().getInt("id");

        System.out.println("Generated UserID=====:"+ id);

    }

    //7) Test to update user

    @org.testng.annotations.Test
    public void testUpdateUser()
    {
        int userId=cg.getIntProperty("userId");

        pojo.User updateUser=Payloads.userPayload();

        given()
                .contentType(ContentType.JSON)
                .pathParam("id", userId)
                .body(updateUser)
                .when()
                .put(Routes.UPDATE_USER)
                .then()
                .log().body()
                .statusCode(200)
                .body("username",equalTo(updateUser.getUsername()));

    }

    //8) delete user

    @org.testng.annotations.Test
    void testDeleteUser()
    {

        int userId=cg.getIntProperty("userId");

        given()
                .pathParam("id", userId)
                .when()
                .delete(Routes.DELETE_USER)
                .then()
                .statusCode(200);
    }





}
