public class DbObserver implements GameObserver {
    @Override public void onEvent(GameEvent e) {
        DatabaseManager.getInstance().insertEvent(e);
    }
}

