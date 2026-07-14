package com.nikhil.expense;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Represents a single expense entry.
 */
public class Expense {

    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("dd-MMM-yyyy");

    private static int idCounter = 1;

    private final int id;
    private String description;
    private double amount;
    private String category;
    private LocalDate date;

    public Expense(String description, double amount, String category, LocalDate date) {
        this.id          = idCounter++;
        this.description = description;
        this.amount      = amount;
        this.category    = category.toUpperCase();
        this.date        = date;
    }

    // ── Getters / Setters ─────────────────────────────────────────────────────

    public int       getId()           { return id; }
    public String    getDescription()  { return description; }
    public double    getAmount()       { return amount; }
    public String    getCategory()     { return category; }
    public LocalDate getDate()         { return date; }

    public void setDescription(String d) { this.description = d; }
    public void setAmount(double a)      { this.amount = a; }
    public void setCategory(String c)    { this.category = c.toUpperCase(); }
    public void setDate(LocalDate d)     { this.date = d; }

    // ── CSV ───────────────────────────────────────────────────────────────────

    /** Format: id,description,amount,category,date */
    public String toCsvLine() {
        return id + "," + description.replace(",", ";") + "," + amount + ","
                + category + "," + date.format(DateTimeFormatter.ISO_LOCAL_DATE);
    }

    public static Expense fromCsvLine(String line) {
        String[] p = line.split(",", 5);
        Expense e = new Expense(
                p[1].replace(";", ","),
                Double.parseDouble(p[2]),
                p[3],
                LocalDate.parse(p[4])
        );
        // Sync id counter
        int fileId = Integer.parseInt(p[0]);
        if (fileId >= idCounter) idCounter = fileId + 1;
        return e;
    }

    @Override
    public String toString() {
        return String.format("  #%-4d %-12s ₹%10.2f  %-15s  %s",
                id, date.format(DATE_FMT), amount, category, description);
    }
}
