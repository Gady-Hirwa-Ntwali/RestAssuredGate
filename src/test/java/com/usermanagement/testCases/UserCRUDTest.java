package com.usermanagement.testCases;

import com.usermanagement.application.api.UserApi;
import com.usermanagement.base.BaseTest;
import com.usermanagement.pojo.SimpleUser;
import com.usermanagement.pojo.SimpleUser;
import com.usermanagement.routes.Routes;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class UserCRUDTest extends BaseTest {

    @Test
    public void testGetAllUsers() {

        Response response = UserApi.getAllUsers();

        assertThat(response.statusCode(), equalTo(200));
        assertThat(response.getTime(), is(lessThan(5000l)));
    }

    @Test
    public void testGetUserById() {

        Response response = UserApi.getOneUser(1);

        assertThat(response.statusCode(), equalTo(200));
        assertThat(response.getTime(), is(lessThan(5000l)));
        assertThat(response.path("id"), equalTo(1));
    }

    @Test
    public void testCreateUser() {
        SimpleUser user = new SimpleUser("John", "Tester", "john@test.com", 30);

        SimpleUser response = UserApi.createUser(user).as(SimpleUser.class);
        assertThat(response.getAge(), equalTo(user.getAge()));
        assertThat(response.getFirstName(), equalTo(user.getFirstName()));
        assertThat(response.getLastName(), equalTo(user.getLastName()));
        assertThat(response.getEmail(), equalTo(user.getEmail()));


    }

    @Test
    public void testUpdateUser() {
        SimpleUser updatedUser = new SimpleUser();
        updatedUser.setFirstName("UpdatedAnifa");

        Response response = UserApi.updateUser(updatedUser, 1);
        assertThat(response.path("firstName"), equalTo("UpdatedAnifa"));
    }

    @Test
    public void testDeleteUser() {
        Response response = UserApi.deleteUser(1);

        assertThat(response.path("isDeleted"), equalTo(true));
    }
}
