import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

class Expense {
    LocalDate date;
    String category;
    double amount;
    String note;

    Expense(LocalDate date, String category, double amount, String note) {
        this.date = date;
        this.category = category;
        this.amount = amount;
        this.note = note;
    }

    @Override
    public String toString() {
        return date + " | " + category + " | " + amount + " | " + note;
    }
}

public class ExpenseTracker {
    static List<Expense> expenses = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static void addExpense() {
        System.out.print("Enter date (yyyy-MM-dd): ");
        LocalDate date = LocalDate.parse(sc.next(), formatter);
        sc.nextLine();
        System.out.print("Enter category (Food/Travel/Shopping/Other): ");
        String category = sc.nextLine();
        System.out.print("Enter amount: ");
        double amount = sc.nextDouble();
        sc.nextLine();
        System.out.print("Enter note: ");
        String note = sc.nextLine();

        expenses.add(new Expense(date, category, amount, note));
        System.out.println("Expense added!");
    }

    public static void showMonthlyExpenses() {
        System.out.print("Enter month (1-12): ");
        int month = sc.nextInt();
        double total = 0;
        for (Expense e : expenses) {
            if (e.date.getMonthValue() == month) {
                System.out.println(e);
                total += e.amount;
            }
        }
        System.out.println("Total for month " + month + ": " + total);
    }

    public static void showCategoryExpenses() {
        System.out.print("Enter category: ");
        sc.nextLine();
        String cat = sc.nextLine();
        double total = 0;
        for (Expense e : expenses) {
            if (e.category.equalsIgnoreCase(cat)) {
                System.out.println(e);
                total += e.amount;
            }
        }
        System.out.println("Total for category " + cat + ": " + total);
    }

    public static void exportReport() {
        try (PrintWriter pw = new PrintWriter(new FileWriter("expenses.csv"))) {
            pw.println("Date,Category,Amount,Note");
            for (Expense e : expenses) {
                pw.println(e.date + "," + e.category + "," + e.amount + "," + e.note);
            }
            System.out.println("Report saved to expenses.csv");
        } catch (IOException e) {
            System.out.println("Error saving file.");
        }
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1. Add Expense\n2. Monthly Expenses\n3. Category Expenses\n4. Export Report\n5. Exit");
            int ch = sc.nextInt();
            switch (ch) {
                case 1 -> addExpense();
                case 2 -> showMonthlyExpenses();
                case 3 -> showCategoryExpenses();
                case 4 -> exportReport();
                case 5 -> { return; }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
}
