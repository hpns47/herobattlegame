public class HeroFactory {
    private final DamageCalculator calculator;

    public HeroFactory(DamageCalculator calculator) { this.calculator = calculator; }

    public Hero createWarrior(String name) {
        return new Hero.Builder()
                .name(name).clazz("Warrior").hp(140).attack(28).defense(16)
                .strategy(new MeleeAttack(calculator))
                .build();
    }

    public Hero createMage(String name) {
        return new Hero.Builder()
                .name(name).clazz("Mage").hp(100).attack(32).defense(8)
                .strategy(new MagicAttack(calculator))
                .build();
    }

    public Hero createArcher(String name) {
        return new Hero.Builder()
                .name(name).clazz("Archer").hp(110).attack(26).defense(12)
                .strategy(new RangedAttack(calculator))
                .build();
    }
}

