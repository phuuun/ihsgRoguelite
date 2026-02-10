package ihsggame;

import java.util.HashMap;
import java.util.Map;

public class Portfolio {
    private Map<Stock, Integer> holdings = new HashMap<>();

    public void buy(Stock s, int qty) {
        holdings.put(s, holdings.getOrDefault(s, 0) + qty);
    }

    public boolean hasStock(Stock s, int qty) {
        return holdings.getOrDefault(s, 0) >= qty;
    }

    public void sell(Stock s, int qty) {
        int current = holdings.get(s);
        if (current == qty) {
            holdings.remove(s);
        } else {
            holdings.put(s, current - qty);
        }
    }

    public float getTotalValue() {
        float total = 0;
        for (Map.Entry<Stock, Integer> e : holdings.entrySet()) {
            total += e.getKey().price * e.getValue();
        }
        return total;
    }
}
