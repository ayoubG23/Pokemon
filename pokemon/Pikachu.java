package pokemon;

public class Pikachu implements Pokemon {
    private String name = "Pikachu";
    private int hp = 100;
    private int normalAttackDamage = 10;
    private int specialAttackDamage = 25;
    private Type type = Type.ELECTRIC;

    public String getName() { return name; }
    public int getHp() { return hp; }
    public void setHp(int hp) { this.hp = hp; }
    public int getNormalAttackDamage() { return normalAttackDamage; }
    public int getSpecialAttackDamage() { return specialAttackDamage; }
    public Type getType() { return type; }

    public void normalAttack(Pokemon other) {
        double eff = type.getEffectivenessAgainst(other.getType());
        int damage = (int)(normalAttackDamage * eff);
        other.setHp(Math.max(0, other.getHp() - damage));
        System.out.println(name + " greift " + other.getName() + " an! Effektivität: " + eff);
    }

    public void specialAttack(Pokemon other) {
        double eff = type.getEffectivenessAgainst(other.getType());
        int damage = (int)(specialAttackDamage * eff);
        other.setHp(Math.max(0, other.getHp() - damage));
        System.out.println(name + " macht Spezialangriff gegen " + other.getName() + "! Effektivität: " + eff);
    }
}
