package com.unifacisa.rest.client;

import com.unifacisa.rest.model.LoginDTO;
import com.unifacisa.rest.spec.BaseSpec;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class LoginClient {

    private final String PATH_LOGIN = "/auth/login";
    private final String PATH_LOGOUT = "/auth/logout";

    public Response loginUser(LoginDTO login){
        return
                given()
                        .spec(BaseSpec.setUp())
                        .body(login)
                .when()
                        .post(PATH_LOGIN)
                ;
    }

    public Response logoutUser(String session){
        return
                given()
                        .spec(BaseSpec.setUp())
                        .cookie("JSESSIONID", session)
                .when()
                        .post(PATH_LOGOUT)
                ;
    }
}
