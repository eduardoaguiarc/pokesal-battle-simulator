package dev.eduardoaguiar.pokesal.domain;

public class Trainer {
    private String name;
    private Pokesal pokesal;
    private Backpack backpack;

    public Trainer(String name, Pokesal pokesal, Backpack backpack) {
        this.name = name;
        this.pokesal = pokesal;
        this.backpack = backpack;
    }

    public String getName() {
        return name;
    }

    public Pokesal getPokesal() {
        return pokesal;
    }

    public Backpack getBackpack() {
        return backpack;
    }

    public void useItem(Item item) {
        if (item.canUse(pokesal)) {
            item.applyEffect(pokesal);
            backpack.removeItem(item);
        }
    }
}
