package com.usermanagement.testCases;

import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

import com.usermanagement.application.api.UserApi;
import com.usermanagement.base.BaseTest;
import com.usermanagement.pojo.*; // Import your POJOs
import org.testng.annotations.Test;

public class NestedUserTest extends BaseTest {

    @Test
    public void createNestedUserTest(){

        Address address = new Address("123 Main St", "New York");
        Company company = new Company("Tech Solutions", "IT");
        NestedUser payload = new NestedUser("John", "Doe", address, company);

        NestedUser responseUser = UserApi.createUser(payload).as(NestedUser.class);

        assertThat(responseUser.getFirstName(), equalTo("John"));
        assertThat(responseUser.getAddress().getCountry(), equalTo("New York"));
        assertThat(responseUser.getCompany().getName(), equalTo("Tech Solutions"));
    }
}