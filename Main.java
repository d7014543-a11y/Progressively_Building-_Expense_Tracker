import java.util.Scanner;
public class Main {
    public static String categorizeExpense(double amount) {
        if (amount < 500) {
            return "Low expense";
        } else if(amount<=1999) {
            return "Moderate expense";
        } else {
            return "High expense";
        }
    }
    public static void displayExpense(double amount, String description) {
        System.out.println("Recorded expense: ₹ " +  (int) amount  +  " on "  +  description);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter expense amount (in Rs.):");
        double amount = sc.nextDouble();
        sc.nextLine();
        System.out.print("Enter expense description:");
        String description = sc.nextLine();
        System.out.println("Expense Tracker Menu:");
        System.out.println("1.Categorize Expense");
        System.out.println("2.View Expense");
        System.out.println("3.Exit");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        if(choice == 1) {
            String category = categorizeExpense(amount);
            System.out.println(description + "falls under the category " + category);
        } else if (choice == 2) {
            displayExpense(amount, description);
        } else if (choice == 3) {
            System.out.println("Exiting Expense Tracker.");
        } else {
            System.out.println("Invalid choice! please enter the valid option.");
        }
        sc.close();
    }
}