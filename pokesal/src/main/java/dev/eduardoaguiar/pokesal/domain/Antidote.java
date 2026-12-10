package dev.eduardoaguiar.pokesal.domain;

public class Antidote extends Item {

    public Antidote() {
        super("Antidote", "Cures a status effect from a Pokesal");
    }

    @Override
    public boolean canUse(Pokesal pokesal) {
        return pokesal != null
                && pokesal.getCurrentHp() > 0
                && pokesal.getStatusEffect() != StatusEffect.NONE;
    }

    @Override
    public void applyEffect(Pokesal pokesal) {
        if (canUse(pokesal)) {
            pokesal.setStatusEffect(StatusEffect.NONE);
        }
    }
}