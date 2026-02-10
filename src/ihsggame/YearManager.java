package ihsggame;

public class YearManager {

    public void nextYear(GameState state) {

        // 1. Simulate market
        state.market.simulateYear(state);

        // 2. Apply life cost
        applyLifeCost(state);

        // 3. Check lose condition
        if (checkLose(state)) return;

        // 4. Check win condition
        if (checkWin(state)) return;

        // 5. Go to next year
        state.year++;
    }

    private void applyLifeCost(GameState state) {
        float cost = 2000 * state.year;
        state.player.cash -= cost;

        if (state.player.cash < 0) {
            state.player.debt += Math.abs(state.player.cash);
            state.player.cash = 0;
        }
    }

    private boolean checkLose(GameState state) {
        if (state.player.debt > 8000) {
            state.gameOver = true;
            state.gameOverReason =
                "Game Over: Financial collapse due to poor planning";
            return true;
        }
        return false;
    }

    private boolean checkWin(GameState state) {
        if (state.year >= state.maxYear && state.player.debt == 0) {
            state.gameOver = true;
            state.gameOverReason =
                "Success: Long-term financial planning achieved";
            return true;
        }
        return false;
    }
}
