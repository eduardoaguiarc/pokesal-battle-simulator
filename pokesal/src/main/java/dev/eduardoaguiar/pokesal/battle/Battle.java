package dev.eduardoaguiar.pokesal.battle;

import dev.eduardoaguiar.pokesal.domain.TerrainEffect;
import dev.eduardoaguiar.pokesal.domain.Trainer;

public class Battle {
    private Trainer trainer1;
    private Trainer trainer2;
    private TerrainEffect terrain;

    public Battle(Trainer trainer1, Trainer trainer2, TerrainEffect terrain) {
        this.trainer1 = trainer1;
        this.trainer2 = trainer2;
        this.terrain = terrain;
    }

    public Trainer getTrainer1() {
        return trainer1;
    }

    public Trainer getTrainer2() {
        return trainer2;
    }

    public TerrainEffect getTerrain() {
        return terrain;
    }
}
