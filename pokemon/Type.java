package pokemon;

public enum Type {
    FIRE,
    WATER,
    GRASS,
    ELECTRIC;

    public double getEffectivenessAgainst(Type other) {
        switch (this) {
            case FIRE:
                if (other == GRASS) return 2.0;
                if (other == WATER) return 0.5;
                break;
            case WATER:
                if (other == FIRE) return 2.0;
                if (other == GRASS) return 0.5;
                break;
            case GRASS:
                if (other == WATER) return 2.0;
                if (other == FIRE) return 0.5;
                break;
            case ELECTRIC:
                if (other == WATER) return 2.0;
                if (other == GRASS) return 0.5;
                break;
        }
        return 1.0;
    }
}
