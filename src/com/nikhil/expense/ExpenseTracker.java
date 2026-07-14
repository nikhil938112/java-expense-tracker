package com.nikhil.expense;

import java.io.*;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.*;

/**
 * Manages a list of expenses with CSV persistence.
 * Demonstrates Java Streams, file I/O, and data aggregation.
 */
public class ExpenseTracker {

    private static final String CSV_FILE = "expenses.csv";
    private static final String CSV_HEADER = "id,description,amount,category,date";

    private final List<Expense> expenses;

    public ExpenseTracker() {
        expenses = new ArrayList<>();
        loadFromCSV();
    }

    // ── CRUD ─────────────────────────────────────────────────────────────────

    public void addExpense(String description, double amount, String category, LocalDate date) {
        Expense e = new Expense(description, amount, category, date);
        expenses.add(e);
        saveToCSV();
        System.out.println("  ✓ Expense added: " + e);
    }

    public boolean deleteExpense(int id) {
        boolean removed = expenses.removeIf(e -> e.getId() == id);
        if (removed) { saveToCSV(); System.out.println("  ✓ Expense #" + id + " deleted."); }
        else System.out.println("  ✗ Expense #" + id + " not found.");
        return removed;
    }

    public boolean editExpense(int id, String desc, double amount, String category, LocalDate date) {
        Optional<Expense> opt = expenses.stream().filter(e -> e.getId() == id).findFirst();
        if (opt.isEmpty()) { System.out.println("  ✗ Not found."); return false; }
        Expense e = opt.get();
        if (!desc.isEmpty())     e.setDescription(desc);
        if (amount > 0)          e.setAmount(amount);
        if (!category.isEmpty()) e.setCategory(category);
        if (date != null)        e.setDate(date);
        saveToCSV();
        System.out.println("  ✓ Expense updated.");
        return true;
    }

    // ── Queries ───────────────────────────────────────────────────────────────

    public void listAll() {
        System.out.println("\n  ── All Expenses ──");
        if (expenses.isEmpty()) { System.out.println("  (no expenses recorded)"); return; }
        printHeader();
        expenses.stream()
                .sorted(Comparator.comparing(Expense::getDate).reversed())
                .forEach(System.out::println);
        printTotal(expenses);
    }

    public void filterByCategory(String category) {
        List<Expense> filtered = expenses.stream()
                .filter(e -> e.getCategory().equalsIgnoreCase(category))
                .sorted(Comparator.comparing(Expense::getDate).reversed())
                .toList();
        System.out.println("\n  ── Category: " + category.toUpperCase() + " ──");
        printHeader();
        filtered.forEach(System.out::println);
        printTotal(filtered);
    }

    public void filterByMonth(int year, int month) {
        List<Expense> filtered = expenses.stream()
                .filter(e -> e.getDate().getYear() == year && e.getDate().getMonthValue() == month)
                .sorted(Comparator.comparing(Expense::getDate))
                .toList();
        System.out.printf("%n  ── %d-%02d ──%n", year, month);
        printHeader();
        filtered.forEach(System.out::println);
        printTotal(filtered);
    }

    public void printSummaryReport() {
        System.out.println("\n  ╔════════════════════════════════════════════╗");
        System.out.println("  ║           EXPENSE SUMMARY REPORT          ║");
        System.out.println("  ╠════════════════════════════════════════════╣");

        Map<String, Double> byCategory = expenses.stream()
                .collect(Collectors.groupingBy(Expense::getCategory,
                         Collectors.summingDouble(Expense::getAmount)));

        byCategory.entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .forEach(e -> System.out.printf("  ║  %-20s : ₹%,10.2f       ║%n", e.getKey(), e.getValue()));

        double total = expenses.stream().mapToDouble(Expense::getAmount).sum();
        System.out.println("  ╠════════════════════════════════════════════╣");
        System.out.printf ("  ║  %-20s : ₹%,10.2f       ║%n", "TOTAL", total);
        System.out.println("  ╚════════════════════════════════════════════╝");
    }

    // ── Persistence ───────────────────────────────────────────────────────────

    private void saveToCSV() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(CSV_FILE))) {
            pw.println(CSV_HEADER);
            expenses.forEach(e -> pw.println(e.toCsvLine()));
        } catch (IOException ex) {
            System.err.println("Warning: Could not save expenses: " + ex.getMessage());
        }
    }

    private void loadFromCSV() {
        Path path = Paths.get(CSV_FILE);
        if (!Files.exists(path)) return;
        try (BufferedReader br = new BufferedReader(new FileReader(CSV_FILE))) {
            String line;
            boolean firstLine = true;
            while ((line = br.readLine()) != null) {
                if (firstLine) { firstLine = false; continue; } // skip header
                if (!line.trim().isEmpty()) expenses.add(Expense.fromCsvLine(line));
            }
        } catch (IOException ex) {
            System.err.println("Warning: Could not load expenses: " + ex.getMessage());
        }
    }

    // ── Helpers ───────────────────────────────────────────────────────────────

    private void printHeader() {
        System.out.println("  " + "-".repeat(70));
        System.out.printf("  #%-4s %-12s %12s  %-15s  %s%n", "ID", "DATE", "AMOUNT", "CATEGORY", "DESCRIPTION");
        System.out.println("  " + "-".repeat(70));
    }

    private void printTotal(List<Expense> list) {
        double total = list.stream().mapToDouble(Expense::getAmount).sum();
        System.out.println("  " + "-".repeat(70));
        System.out.printf("  Total: ₹%.2f across %d expense(s)%n", total, list.size());
    }
}
