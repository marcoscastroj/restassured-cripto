package com.unifacisa.rest.tests;

import com.unifacisa.rest.client.RegisterClient;
import com.unifacisa.rest.data.factory.RegisterDataFactory;
import com.unifacisa.rest.model.RegisterDTO;
import com.unifacisa.storys.RegisterStory;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.equalTo;

@Epic(RegisterStory.EPIC)
public class RegisterTest {

    private RegisterClient registerClient = new RegisterClient();

    @Test
    @Description(RegisterStory.TS_REGISTER_01)
    public void testSucessRegister(){
        RegisterDTO validRegister = RegisterDataFactory.validRegister();

        registerClient.registerUser(validRegister)
        .then()
                .statusCode(200) // 200 serve mas deveria ser 201.
                .body("message", equalTo("Usuário registrado com sucesso!"))
        ;
    }

    @Test
    @Description(RegisterStory.TS_REGISTER_02)
    public void testExistentRegister(){
        RegisterDTO existent = RegisterDataFactory.existentRegister();

        registerClient.registerUser(existent)
        .then()
                .statusCode(409)
                .body("message", equalTo("Usuário já existe"))
        ;
    }
}
