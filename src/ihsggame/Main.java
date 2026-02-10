package ihsggame;

public class Main {
    public static void main(String[] args) {
        GameState state = GameState.createDemoGame();
        YearManager yearManager = new YearManager();

        Stock tech = state.market.stocks.get(0);
        state.player.buyStock(tech, 10);
        System.out.println("Bought 10 TechOne");
        
        InsightCard card = new DiversificationCard();
        card.apply(state);
        System.out.println("Insight used: " + card.name);

        while (!state.gameOver) {
            System.out.println("=== YEAR " + state.year + " ===");
            System.out.println(state.player);
            yearManager.nextYear(state);
        }
        System.out.println(state.gameOverReason);

        
    }
}
