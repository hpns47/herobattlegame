public class MeleeAttack implements AttackStrategy{
    private Weapon weapon = new Weapon("Sword", new PhysicalDamage());
    private DamageCalculator calculator;

    public MeleeAttack(DamageCalculator calculator) {
        this.calculator = calculator;
    }
    @Override
    public String name() {
        return "Melee Attack";
    }

    @Override
    public void attack(Hero attacker, Hero defender) {
        int baseDamage = weapon.baseDamage(attacker.getAttack());
        int finalDamage = calculator.computeDamage(baseDamage, defender.getDefense());
        defender.takeDamage(finalDamage);
        attacker.notifyEvent(GameEvent.attack(attacker, defender, finalDamage,
                attacker.getName() + " strikes with " + weapon.getName() + " [" + name() + "] for " + finalDamage));
    }
}
