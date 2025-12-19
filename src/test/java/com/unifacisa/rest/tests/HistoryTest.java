package com.unifacisa.rest.tests;

import com.unifacisa.rest.client.HistoryClient;
import com.unifacisa.rest.data.factory.LoginDataFactory;
import com.unifacisa.storys.HistoryStory;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.empty;
import static org.hamcrest.Matchers.not;

@Epic(HistoryStory.EPIC)
public class HistoryTest {

    private HistoryClient historyClient = new HistoryClient();

    @Test
    @Description(HistoryStory.TS_HISTORY_01)
    public void testHistorySucess(){
        String session = LoginDataFactory.validSession();

        historyClient.listHistory(session)
        .then()
                .statusCode(200)
        ;
    }

    @Test
    @Description(HistoryStory.TS_HISTORY_02)
    public void testHistoryRecorded(){
        String session = LoginDataFactory.validSession();

        historyClient.listHistory(session)
                .then()
                .statusCode(200)
                .body("$", not(empty()));
        ;
    }
}
