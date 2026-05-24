import java.util.*;
public class Portfolio {
    private double cashBalance;
    private HashMap<String,Integer> holdings;
    private ArrayList<Transaction> transactions;

    public Portfolio(double initialBalance) {

        cashBalance = initialBalance;
        holdings = new HashMap<>();
        transactions = new ArrayList<>();
    }

    public double getCashBalance() {
        return cashBalance;
    }

    public void buyStock(Stock stock, int quantity) {

        double totalCost = stock.getPrice() * quantity;

        if(totalCost > cashBalance) {
            System.out.println("Insufficient Balance!");
            return;
        }

        cashBalance -= totalCost;

        holdings.put(
                stock.getSymbol(),
                holdings.getOrDefault(stock.getSymbol(),0) + quantity
        );

        transactions.add(
                new Transaction(
                        stock.getSymbol(),
                        quantity,
                        stock.getPrice(),
                        "BUY"
                )
        );

        System.out.println("Purchase Successful.");
    }

    public void sellStock(Stock stock, int quantity) {

        int owned = holdings.getOrDefault(stock.getSymbol(),0);

        if(quantity > owned) {
            System.out.println("Not enough shares.");
            return;
        }

        cashBalance += stock.getPrice() * quantity;

        holdings.put(stock.getSymbol(), owned - quantity);

        transactions.add(
                new Transaction(
                        stock.getSymbol(),
                        quantity,
                        stock.getPrice(),
                        "SELL"
                )
        );

        System.out.println("Sale Successful.");
    }

    public void displayPortfolio() {

        System.out.println("\n------ PORTFOLIO ------");

        for(String stock : holdings.keySet()) {
            System.out.println(stock +
                    " -> " +
                    holdings.get(stock) +
                    " shares");
        }

        System.out.println("Cash Balance: ₹" + cashBalance);
    }

    public void displayTransactions() {

        System.out.println("\n------ TRANSACTION HISTORY ------");

        for(Transaction t : transactions) {
            System.out.println(t);
        }
    }
}
    

