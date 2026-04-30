package com.usermanagement.testCases;

import com.usermanagement.application.api.UserApi;
import com.usermanagement.base.BaseTest;
import com.usermanagement.routes.Routes;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.config.EncoderConfig.encoderConfig;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class FormUrlEncodingTest extends BaseTest {

    @Test
    public void testFormUrlEncoding() {

        Response response = UserApi.PostEncondedBody("hirwa", "example@gmail.com", "blessed");

        assertThat(response.path("form.username"), equalTo("hirwa"));
        assertThat(response.path("form.email"), equalTo("example@gmail.com"));
        assertThat(response.path("form.role"), equalTo("blessed"));



    }
}
