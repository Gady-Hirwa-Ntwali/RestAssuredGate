package com.usermanagement.testCases;

import com.usermanagement.application.api.UserApi;
import com.usermanagement.base.BaseTest;
import com.usermanagement.routes.Routes;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.MatcherAssert.assertThat;

public class SchemaValidationTest extends BaseTest {

    @Test
    public void testGetUserSchemaValidation() {
        Response response = UserApi.getOneUser(1);
        assertThat(response.getBody().asString(), matchesJsonSchemaInClasspath("schemas/getUserSchema.json"));    }
}
