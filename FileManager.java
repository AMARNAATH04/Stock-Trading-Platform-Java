import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;

public class FileManager {

    public static void savePortfolio(Portfolio portfolio) {

        try {

            FileWriter writer = new FileWriter("portfolio.txt");

            HashMap<String, Integer> holdings =
                    portfolio.getHoldings();

            for (String stock : holdings.keySet()) {

                writer.write(stock + "," +
                        holdings.get(stock) + "\n");
            }

            writer.close();

            System.out.println("Portfolio saved successfully.");

        } catch (IOException e) {

            System.out.println("Error saving portfolio.");
        }
    }
}