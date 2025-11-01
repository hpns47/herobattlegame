public class ConsoleObserver implements GameObserver {
    @Override
    public void onEvent(GameEvent e)
    { System.out.println(e.toString()); }
}
