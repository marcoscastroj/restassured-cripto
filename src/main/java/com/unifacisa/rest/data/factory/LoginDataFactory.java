package com.unifacisa.rest.data.factory;

import com.unifacisa.rest.model.LoginDTO;
import com.unifacisa.rest.spec.BaseSpec;
import com.unifacisa.rest.utils.Manipulation;

import static io.restassured.RestAssured.given;

public class LoginDataFactory {

    public static LoginDTO validLogin(){
        LoginDTO login = new LoginDTO();
        login.setUsername(Manipulation.getProp().getProperty("validUser.username"));
        login.setPassword(Manipulation.getProp().getProperty("validUser.password"));

        return login;
    }

    public static LoginDTO invalidLogin(){
        LoginDTO login = validLogin();
        login.setUsername("emilys123");
        login.setPassword("senhainvalida");

        return login;
    }

    public static LoginDTO blankLogin(){
        LoginDTO login = validLogin();
        login.setUsername("");
        login.setPassword("");

        return login;
    }

    public static String validSession(){
        return
                given()
                        .spec(BaseSpec.setUp())
                        .body(validLogin())
                .when()
                        .post("/auth/login")
                .then()
                        .extract()
                        .cookie("JSESSIONID")
                ;
    }

}
