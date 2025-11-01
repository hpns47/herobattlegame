public class RangedAttack implements AttackStrategy {
    private final Weapon weapon = new Weapon("Bow", new PhysicalDamage());
    private final DamageCalculator calculator;

    public RangedAttack(DamageCalculator calculator) { this.calculator = calculator; }

    @Override public String name() { return "Ranged"; }

    @Override
    public void attack(Hero attacker, Hero defender) {
        int base = weapon.baseDamage((int)(attacker.getAttack() * 0.9));
        int dmg = calculator.computeDamage(base, defender.getDefense());
        defender.takeDamage(dmg);
        attacker.notifyEvent(GameEvent.attack(attacker, defender, dmg,
                attacker.getName() + " shoots an arrow [" + name() + "] for " + dmg));
    }
}
