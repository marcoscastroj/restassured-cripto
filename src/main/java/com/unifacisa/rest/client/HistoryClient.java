package com.unifacisa.rest.client;

import com.unifacisa.rest.spec.BaseSpec;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class HistoryClient {

    private final String PATH_HISTORY = "/history";

    public Response listHistory(String session){
        return
                given()
                        .spec(BaseSpec.setUp())
                        .cookie("JSESSIONID", session)
                .when()
                        .get(PATH_HISTORY)
                ;
    }
}
