package com.unifacisa.rest.spec;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.config.LogConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class BaseSpec {

    private BaseSpec() {
    }

    public static RequestSpecification setUp(){
        return new RequestSpecBuilder()
                .setBaseUri("http://127.0.0.1/")
                .setPort(8080)
                .setContentType(ContentType.JSON)
                .setConfig(RestAssuredConfig.config().logConfig(
                        LogConfig.logConfig().enableLoggingOfRequestAndResponseIfValidationFails()))
                .build();
    }
}
