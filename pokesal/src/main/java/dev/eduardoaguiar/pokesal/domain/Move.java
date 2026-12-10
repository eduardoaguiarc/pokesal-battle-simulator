package dev.eduardoaguiar.pokesal.domain;

public class Move {
    private String name;
    private int power;
    private int accuracy;
    private static final int MAX_USE = 5;

    public Move(String name, int power, int accuracy) {
        this.name = name;
        this.power = power;
        this.accuracy = accuracy;
    }

    public String getName() {
        return name;
    }

    public int getPower() {
        return power;
    }

    public int getAccuracy() {
        return accuracy;
    }

    public static int getMaxUse() {
        return MAX_USE;
    }
}
