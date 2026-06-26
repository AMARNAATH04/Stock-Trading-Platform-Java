public class Transaction {

    private String type;
    private String stockName;
    private int quantity;
    private double price;

    public Transaction(String type, String stockName, int quantity, double price) {
        this.type = type;
        this.stockName = stockName;
        this.quantity = quantity;
        this.price = price;
    }

    public void displayTransaction() {
        System.out.println(type + " | " + stockName +
                " | Qty: " + quantity +
                " | Price: ₹" + price);
    }
}