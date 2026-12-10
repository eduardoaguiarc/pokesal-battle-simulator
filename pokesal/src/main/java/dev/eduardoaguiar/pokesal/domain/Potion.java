package dev.eduardoaguiar.pokesal.domain;

public class Potion extends Item {

    public Potion() {
        super("Potion", "Restores 20 HP");
    }

    @Override
    public boolean canUse(Pokesal pokesal) {
        return pokesal.getCurrentHp() > 0 && pokesal.getCurrentHp() < pokesal.getMaxHp();
    }

    @Override
    public void applyEffect(Pokesal pokesal) {
        pokesal.heal(20);
    }

}
