public class ExternalDamageAdapter implements DamageCalculator{
    private final ExternalDamageService externalSystem = new ExternalDamageService();



    @Override
    public int computeDamage(int baseDamage, int defense) {
        return Math.max(0, (int)Math.round(externalSystem.calc(baseDamage, defense)));

    }
}
