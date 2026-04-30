package com.usermanagement.application.api;

import com.usermanagement.pojo.SimpleUser;
import com.usermanagement.routes.Routes;
import io.restassured.response.Response;

public class UserApi {

    public static Response getAllUsers(){
        return Methods.get(Routes.GET_ALL_USERS);
    }

    public static Response getOneUser(int id){
        return Methods.getById(id, Routes.GET_USER_BY_ID);
    }

    public static Response createUser(SimpleUser user){
        return Methods.post(user, Routes.CREATE_USER);
    }

    public static Response updateUser(SimpleUser user, int id){
        return Methods.update(user, Routes.UPDATE_USER, id);
    }

    public static Response deleteUser(int id){
        return Methods.delete(Routes.DELETE_USER, id);
    }


}
