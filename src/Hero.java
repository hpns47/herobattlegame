import java.util.*;

public class Hero {
    private final String name;
    private final String clazz;
    private int hp;
    private final int attack;
    private final int defense;

    private final List<GameObserver> observers = new ArrayList<>();
    private AttackStrategy strategy;

    private Hero(Builder b) {
        this.name = b.name;
        this.clazz = b.clazz;
        this.hp = b.hp;
        this.attack = b.attack;
        this.defense = b.defense;
        this.strategy = b.strategy;
    }

    // Builder
    public static class Builder {
        private String name;
        private String clazz = "Unknown";
        private int hp = 100;
        private int attack = 20;
        private int defense = 10;
        private AttackStrategy strategy;

        public Builder name(String n) { this.name = n; return this; }
        public Builder clazz(String c) { this.clazz = c; return this; }
        public Builder hp(int v) { this.hp = v; return this; }
        public Builder attack(int v) { this.attack = v; return this; }
        public Builder defense(int v) { this.defense = v; return this; }
        public Builder strategy(AttackStrategy s) { this.strategy = s; return this; }
        public Hero build() {
            if (name == null) throw new IllegalStateException("name required");
            if (strategy == null) throw new IllegalStateException("strategy required");
            return new Hero(this);
        }
    }

    // zapis
    public void addObserver(GameObserver o) { observers.add(o); }
    public void removeObserver(GameObserver o) { observers.remove(o); }
    public void notifyEvent(GameEvent e) { for (var o : observers) o.onEvent(e); }

    // boi
    public void changeStrategy(AttackStrategy s) {
        this.strategy = s;
        notifyEvent(GameEvent.status(this, this, name + " switches strategy to [" + s.name() + "]"));
    }

    public void attack(Hero target) { strategy.attack(this, target); }

    public void takeDamage(int dmg) {
        dmg = Math.max(0, dmg);
        this.hp = Math.max(0, this.hp - dmg);
        notifyEvent(GameEvent.damage(this, dmg, this.name + " takes " + dmg + " damage (hp=" + hp + ")"));
        if (hp == 0) notifyEvent(GameEvent.death(this, this.name + " has fallen."));
    }


    public String getName() { return name; }
    public String getClazz() { return clazz; }
    public int getHp() { return hp; }
    public int getAttack() { return attack; }
    public int getDefense() { return defense; }
}

