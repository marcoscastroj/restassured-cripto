package com.unifacisa.rest.data.factory;

import com.unifacisa.rest.model.RegisterDTO;
import com.unifacisa.rest.utils.Manipulation;
import net.datafaker.Faker;

import java.util.Locale;

public class RegisterDataFactory {

    private static Faker faker = new Faker(new Locale("PT-BR"));

    public static RegisterDTO validRegister(){
        RegisterDTO register = new RegisterDTO();
        register.setUsername(faker.name().firstName());
        register.setPassword(faker.internet().password());
        register.setDisplayName(faker.internet().username());

        return register;
    }

    public static RegisterDTO existentRegister(){
        RegisterDTO register = validRegister();
        register.setUsername(Manipulation.getProp().getProperty("validUser.username"));
        register.setDisplayName(Manipulation.getProp().getProperty("validUser.displayName"));

        return register;
    }
}
