package dev.eduardoaguiar.pokesal.domain;

import java.util.List;

public class Pokesal {
    private String name;
    private int maxHp;
    private int currentHp;
    private int attack;
    private int defense;
    private int speed;
    private ElementalType type;
    private List<Move> moves;
    private StatusEffect statusEffect;

    public Pokesal(String name, int maxHp, int currentHp, int attack, int defense, int speed, ElementalType type,
            List<Move> moves, StatusEffect statusEffect) {
        this.name = name;
        this.maxHp = maxHp;
        this.currentHp = currentHp;
        this.attack = attack;
        this.defense = defense;
        this.speed = speed;
        this.type = type;
        this.moves = moves;
        this.statusEffect = statusEffect;
    }

    public String getName() {
        return name;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public int getCurrentHp() {
        return currentHp;
    }

    public int getAttack() {
        return attack;
    }

    public int getDefense() {
        return defense;
    }

    public int getSpeed() {
        return speed;
    }

    public ElementalType getType() {
        return type;
    }

    public List<Move> getMoves() {
        return moves;
    }

    public StatusEffect getStatusEffect() {
        return statusEffect;
    }

    public void setStatusEffect(StatusEffect statusEffect) {
        this.statusEffect = statusEffect;
    }

    public void heal(int amount) {

    }
}
