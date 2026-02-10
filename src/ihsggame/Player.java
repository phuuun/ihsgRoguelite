package ihsggame;

public class Player {
    public float cash;
    public float debt;
    public Portfolio portfolio;

    public static Player createDemoPlayer() {
        Player p = new Player();
        p.cash = 10000;
        p.debt = 0;
        p.portfolio = new Portfolio();
        return p;
    }

    public boolean buyStock(Stock s, int qty) {
        float cost = s.price * qty;
        if (cash >= cost) {
            cash -= cost;
            portfolio.buy(s, qty);
            return true;
        }
        return false;
    }

    public boolean sellStock(Stock s, int qty) {
        if (portfolio.hasStock(s, qty)) {
            portfolio.sell(s, qty);
            cash += s.price * qty;
            return true;
        }
        return false;
    }
    
    public String toString() {
        return "Cash: " + cash + " | Debt: " + debt +
               " | Portfolio Value: " + portfolio.getTotalValue();
    }
}
