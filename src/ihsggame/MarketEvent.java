package ihsggame;

public abstract class MarketEvent {
    public String name;
    public String description;

    public abstract void apply(GameState state);
}
