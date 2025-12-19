package com.unifacisa.rest.tests;

import com.unifacisa.rest.client.LoginClient;
import com.unifacisa.rest.data.factory.LoginDataFactory;
import com.unifacisa.rest.model.LoginDTO;
import com.unifacisa.storys.LoginStory;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.equalTo;

@Epic(LoginStory.EPIC)
public class LoginTest {

    private LoginClient loginClient = new LoginClient();

    @Test
    @Description(LoginStory.TS_LOGIN_01)
    public void testLoginSucess(){
        LoginDTO validLogin = LoginDataFactory.validLogin();

        loginClient.loginUser(validLogin)
        .then()
                .statusCode(200)
                .body("message", equalTo("Login realizado com sucesso!"))
        ;
    }

    @Test
    @Description(LoginStory.TS_LOGIN_02)
    public void testInvalidLogin(){
        LoginDTO invalidLogin = LoginDataFactory.invalidLogin();

        loginClient.loginUser(invalidLogin)
        .then()
                .statusCode(401)
                .body("message", equalTo("Usuário/senha incorretos"))
        ;
    }

    @Test
    @Description(LoginStory.TS_LOGIN_03)
    public void testBlankLogin(){
        LoginDTO blankLogin = LoginDataFactory.blankLogin();

        loginClient.loginUser(blankLogin)
        .then()
                .statusCode(400)
                .body("message", equalTo("Dados não podem ser em branco!"))
        ;
    }

    @Test
    @Description(LoginStory.TS_LOGOUT_01)
    public void testLogout(){
        String session = LoginDataFactory.validSession();

        loginClient.logoutUser(session)
        .then()
                .statusCode(200)
                .body("message", equalTo("Logout realizado!"))
        ;
    }
}
