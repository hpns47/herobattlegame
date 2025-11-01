public class AssassinLoadoutFactory implements LoadoutAbstractFactory {
    @Override
    public AttackStrategy decorate(AttackStrategy base) {
        return new RageDecorator(base, 4);
    }
}
