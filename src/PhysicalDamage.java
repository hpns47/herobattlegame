public class PhysicalDamage implements DamageMultiplier{
    @Override
    public int amplify(int baseAttack) {
        return (int)(baseAttack * 1.0);
    }
}
