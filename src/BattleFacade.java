import java.util.Random;

public class BattleFacade {
    private final Hero a;
    private final Hero b;
    private final Random rng = new Random();

    public BattleFacade(Hero a, Hero b) { this.a = a; this.b = b; }

    public void addObserver(GameObserver obs) {
        a.addObserver(obs); b.addObserver(obs);
    }

    public void runDuel() {
        // смены стратегий по ходу боя
        int turn = 1;
        while (a.getHp() > 0 && b.getHp() > 0 && turn <= 30) {
            Hero attacker = (turn % 2 == 1) ? a : b;
            Hero defender = (attacker == a) ? b : a;

            // 25% шанс сменить стратегию
            if (rng.nextInt(4) == 0) {
                DamageCalculator calc = new ExternalDamageAdapter();
                AttackStrategy newStrat = switch (rng.nextInt(3)) {
                    case 0 -> new MeleeAttack(calc);
                    case 1 -> new RangedAttack(calc);
                    default -> new MagicAttack(calc);
                };
                attacker.changeStrategy(new RageDecorator(newStrat, 3));
            }

            attacker.attack(defender);
            if (defender.getHp() == 0) break;
            turn++;
        }
    }
}

