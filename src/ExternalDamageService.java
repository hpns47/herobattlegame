
// типо сторонний сервис для адаптера
public class ExternalDamageService {
    public double calc(double attack, double defense){
        double rawDmg = Math.max(0, attack - defense * 0.6);
        return rawDmg* (0.85 + Math.random()*0.3);
    }
}
