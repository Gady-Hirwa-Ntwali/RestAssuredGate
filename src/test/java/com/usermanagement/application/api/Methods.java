package com.usermanagement.application.api;

import com.usermanagement.base.BaseTest;
import com.usermanagement.pojo.SimpleUser;
import com.usermanagement.routes.Routes;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import jdk.dynalink.beans.StaticClass;

import static io.restassured.RestAssured.given;
import static io.restassured.config.EncoderConfig.encoderConfig;
import static org.hamcrest.Matchers.equalTo;


public class Methods extends BaseTest {
    public static Response get(String endpoint){
        return given()
                .spec(requestSpec)
                .when()
                .get(endpoint)
                .then()
                .spec(responseSpec)
                .extract().response();
    }

    public static  Response getById(int id, String path){
        return given()
                .spec(requestSpec)
                .pathParam("id", id)
                .when()
                .get(path)
                .then()
                .spec(responseSpec)
                .extract().response();
    }


    public static Response post(Object user, String path){
        return  given()
                .spec(requestSpec)
                .body(user)
                .when()
                .post(path)
                .then()
                .spec(responseSpec)
                .extract().response();
    }

    public static Response update(SimpleUser updateUser, String endPoint, int id){
        return given()
                .spec(requestSpec)
                .pathParam("id", id)
                .body(updateUser)
                .when()
                .put(endPoint)
                .then()
                .spec(responseSpec)
                .extract().response();
    }

    public static Response delete(String path, int id){
        return  given()
                .spec(requestSpec)
                .pathParam("id", id)
                .when()
                .delete(Routes.DELETE_USER)
                .then()
                .spec(responseSpec)
                .extract().response();
    }

    public static Response PostEncondedBody(String endpoint, String username, String email, String role){
        return given()
                .spec(echoRequestSpec)
                .config(RestAssured.config().encoderConfig(encoderConfig().defaultContentCharset("UTF-8")))
                .formParam("username", username)
                .formParam("email",    email)
                .formParam("role",     role)
                .when()
                .post(endpoint)
                .then().extract().response();
    }
}
