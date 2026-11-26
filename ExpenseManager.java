import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class ExpenseManager implements Reportable {
    private ArrayList<Expense> expenses;
    private static final String[] CATEGORIES = {"Food", "Shopping", "Transport"};

    public ExpenseManager() {
        this.expenses = new ArrayList<>();
    }

    public void addExpense(String category, double amount) {
        expenses.add(new Expense(amount, category));
    }

    public double getCategoryTotal(String category) {
        double total = 0;
        for (Expense e : expenses) {
            if (e.getCategory().equalsIgnoreCase(category)) {
                total += e.getAmount();
            }
        }
        return total;
    }

    public double getTotalExpenses() {
        double total = 0;
        for (Expense e : expenses) {
            total += e.getAmount();
        }
        return total;
    }

    public void viewExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses recorded yet.");
            return;
        }

        System.out.println("\nYour Expenses");
        for (String category : CATEGORIES) {
            double categoryTotal = getCategoryTotal(category);
            if (categoryTotal > 0) {
                System.out.println(category + ": " + categoryTotal + " SAR");
            }
        }
        System.out.println("Total: " + getTotalExpenses() + " SAR");
    }

    @Override
    public void exportCSV() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses to export.");
            return;
        }

        try (FileWriter writer = new FileWriter("expenses.csv")) {
            writer.write("Category,Amount\n");
            for (String category : CATEGORIES) {
                double categoryTotal = getCategoryTotal(category);
                if (categoryTotal > 0) {
                    writer.write(category + "," + categoryTotal + "\n");
                }
            }
        } catch (IOException e) {
            System.out.println("Error while creating or writing the CSV file: " + e.getMessage());
            return;
        }
        System.out.println("CSV report exported successfully!");
    }
}
