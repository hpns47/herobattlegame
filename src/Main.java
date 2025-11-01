//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        DatabaseManager.getInstance();

        DamageCalculator adapter = new ExternalDamageAdapter();
        HeroFactory factory = new HeroFactory(adapter);

        // Создаём героев через Factory + Builder внутри
        Hero warrior = factory.createWarrior("Thorin");
        Hero mage    = factory.createMage("Mira");


        LoadoutAbstractFactory berserker = new BerserkerLoadoutFactory();
        warrior.changeStrategy(berserker.decorate(new MeleeAttack(adapter)));

        LoadoutAbstractFactory assassin = new AssassinLoadoutFactory();
        mage.changeStrategy(assassin.decorate(new MagicAttack(adapter)));

        // Подписчики (Observer)
        GameObserver console = new ConsoleObserver();
        GameObserver db = new DbObserver();
        warrior.addObserver(console); warrior.addObserver(db);
        mage.addObserver(console);    mage.addObserver(db);

        // Facade запускаем дуэль
        BattleFacade battle = new BattleFacade(warrior, mage);

        System.out.println("\nHero Battle Game");
        System.out.println("1) Auto duel (Warrior vs Mage)");
        System.out.println("2) Manual one-hit (change strategies live)");
        System.out.print("Choose: ");
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine().trim();

        if ("2".equals(s)) {
            while (warrior.getHp() > 0 && mage.getHp() > 0) {
                System.out.println("Manual attack: who hits? 1=Warrior, 2=Mage, 0=Exit");
                String who = sc.nextLine().trim();
                if ("0".equals(who)) break;

                Hero atk = "1".equals(who) ? warrior : mage;
                Hero def = atk == warrior ? mage : warrior;

                System.out.println("Change strategy? 1=Melee 2=Ranged 3=Magic 0=No");
                String st = sc.nextLine().trim();
                if ("1".equals(st)) atk.changeStrategy(new MeleeAttack(adapter));
                if ("2".equals(st)) atk.changeStrategy(new RangedAttack(adapter));
                if ("3".equals(st)) atk.changeStrategy(new MagicAttack(adapter));

                atk.attack(def);
                if (def.getHp() == 0) break;
            }
        } else {
            battle.runDuel();
        }

        System.out.println("\nBattle log saved to SQLite: battle.db (table: events)");
        sc.close();

    }
}