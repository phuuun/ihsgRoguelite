package ihsggame;
import java.util.ArrayList;
import java.util.List;



public class Stock {
    public String name;
    public float price;
    public float volatility;
    public StockSector sector;
    public List<Float> priceHistory = new ArrayList<>();
    
    public Stock(String name, float price, float volatility, StockSector sector) {
        this.name = name;
        this.price = price;
        this.volatility = volatility;
        this.sector = sector;
        priceHistory.add(price);
    }
}
