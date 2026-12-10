package dev.eduardoaguiar.pokesal.domain;

public class SuperPotion extends Item {

    public SuperPotion() {
        super("Super Potion", "Restores 50 HP");
    }

    @Override
    public boolean canUse(Pokesal pokesal) {
        return pokesal.getCurrentHp() > 0 && pokesal.getCurrentHp() < pokesal.getMaxHp();
    }

    @Override
    public void applyEffect(Pokesal pokesal) {
        pokesal.heal(50);
    }

}
