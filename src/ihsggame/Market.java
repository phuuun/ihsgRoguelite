package ihsggame;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Market {
    public List<Stock> stocks = new ArrayList<>();
    public List<MarketEvent> events = new ArrayList<>();
    private Random rng = new Random();

    public void simulateYear(GameState state) {
        // apply volatility
        for (Stock s : stocks) {
            float change = (rng.nextFloat() * 2 - 1) * s.volatility;
            s.price += s.price * change;
            s.priceHistory.add(s.price);
            if (s.price < 1) s.price = 1;
        }

        // random event
        if (!events.isEmpty()) {
            MarketEvent e = events.get(rng.nextInt(events.size()));
            System.out.println("EVENT: " + e.name);
            e.apply(state);
        }
    }
    
    public void reduceVolatility(float factor) {
        for (Stock s : stocks) {
            s.volatility *= factor;
        }
    }
    
    public static Market createDemoMarket() {
        Market m = new Market();
        m.stocks.add(new Stock("TechOne", 100, 0.2f, StockSector.TECH));
        m.stocks.add(new Stock("GreenFuture", 80, 0.15f, StockSector.GREEN));

        m.events.add(new InflationEvent());
        return m;
    }
}
