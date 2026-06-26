import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Stock> marketStocks = new ArrayList<>();

        marketStocks.add(new Stock("TCS", 3500));
        marketStocks.add(new Stock("Infosys", 1450));
        marketStocks.add(new Stock("Wipro", 520));
        marketStocks.add(new Stock("HDFC", 1680));

        User user = new User("Amarnaath");

        int choice;

        do {

            System.out.println("\n===== STOCK TRADING PLATFORM =====");

            System.out.println("1. View Market");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Save Portfolio");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.println("\n===== MARKET STOCKS =====");

                    for (Stock stock : marketStocks) {

                        System.out.println(stock.getStockName()
                                + " - Rs." + stock.getPrice());
                    }

                    break;

                case 2:

                    System.out.print("Enter stock name: ");
                    String buyStock = sc.next();

                    System.out.print("Enter quantity: ");
                    int buyQty = sc.nextInt();

                    user.getPortfolio()
                            .buyStock(buyStock, buyQty);

                    break;

                case 3:

                    System.out.print("Enter stock name: ");
                    String sellStock = sc.next();

                    System.out.print("Enter quantity: ");
                    int sellQty = sc.nextInt();

                    user.getPortfolio()
                            .sellStock(sellStock, sellQty);

                    break;

                case 4:

                    user.getPortfolio()
                            .displayPortfolio();

                    break;

                case 5:

                    FileManager.savePortfolio(
                            user.getPortfolio());

                    break;

                case 6:

                    System.out.println("Thank You!");

                    break;

                default:

                    System.out.println("Invalid Choice");
            }

        } while (choice != 6);

        sc.close();
    }
}