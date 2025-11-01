public class GameEvent {
    public final GameEventType type;
    public final String message;
    public final String actor;
    public final String target;
    public final int value;

    private GameEvent(GameEventType type, String message, String actor, String target, int value) {
        this.type = type; this.message = message; this.actor = actor; this.target = target; this.value = value;
    }

    public static GameEvent attack(Hero a, Hero d, int dmg, String msg) {
        return new GameEvent(GameEventType.ATTACK, msg, a.getName(), d.getName(), dmg);
    }
    public static GameEvent damage(Hero d, int val, String msg) {
        return new GameEvent(GameEventType.DAMAGE, msg, null, d.getName(), val);
    }
    public static GameEvent death(Hero d, String msg) {
        return new GameEvent(GameEventType.DEATH, msg, null, d.getName(), 0);
    }
    public static GameEvent status(Hero a, Hero d, String msg) {
        return new GameEvent(GameEventType.STATUS, msg, a.getName(), d.getName(), 0);
    }

    @Override public String toString() {
        return "[" + type + "] " + message;
    }
}

