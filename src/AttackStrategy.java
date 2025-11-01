public interface AttackStrategy {
    String name();
    void attack(Hero attacker, Hero defender);
}
