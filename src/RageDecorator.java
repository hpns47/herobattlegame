public class RageDecorator extends AttackStrategyDecorator{

    int bonus;
    public RageDecorator(AttackStrategy wrappedStrategy, int bonus) {
        super(wrappedStrategy);
        this.bonus = bonus;
    }
    @Override
    public String name() {
        return wrappedStrategy.name() + "Rage";
    }

    @Override
    public void attack(Hero attacker, Hero defender) {
        int before = defender.getHp();
        wrappedStrategy.attack(attacker, defender);
        int delta = (before - defender.getHp());
        int extra = Math.max(1, bonus);
        defender.takeDamage(extra);
        attacker.notifyEvent(GameEvent.status(attacker, defender,
                attacker.getName() + " channels rage: +" + extra + " bonus damage (total ~ " + (delta + extra) + ")"));
    }
}
