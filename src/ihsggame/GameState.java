package ihsggame;

public class GameState {
    public int year;
    public int maxYear;

    public Player player;
    public Market market;

    public boolean gameOver = false;
    public String gameOverReason = "";

    public static GameState createDemoGame() {
        GameState state = new GameState();
        state.year = 1;
        state.maxYear = 5;

        state.player = Player.createDemoPlayer();
        state.market = Market.createDemoMarket();

        return state;
    }
}
