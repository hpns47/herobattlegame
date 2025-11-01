public class AttackStrategyDecorator implements AttackStrategy{

    protected AttackStrategy wrappedStrategy;

    public AttackStrategyDecorator(AttackStrategy wrappedStrategy) {
        this.wrappedStrategy = wrappedStrategy;
    }

    @Override
    public String name() {
        return wrappedStrategy.name();
    }

    @Override
    public void attack(Hero attacker, Hero defender) {
        wrappedStrategy.attack(attacker, defender);
    }
}
