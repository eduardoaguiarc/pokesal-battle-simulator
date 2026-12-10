package dev.eduardoaguiar.pokesal.domain;

public class Move {
    private final String name;
    private final int power;
    private final int accuracy;
    private int maxUse;
    private ElementalType type;

    public Move(String name, int power, int accuracy, ElementalType type) {
        this.name = name;
        this.power = power;
        this.accuracy = accuracy;
        this.type = type;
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

    public int getMaxUse() {
        return maxUse;
    }

    public boolean canUseMove() {
        if (maxUse < 5) {
            return true;
        } else {
            return false;
        }
    }

    public void useMove() {
        if (canUseMove()) {
            maxUse--;
        }
    }
}
