public class MagicAttack implements AttackStrategy {
    private final Weapon focus = new Weapon("Staff", new MagicalDamage());
    private final DamageCalculator calculator;

    public MagicAttack(DamageCalculator calculator) { this.calculator = calculator; }

    @Override public String name() { return "Magic"; }

    @Override
    public void attack(Hero attacker, Hero defender) {
        int base = focus.baseDamage((int)(attacker.getAttack() * 1.1));
        int dmg = calculator.computeDamage(base, (int)(defender.getDefense() * 0.7)); // магия игнорит часть защиты
        defender.takeDamage(dmg);
        attacker.notifyEvent(GameEvent.attack(attacker, defender, dmg,
                attacker.getName() + " casts a spell [" + name() + "] for " + dmg));
    }
}
