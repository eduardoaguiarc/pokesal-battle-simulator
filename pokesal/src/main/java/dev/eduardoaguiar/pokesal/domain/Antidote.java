package dev.eduardoaguiar.pokesal.domain;

public class Antidote extends Item {

    public Antidote(String name, String description) {
        super(name, description);
    }

    @Override
    public boolean canUse(Pokesal pokesal) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'canUse'");
    }

    @Override
    public void applyEffect(Pokesal pokesal) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'applyEffect'");
    }

}
