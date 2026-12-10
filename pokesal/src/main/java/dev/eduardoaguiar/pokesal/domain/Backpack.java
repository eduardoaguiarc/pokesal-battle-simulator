package dev.eduardoaguiar.pokesal.domain;

import java.util.ArrayList;
import java.util.List;

public class Backpack {
    private static final int MAX_CAPACITY = 3;
    private List<Item> items;

    public Backpack() {
        this.items = new ArrayList<>();
    }

    public boolean addItem(Item item) {
        if (items.size() < MAX_CAPACITY) {
            items.add(item);
            return true;
        }
        return false;
    }

    public boolean removeItem(Item item) {
        return items.remove(item);
    }
}
