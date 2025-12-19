package com.unifacisa.rest.tests;

import com.unifacisa.rest.client.GameClient;
import com.unifacisa.rest.data.factory.LoginDataFactory;
import com.unifacisa.rest.data.factory.MovesDataFactory;
import com.unifacisa.storys.GameStory;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.hamcrest.Matchers.notNullValue;

@Epic(GameStory.EPIC)
public class GameTest {

    private GameClient gameClient = new GameClient();
    private static String session;

    @BeforeAll
    public static void setUP(){
        session = LoginDataFactory.validSession();
    }


    @Test
    @Description(GameStory.TS_GAME_01)
    public void testMD1Sucess(){
        String move = MovesDataFactory.randomMove();

        gameClient.playMD1(move, session)
        .then()
                .statusCode(200)
                .body("result", notNullValue())
        ;
    }

    @Test
    @Description(GameStory.TS_GAME_02)
    public void testMD1InvalidSession(){
        String move = MovesDataFactory.randomMove();
        String invalidSession = "abcde";

        gameClient.playMD1(move, invalidSession)
                .then()
                .statusCode(401)
        ;
    }

    @Test
    @Description(GameStory.TS_GAME_03)
    public void testMD1NoSession(){
        String move = MovesDataFactory.randomMove();
        String invalidSession = "";

        gameClient.playMD1(move, invalidSession)
                .then()
                .statusCode(401)
        ;
    }

    @Test
    @Description(GameStory.TS_GAME_04)
    public void testMD3Sucess(){
        List<String> moves = MovesDataFactory.md3Moves();

        gameClient.playMD3(moves, session)
                .then()
                .statusCode(200)
                .body("result", notNullValue())
                ;
    }

    @Test
    @Description(GameStory.TS_GAME_05)
    public void testMD3InvalidMove(){
        List<String> moves = MovesDataFactory.invalidMoves();

        gameClient.playMD3(moves, session)
                .then()
                .statusCode(400) // retornou 403? não tem tratamento pro erro
        ;
    }

    @Test
    @Description(GameStory.TS_GAME_06)
    public void testMD5Sucess(){
        List<String> moves = MovesDataFactory.md5Moves();

        gameClient.playMD5(moves, session)
                .then()
                .statusCode(200)
                .body("result", notNullValue())
        ;
    }
}
