package com.tradesphere;

import java.util.Scanner;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Transaction> transactions = new ArrayList<Transaction>();
        ArrayList<String> watchlist = new ArrayList<String>();

        System.out.println("========== WELCOME TO TRADESPHERE ==========");
        System.out.println("Stock Trading Platform");
        System.out.println("Project Status: Completed");

        // Creating Stock 1
        Stock stock1 = new Stock();
        stock1.stockName = "TCS";
        stock1.stockPrice = 3500;
        stock1.quantity = 100;
        stock1.previousPrice = 3400;

        // Creating Stock 2
        Stock stock2 = new Stock();
        stock2.stockName = "Infosys";
        stock2.stockPrice = 1800;
        stock2.quantity = 150;
        stock2.previousPrice = 1750;

        // Creating Stock 3
        Stock stock3 = new Stock();
        stock3.stockName = "Wipro";
        stock3.stockPrice = 550;
        stock3.quantity = 200;
        stock3.previousPrice = 570;

        User user = new User("Bharathi", 100000);

        double totalPurchase = 0;
        double totalSales = 0;

        int tcsOwned = 0;
        int infosysOwned = 0;
        int wiproOwned = 0;

        while (true) {

            System.out.println("\n========== TRADESPHERE MENU ==========");
            System.out.println("1. View All Stocks");
            System.out.println("2. Search Stock");
            System.out.println("3. Exit");
            System.out.println("4. Buy Stocks");
            System.out.println("5. Sell Stocks");
            System.out.println("6. View Portfolio");
            System.out.println("7. Transaction History");
            System.out.println("8. Add to Watchlist");
            System.out.println("9. View Watchlist");
            System.out.println("10. Remove from Watchlist");
            System.out.println("11. Stock Price Comparison");
            System.out.println("12. Sort Stocks by Price");

            System.out.println("Enter your choice:");
            int choice = sc.nextInt();

            // OPTION 1: VIEW ALL STOCKS
            if (choice == 1) {

                System.out.println("\n========== STOCK MARKET ==========");

                System.out.println("Stock Name: " + stock1.stockName);
                System.out.println("Stock Price: " + stock1.stockPrice);
                System.out.println("Price Change: " + (stock1.stockPrice - stock1.previousPrice));

                if (stock1.stockPrice > stock1.previousPrice) {
                    System.out.println("Status: Price Increased");
                } else {
                    System.out.println("Status: Price Decreased");
                }

                System.out.println("Available Quantity: " + stock1.quantity);

                System.out.println("----------------------");

                System.out.println("Stock Name: " + stock2.stockName);
                System.out.println("Stock Price: " + stock2.stockPrice);
                System.out.println("Price Change: " + (stock2.stockPrice - stock2.previousPrice));

                if (stock2.stockPrice > stock2.previousPrice) {
                    System.out.println("Status: Price Increased");
                } else {
                    System.out.println("Status: Price Decreased");
                }

                System.out.println("Available Quantity: " + stock2.quantity);

                System.out.println("----------------------");

                System.out.println("Stock Name: " + stock3.stockName);
                System.out.println("Stock Price: " + stock3.stockPrice);
                System.out.println("Price Change: " + (stock3.stockPrice - stock3.previousPrice));

                if (stock3.stockPrice > stock3.previousPrice) {
                    System.out.println("Status: Price Increased");
                } else {
                    System.out.println("Status: Price Decreased");
                }

                System.out.println("Available Quantity: " + stock3.quantity);
            }

            // OPTION 2: SEARCH STOCK
            else if (choice == 2) {

                System.out.println("Enter stock name to search:");
                sc.nextLine();

                String searchName = sc.nextLine();

                if (searchName.equalsIgnoreCase(stock1.stockName)) {

                    System.out.println("Stock Found!");
                    System.out.println("Name: " + stock1.stockName);
                    System.out.println("Price: " + stock1.stockPrice);
                    System.out.println("Quantity: " + stock1.quantity);

                } else if (searchName.equalsIgnoreCase(stock2.stockName)) {

                    System.out.println("Stock Found!");
                    System.out.println("Name: " + stock2.stockName);
                    System.out.println("Price: " + stock2.stockPrice);
                    System.out.println("Quantity: " + stock2.quantity);

                } else if (searchName.equalsIgnoreCase(stock3.stockName)) {

                    System.out.println("Stock Found!");
                    System.out.println("Name: " + stock3.stockName);
                    System.out.println("Price: " + stock3.stockPrice);
                    System.out.println("Quantity: " + stock3.quantity);

                } else {
                    System.out.println("Stock Not Found!");
                }
            }

            // OPTION 3: EXIT
            else if (choice == 3) {

                System.out.println("Thank you for using TradeSphere!");
                break;
            }

            // OPTION 4: BUY STOCKS
            else if (choice == 4) {

                System.out.println("\n========== BUY STOCKS ==========");
                System.out.println("Available Balance: " + user.getBalance());

                System.out.println("Enter stock name:");
                sc.nextLine();

                String buyName = sc.nextLine();

                System.out.println("Enter quantity:");
                int buyQuantity = sc.nextInt();

                if (buyName.equalsIgnoreCase("TCS")) {

                    double total = stock1.stockPrice * buyQuantity;

                    if (buyQuantity > 0 && buyQuantity <= stock1.quantity
                            && total <= user.getBalance()) {

                        user.deductBalance(total);

                        totalPurchase = totalPurchase + total;
                        stock1.quantity = stock1.quantity - buyQuantity;
                        tcsOwned = tcsOwned + buyQuantity;

                        System.out.println("Stock Purchased Successfully!");

                        transactions.add(new Transaction("TCS", "BOUGHT", buyQuantity, total));

                        System.out.println("Total Amount: " + total);
                        System.out.println("Remaining Balance: " + user.getBalance());

                        if (user.getBalance() < 10000) {
                            System.out.println("WARNING: Your account balance is low!");
                            System.out.println("Please maintain sufficient balance.");
                        }

                    } else {
                        System.out.println("Insufficient balance or stock quantity!");
                    }

                } else if (buyName.equalsIgnoreCase("Infosys")) {

                    double total = stock2.stockPrice * buyQuantity;

                    if (buyQuantity > 0 && buyQuantity <= stock2.quantity
                            && total <= user.getBalance()) {

                        user.deductBalance(total);

                        totalPurchase = totalPurchase + total;
                        stock2.quantity = stock2.quantity - buyQuantity;
                        infosysOwned = infosysOwned + buyQuantity;

                        System.out.println("Stock Purchased Successfully!");

                        transactions.add(new Transaction("Infosys", "BOUGHT", buyQuantity, total));

                        System.out.println("Total Amount: " + total);
                        System.out.println("Remaining Balance: " + user.getBalance());

                        if (user.getBalance() < 10000) {
                            System.out.println("WARNING: Your account balance is low!");
                            System.out.println("Please maintain sufficient balance.");
                        }

                    } else {
                        System.out.println("Insufficient balance or stock quantity!");
                    }

                } else if (buyName.equalsIgnoreCase("Wipro")) {

                    double total = stock3.stockPrice * buyQuantity;

                    if (buyQuantity > 0 && buyQuantity <= stock3.quantity
                            && total <= user.getBalance()) {

                        user.deductBalance(total);

                        totalPurchase = totalPurchase + total;
                        stock3.quantity = stock3.quantity - buyQuantity;
                        wiproOwned = wiproOwned + buyQuantity;

                        System.out.println("Stock Purchased Successfully!");

                        transactions.add(new Transaction("Wipro", "BOUGHT", buyQuantity, total));

                        System.out.println("Total Amount: " + total);
                        System.out.println("Remaining Balance: " + user.getBalance());

                        if (user.getBalance() < 10000) {
                            System.out.println("WARNING: Your account balance is low!");
                            System.out.println("Please maintain sufficient balance.");
                        }

                    } else {
                        System.out.println("Insufficient balance or stock quantity!");
                    }

                } else {
                    System.out.println("Stock Not Found!");
                }
            }

            // OPTION 5: SELL STOCKS
            else if (choice == 5) {

                System.out.println("\n========== SELL STOCKS ==========");
                System.out.println("Your Current Balance: " + user.getBalance());

                System.out.println("Enter stock name:");
                sc.nextLine();

                String sellName = sc.nextLine();

                System.out.println("Enter quantity to sell:");
                int sellQuantity = sc.nextInt();

                if (sellName.equalsIgnoreCase("TCS")) {

                    if (sellQuantity > 0 && sellQuantity <= tcsOwned) {

                        double total = stock1.stockPrice * sellQuantity;

                        user.addBalance(total);

                        totalSales = totalSales + total;
                        stock1.quantity = stock1.quantity + sellQuantity;
                        tcsOwned = tcsOwned - sellQuantity;

                        System.out.println("TCS Sold Successfully!");

                        transactions.add(new Transaction("TCS", "SOLD", sellQuantity, total));

                        System.out.println("Selling Amount: " + total);
                        System.out.println("Updated Balance: " + user.getBalance());

                    } else {
                        System.out.println("You don't own enough TCS shares!");
                    }

                } else if (sellName.equalsIgnoreCase("Infosys")) {

                    if (sellQuantity > 0 && sellQuantity <= infosysOwned) {

                        double total = stock2.stockPrice * sellQuantity;

                        user.addBalance(total);

                        totalSales = totalSales + total;
                        stock2.quantity = stock2.quantity + sellQuantity;
                        infosysOwned = infosysOwned - sellQuantity;

                        System.out.println("Infosys Sold Successfully!");

                        transactions.add(new Transaction("Infosys", "SOLD", sellQuantity, total));

                        System.out.println("Selling Amount: " + total);
                        System.out.println("Updated Balance: " + user.getBalance());

                    } else {
                        System.out.println("You don't own enough Infosys shares!");
                    }

                } else if (sellName.equalsIgnoreCase("Wipro")) {

                    if (sellQuantity > 0 && sellQuantity <= wiproOwned) {

                        double total = stock3.stockPrice * sellQuantity;

                        user.addBalance(total);

                        totalSales = totalSales + total;
                        stock3.quantity = stock3.quantity + sellQuantity;
                        wiproOwned = wiproOwned - sellQuantity;

                        System.out.println("Wipro Sold Successfully!");

                        transactions.add(new Transaction("Wipro", "SOLD", sellQuantity, total));

                        System.out.println("Selling Amount: " + total);
                        System.out.println("Updated Balance: " + user.getBalance());

                    } else {
                        System.out.println("You don't own enough Wipro shares!");
                    }

                } else {
                    System.out.println("Stock Not Found!");
                }
            }

            // OPTION 6: VIEW PORTFOLIO
            else if (choice == 6) {

                System.out.println("\n========== MY PORTFOLIO ==========");

                System.out.println("Available Balance: " + user.getBalance());

                System.out.println("TCS Shares: " + tcsOwned);
                System.out.println("Infosys Shares: " + infosysOwned);
                System.out.println("Wipro Shares: " + wiproOwned);

                double totalInvestment = (tcsOwned * stock1.stockPrice)
                        + (infosysOwned * stock2.stockPrice)
                        + (wiproOwned * stock3.stockPrice);

                double totalAccountValue = user.getBalance() + totalInvestment;

                System.out.println("Total Holdings Value: " + totalInvestment);
                System.out.println("Total Account Value: " + totalAccountValue);

                double profitLoss = totalSales + totalInvestment - totalPurchase;

                if (totalPurchase > 0) {

                    double profitPercentage = (profitLoss / totalPurchase) * 100;

                    System.out.println("Profit/Loss Percentage: " + profitPercentage + "%");

                } else {
                    System.out.println("Profit/Loss Percentage: 0%");
                }

                if (profitLoss > 0) {
                    System.out.println("Profit: " + profitLoss);
                } else if (profitLoss < 0) {
                    System.out.println("Loss: " + Math.abs(profitLoss));
                } else {
                    System.out.println("No Profit No Loss");
                }
            }

            // OPTION 7: TRANSACTION HISTORY
            else if (choice == 7) {

                System.out.println("\n========== TRANSACTION HISTORY ==========");

                if (transactions.isEmpty()) {
                    System.out.println("No transactions yet.");
                } else {

                    for (Transaction t : transactions) {
                        t.displayTransaction();
                    }
                }
            }

            // OPTION 8: ADD TO WATCHLIST
            else if (choice == 8) {

                System.out.println("Enter stock name to add:");
                sc.nextLine();

                String watchName = sc.nextLine();

                if (watchName.equalsIgnoreCase("TCS")
                        || watchName.equalsIgnoreCase("Infosys")
                        || watchName.equalsIgnoreCase("Wipro")) {

                    if (!watchlist.contains(watchName)) {

                        watchlist.add(watchName);
                        System.out.println("Stock added to Watchlist!");

                    } else {
                        System.out.println("Stock already exists in Watchlist!");
                    }

                } else {
                    System.out.println("Stock Not Found!");
                }
            }

            // OPTION 9: VIEW WATCHLIST
            else if (choice == 9) {

                System.out.println("\n========== MY WATCHLIST ==========");

                if (watchlist.isEmpty()) {
                    System.out.println("Watchlist is empty!");
                } else {

                    for (String stock : watchlist) {
                        System.out.println(stock);
                    }
                }
            }

            // OPTION 10: REMOVE FROM WATCHLIST
            else if (choice == 10) {

                System.out.println("Enter stock name to remove:");
                sc.nextLine();

                String removeName = sc.nextLine();

                boolean found = false;

                for (int i = 0; i < watchlist.size(); i++) {

                    if (watchlist.get(i).equalsIgnoreCase(removeName)) {

                        watchlist.remove(i);
                        found = true;

                        System.out.println("Stock removed from Watchlist!");
                        break;
                    }
                }

                if (!found) {
                    System.out.println("Stock not found in Watchlist!");
                }
            }

            // OPTION 11: STOCK PRICE COMPARISON
            else if (choice == 11) {

                System.out.println("\n========== STOCK PRICE COMPARISON ==========");

                double tcsChange = ((stock1.stockPrice - stock1.previousPrice)
                        / stock1.previousPrice) * 100;

                double infosysChange = ((stock2.stockPrice - stock2.previousPrice)
                        / stock2.previousPrice) * 100;

                double wiproChange = ((stock3.stockPrice - stock3.previousPrice)
                        / stock3.previousPrice) * 100;

                System.out.println("TCS Change: " + tcsChange + "%");
                System.out.println("Infosys Change: " + infosysChange + "%");
                System.out.println("Wipro Change: " + wiproChange + "%");
            }

            // OPTION 12: SORT STOCKS BY PRICE
            else if (choice == 12) {

                System.out.println("\n========== STOCKS SORTED BY PRICE ==========");

                if (stock1.stockPrice <= stock2.stockPrice
                        && stock1.stockPrice <= stock3.stockPrice) {

                    System.out.println(stock1.stockName + " : " + stock1.stockPrice);

                    if (stock2.stockPrice <= stock3.stockPrice) {

                        System.out.println(stock2.stockName + " : " + stock2.stockPrice);
                        System.out.println(stock3.stockName + " : " + stock3.stockPrice);

                    } else {

                        System.out.println(stock3.stockName + " : " + stock3.stockPrice);
                        System.out.println(stock2.stockName + " : " + stock2.stockPrice);
                    }

                } else if (stock2.stockPrice <= stock1.stockPrice
                        && stock2.stockPrice <= stock3.stockPrice) {

                    System.out.println(stock2.stockName + " : " + stock2.stockPrice);

                    if (stock1.stockPrice <= stock3.stockPrice) {

                        System.out.println(stock1.stockName + " : " + stock1.stockPrice);
                        System.out.println(stock3.stockName + " : " + stock3.stockPrice);

                    } else {

                        System.out.println(stock3.stockName + " : " + stock3.stockPrice);
                        System.out.println(stock1.stockName + " : " + stock1.stockPrice);
                    }

                } else {

                    System.out.println(stock3.stockName + " : " + stock3.stockPrice);

                    if (stock1.stockPrice <= stock2.stockPrice) {

                        System.out.println(stock1.stockName + " : " + stock1.stockPrice);
                        System.out.println(stock2.stockName + " : " + stock2.stockPrice);

                    } else {

                        System.out.println(stock2.stockName + " : " + stock2.stockPrice);
                        System.out.println(stock1.stockName + " : " + stock1.stockPrice);
                    }
                }
            }

            else {
                System.out.println("Invalid Choice!");
            }
        }

        sc.close();
    }
}