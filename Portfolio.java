import java.util.HashMap;

public class Portfolio {

    private HashMap<String, Integer> holdings = new HashMap<>();

    public void buyStock(String stockName, int quantity) {

        holdings.put(stockName,
                holdings.getOrDefault(stockName, 0) + quantity);

        System.out.println("Stock purchased successfully.");
    }

    public void sellStock(String stockName, int quantity) {

        if (holdings.containsKey(stockName)) {

            int currentQty = holdings.get(stockName);

            if (currentQty >= quantity) {

                holdings.put(stockName, currentQty - quantity);

                System.out.println("Stock sold successfully.");

            } else {

                System.out.println("Not enough shares.");
            }

        } else {

            System.out.println("Stock not found.");
        }
    }

    public void displayPortfolio() {

        System.out.println("\n===== YOUR PORTFOLIO =====");

        for (String stock : holdings.keySet()) {

            System.out.println(stock + " -> " +
                    holdings.get(stock) + " shares");
        }
    }

    public HashMap<String, Integer> getHoldings() {
        return holdings;
    }
}