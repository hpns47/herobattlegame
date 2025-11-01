public class BerserkerLoadoutFactory implements LoadoutAbstractFactory {
    @Override
    public AttackStrategy decorate(AttackStrategy base) {
        return new RageDecorator(base, 5);
    }
}

