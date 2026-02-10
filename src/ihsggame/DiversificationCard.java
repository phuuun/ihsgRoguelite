package ihsggame;

public class DiversificationCard extends InsightCard {

    public DiversificationCard() {
        name = "Diversification";
        explanation = "Reduce market loss this year";
    }

    @Override
    public void apply(GameState state) {
        state.market.reduceVolatility(0.5f);
    }
}
