package com.usermanagement.testCases;

import com.usermanagement.application.api.UserApi;
import com.usermanagement.base.BaseTest;
import com.usermanagement.pojo.SimpleUser;
import com.usermanagement.routes.Routes;
import io.restassured.response.Response;
import org.apache.http.client.protocol.ResponseContentEncoding;
import org.testng.annotations.Test;

import java.util.HashMap;

import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class PayloadVariantsTest extends BaseTest {
    @Test
    public void testCreateUserWithHashMap() {
        HashMap<String, Object> body = new HashMap<>();
        body.put("firstName", "aik");
        body.put("lastName",  "jess");
        body.put("email",     "aik@jess.com");
        body.put("age",       25);

        Response response = UserApi.createUser(body);
        assertThat(response.path("firstName"), equalTo("aik"));
        assertThat(response.path("lastName"), equalTo("jess"));
        assertThat(response.path("email"), equalTo("aik@jess.com"));
        assertThat(response.path("age"), equalTo(25));
    }

    @Test
    public void testCreateUserWithRawJson() {
        String rawJson = "{"
                + "\"firstName\": \"kendrick\","
                + "\"lastName\": \"lamar\","
                + "\"email\": \"keny@lamar.com\","
                + "\"age\": 28"
                + "}";
        Response response = UserApi.createUser(rawJson);
        assertThat(response.path("firstName"), equalTo("kendrick"));
        assertThat(response.path("lastName"), equalTo("lamar"));
        assertThat(response.path("email"), equalTo("keny@lamar.com"));
        assertThat(response.path("age"), equalTo(28));

    }

    @Test
    public void testCreateUserWithPOJO() {
        SimpleUser user = new SimpleUser("John", "Tester", "john@test.com", 30);

        SimpleUser response = UserApi.createUser(user).as(SimpleUser.class);
        assertThat(response.getAge(), equalTo(user.getAge()));
        assertThat(response.getFirstName(), equalTo(user.getFirstName()));
        assertThat(response.getLastName(), equalTo(user.getLastName()));
        assertThat(response.getEmail(), equalTo(user.getEmail()));
    }
}
