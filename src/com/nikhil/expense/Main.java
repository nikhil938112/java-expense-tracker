package com.nikhil.expense;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

/**
 * Entry point — Expense Tracker CLI.
 */
public class Main {

    private static final ExpenseTracker tracker = new ExpenseTracker();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        printBanner();
        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> addExpense();
                case "2" -> tracker.listAll();
                case "3" -> filterCategory();
                case "4" -> filterMonth();
                case "5" -> tracker.printSummaryReport();
                case "6" -> deleteExpense();
                case "7" -> editExpense();
                case "0" -> { running = false; System.out.println("\n  💰 Stay financially aware! Goodbye!\n"); }
                default  -> System.out.println("  ✗ Invalid option.");
            }
        }
        scanner.close();
    }

    private static void printBanner() {
        System.out.println("""
                
                ╔═══════════════════════════════════════════════════╗
                ║       EXPENSE TRACKER  —  v1.0  💰               ║
                ║        Track • Analyze • Save Money               ║
                ╚═══════════════════════════════════════════════════╝
                """);
    }

    private static void printMenu() {
        System.out.println("""
                
                ┌──────────────────────────────────────────────────┐
                │  1. Add Expense         5. Summary Report        │
                │  2. List All            6. Delete Expense        │
                │  3. Filter by Category  7. Edit Expense          │
                │  4. Filter by Month     0. Exit                  │
                └──────────────────────────────────────────────────┘
                  Enter choice: """);
    }

    private static void addExpense() {
        System.out.print("  Description : "); String desc = scanner.nextLine().trim();
        System.out.print("  Amount      ₹: "); double amount = readDouble();
        System.out.print("  Category (FOOD/TRAVEL/ENTERTAINMENT/BILLS/OTHER) : ");
        String category = scanner.nextLine().trim();
        System.out.print("  Date (YYYY-MM-DD) [today]: "); String dateStr = scanner.nextLine().trim();
        LocalDate date = dateStr.isEmpty() ? LocalDate.now() : parseDate(dateStr);
        if (date != null) tracker.addExpense(desc, amount, category.isEmpty() ? "OTHER" : category, date);
    }

    private static void filterCategory() {
        System.out.print("  Category: ");
        tracker.filterByCategory(scanner.nextLine().trim());
    }

    private static void filterMonth() {
        System.out.print("  Year (YYYY): ");
        int year = (int) readDouble();
        System.out.print("  Month (1-12): ");
        int month = (int) readDouble();
        tracker.filterByMonth(year, month);
    }

    private static void deleteExpense() {
        System.out.print("  Expense ID: ");
        tracker.deleteExpense((int) readDouble());
    }

    private static void editExpense() {
        System.out.print("  Expense ID : "); int id = (int) readDouble();
        System.out.print("  New Desc   (enter to skip): "); String d = scanner.nextLine().trim();
        System.out.print("  New Amount ₹(0 to skip)   : "); double a = readDouble();
        System.out.print("  New Category (enter to skip): "); String c = scanner.nextLine().trim();
        System.out.print("  New Date (YYYY-MM-DD, enter to skip): "); String ds = scanner.nextLine().trim();
        LocalDate dt = ds.isEmpty() ? null : parseDate(ds);
        tracker.editExpense(id, d, a, c, dt);
    }

    private static double readDouble() {
        try { return Double.parseDouble(scanner.nextLine().trim()); }
        catch (NumberFormatException e) { return 0; }
    }

    private static LocalDate parseDate(String s) {
        try { return LocalDate.parse(s); }
        catch (DateTimeParseException e) { System.out.println("  ✗ Invalid date."); return null; }
    }
}
