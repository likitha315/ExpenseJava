package com.expense;

public class Expense {

    private int id;
    private String category;
    private double amount;

    public Expense(int id, String category, double amount) {
        this.id = id;
        this.category = category;
        this.amount = amount;
    }

    public int getId() {
        return id;
    }

    public String getCategory() {
        return category;
    }

    public double getAmount() {
        return amount;
    }

    @Override
    public String toString() {
        return "ID: " + id +
               " | Category: " + category +
               " | Amount: ₹" + amount;
    }
}