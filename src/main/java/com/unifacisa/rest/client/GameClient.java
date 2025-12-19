package com.unifacisa.rest.client;

import com.unifacisa.rest.spec.BaseSpec;
import io.restassured.response.Response;

import java.util.List;

import static io.restassured.RestAssured.given;

public class GameClient {

    private final String PATH_MD1 = "/game/play";
    private final String PATH_MD3 = "/game/md3";
    private final String PATH_MD5 = "/game/md5";

    public Response playMD1 (String move, String session){
        return
                given()
                        .spec(BaseSpec.setUp())
                        .cookie("JSESSIONID", session)
                        .queryParam("move", move)
                .when()
                        .post(PATH_MD1)
                ;
    }

    public Response playMD3(List<String> moves, String session){
        return
                given()
                        .spec(BaseSpec.setUp())
                        .cookie("JSESSIONID", session)
                        .body(moves)
                .when()
                        .post(PATH_MD3)
                ;
    }

    public Response playMD5(List<String> moves, String session){
        return
                given()
                        .spec(BaseSpec.setUp())
                        .cookie("JSESSIONID", session)
                        .body(moves)
                .when()
                        .post(PATH_MD5)
                ;
    }
}
