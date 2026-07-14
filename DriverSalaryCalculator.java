import java.util.Scanner;

public class DriverSalaryCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double totalUpi = 0, totalCash = 0;
        int upiCount = 0, cashCount = 0;
        double cngExpense = sc.nextDouble();
        int choice;
        do {
            System.out.println("Select Payment Mode:");
            System.out.println("1. UPI Payment");
            System.out.println("2. Cash Payment");
            System.out.println("3. Aaj ka Hisab Dekhein aur Exit");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("UPI Fare enter karein: ");
                    double upiAmount = sc.nextDouble();
                    totalUpi += upiAmount;
                    upiCount++;
                    System.out.println("Entry Successful!");
                    break;

                case 2:
                    System.out.print("Cash Fare enter karein: ");
                    double cashAmount = sc.nextDouble();
                    totalCash += cashAmount;
                    cashCount++;
                    System.out.println("Entry Successful!");
                    break;

                case 3:
                    System.out.println("\nFinal Analysis of the Day");
                    break;

                default:
                    System.out.println("Invalid option! Dubara koshish karein.");
            }
        } while (choice != 3);
        double totalRevenue = totalUpi + totalCash;
        double netProfit = totalRevenue - cngExpense;
        System.out.println("Total Rides      : " + (upiCount + cashCount));
        System.out.println("UPI Total " + upiCount + " rides: ₹" + totalUpi);
        System.out.println("Cash Total (" + cashCount + " rides): ₹" + totalCash);
        System.out.println("Gross Income     : ₹" + totalRevenue);
        System.out.println("CNG Expense      : ₹" + cngExpense);
        if (netProfit >= 0) {
            System.out.println("Net Profit       : ₹" + netProfit);
        } else {
            System.out.println("Net Loss         : ₹" + Math.abs(netProfit));
        }
        sc.close();
    }
}