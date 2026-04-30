package com.usermanagement.application.api;

import com.usermanagement.base.BaseTest;
import com.usermanagement.pojo.SimpleUser;
import com.usermanagement.routes.Routes;
import io.restassured.response.Response;
import jdk.dynalink.beans.StaticClass;

import static io.restassured.RestAssured.given;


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


    public static Response post(SimpleUser user, String path){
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
}
