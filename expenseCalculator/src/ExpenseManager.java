import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class ExpenseManager {
    private ArrayList<Expense> expenses = new ArrayList<>();
    private final String FILE_NAME = "expenses.txt";

    // 1. Add Expense
    public void addExpense(double amount, String category, String desc) {
        int newId = expenses.size() + 1; // Simple ID logic
        Expense e = new Expense(newId, amount, category, desc);
        expenses.add(e);
        System.out.println("Expense added!");
    }

    // 2. List Expenses
    public void listExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses found.");
            System.out.println("\n");
            return;
        }
        else{
            for(Expense e : expenses){
                System.out.println(e);
            }
        }


    }

    // 3. Save to File (Crucial)
    public void saveData() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Expense e : expenses) {
                // Writes: id,amount,category,description
                writer.write(e.toFileString());
                writer.newLine(); // Move to next line
            }
            System.out.println("Data saved successfully.");
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }

    }

    // 4. Load from File (Crucial)
    public void loadData() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return; // No file? Nothing to load.

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(","); // Split by comma

                // Parse the data back into types
                int id = Integer.parseInt(parts[0]);
                double amount = Double.parseDouble(parts[1]);
                String category = parts[2];
                String description = parts[3];

                // Recreate object and add to memory list
                expenses.add(new Expense(id, amount, category, description));
            }
        } catch (IOException e) {
            System.out.println("Error loading data.");
        } catch (NumberFormatException e) {
            System.out.println("Error: Corrupted data file.");
        }
    }
}