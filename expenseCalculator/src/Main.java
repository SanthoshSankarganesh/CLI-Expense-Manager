import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ExpenseManager manager = new ExpenseManager();
        Scanner scanner = new Scanner(System.in);

        // Load data immediately on startup
        manager.loadData();

        while (true) {
            System.out.println("\n1. Add  2. List  3. Save & Exit");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Please Enter The amount: ");
                    int amount = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Please Enter the Category You Spent The Money In: ");
                    String category = scanner.nextLine();
                    System.out.println("Please Enter The Description For Spent Money: ");
                    String description = scanner.nextLine();
                    // Ask user for inputs, then call manager.addExpense(...)
                    manager.addExpense(amount, category, description);

                    break;
                case 2:
                    manager.listExpenses();
                    break;
                case 3:
                    manager.saveData();
                    System.out.println("Data saved. Goodbye.");
                    return; // Exits the program
            }
        }
    }
}