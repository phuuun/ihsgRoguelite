package ihsggame;

public class InflationEvent extends MarketEvent {

    public InflationEvent() {
        name = "Inflation Spike";
        description = "Prices increase, purchasing power drops.";
    }

    @Override
    public void apply(GameState state) {
        state.player.cash -= 500;
        if (state.player.cash < 0) {
            state.player.debt += Math.abs(state.player.cash);
            state.player.cash = 0;
        }
    }
}
