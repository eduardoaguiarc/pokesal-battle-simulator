package dev.eduardoaguiar.pokesal.domain;

public enum TerrainEffect {
    HOT_ASPHALT,
    RAIN_PUDDLE,
    CENTRAL_MEDIAN;

    public double getDamageMultiplier(ElementalType type) {
        switch (this) {
            case HOT_ASPHALT:
                return type == ElementalType.FIRE ? 1.15 : 1.0;
            case RAIN_PUDDLE:
                return type == ElementalType.WATER ? 1.1 : 1.0;
            case CENTRAL_MEDIAN:
                return type == ElementalType.GRASS ? 1.05 : 1.0;
            default:
                return 1.0;
        }
    }

    public void applyEndOfTurnEffect(Pokesal pokesal) {

    }
}
