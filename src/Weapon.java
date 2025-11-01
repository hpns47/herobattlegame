public class Weapon {
    private final String name;
    private final DamageMultiplier damageType;
    public Weapon(String name, DamageMultiplier damageType) {
        this.name = name;
        this.damageType = damageType;
    }
    public String getName() {
        return name;
    }

    public int baseDamage(int base) {
        return damageType.amplify(base);
    }
}
