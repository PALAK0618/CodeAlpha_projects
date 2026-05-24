 import java.util.*;

public class StockTradingApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Stock> market = new ArrayList<>();

        market.add(new Stock("TCS","Tata Consultancy",3900));
        market.add(new Stock("INFY","Infosys",1600));
        market.add(new Stock("RELIANCE","Reliance Industries",2800));

        User user = new User("Investor",100000);

        int choice;

        do {

            System.out.println("\n====== STOCK MARKET ======");

            System.out.println("1. Display Market Data");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. View Transactions");
            System.out.println("6. Save Portfolio");
            System.out.println("0. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch(choice) {

                case 1:

                    System.out.println("\nMarket Data");

                    for(Stock s : market) {
                        System.out.println(s);
                    }
                    break;

                case 2:

                    for(int i=0;i<market.size();i++) {
                        System.out.println(i + " : " + market.get(i));
                    }

                    System.out.print("Select Stock Index: ");
                    int buyIndex = sc.nextInt();

                    System.out.print("Quantity: ");
                    int buyQty = sc.nextInt();

                    user.getPortfolio()
                            .buyStock(
                                    market.get(buyIndex),
                                    buyQty
                            );
                    break;

                case 3:

                    for(int i=0;i<market.size();i++) {
                        System.out.println(i + " : " + market.get(i));
                    }

                    System.out.print("Select Stock Index: ");
                    int sellIndex = sc.nextInt();

                    System.out.print("Quantity: ");
                    int sellQty = sc.nextInt();

                    user.getPortfolio()
                            .sellStock(
                                    market.get(sellIndex),
                                    sellQty
                            );
                    break;

                case 4:

                    user.getPortfolio()
                            .displayPortfolio();
                    break;

                case 5:

                    user.getPortfolio()
                            .displayTransactions();
                    break;

                case 6:

                    FileManager.savePortfolio(user);
                    break;

                case 0:

                    System.out.println("Thank You!");
                    break;

                default:

                    System.out.println("Invalid Choice");
            }

        } while(choice != 0);

        sc.close();
    }
}

