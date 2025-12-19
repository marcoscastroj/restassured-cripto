package com.unifacisa.rest.client;

import com.unifacisa.rest.model.RegisterDTO;
import com.unifacisa.rest.spec.BaseSpec;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class RegisterClient {

    private final String PATH_REGISTER = "/auth/register";

    public Response registerUser (RegisterDTO register){
        return
                given()
                        .spec(BaseSpec.setUp())
                        .body(register)
                .when()
                        .post(PATH_REGISTER)
                ;
    }
}
