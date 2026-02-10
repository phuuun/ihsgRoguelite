package ihsggame;

public abstract class InsightCard {
    public String name;
    public String explanation;

    public abstract void apply(GameState state);
}
