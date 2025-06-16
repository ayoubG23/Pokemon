package pokemon;

public interface Pokemon {
    String getName();
    int getHp();
    void setHp(int hp);

    int getNormalAttackDamage();
    int getSpecialAttackDamage();
    Type getType();

    void normalAttack(Pokemon other);
    void specialAttack(Pokemon other);
}
