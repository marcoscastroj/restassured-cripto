package com.unifacisa.rest.data.factory;

import java.util.List;
import java.util.Random;

public class MovesDataFactory {

    public static List<String> md3Moves() {
        return List.of("pedra", "papel", "tesoura");
    }

    public static List<String> md5Moves() {
        return List.of("pedra", "pedra", "papel", "tesoura", "tesoura");
    }

    public static List<String> invalidMoves() {
        return List.of("banana", "carro", "123");
    }

    public static String randomMove() {
        List<String> MOVES = List.of("pedra", "papel", "tesoura");
        Random random = new Random();
        return MOVES.get(random.nextInt(MOVES.size()));
    }
}
