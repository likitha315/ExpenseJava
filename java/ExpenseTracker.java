package com.expense;

import java.util.ArrayList;
import java.util.Scanner;

public class ExpenseTracker {

    static ArrayList<Expense> expenses = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n===== EXPENSE TRACKER =====");
            System.out.println("1. Add Expense");
            System.out.println("2. View Expenses");
            System.out.println("3. Calculate Total");
            System.out.println("4. Search by Category");
            System.out.println("5. Delete Expense");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addExpense();
                    break;

                case 2:
                    viewExpenses();
                    break;

                case 3:
                    calculateTotal();
                    break;

                case 4:
                    searchByCategory();
                    break;

                case 5:
                    deleteExpense();
                    break;

                case 6:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }

    static void addExpense() {

        System.out.print("Enter ID: ");
        int id = sc.nextInt();

        System.out.print("Enter category: ");
        String category = sc.next();

        System.out.print("Enter amount: ");
        double amount = sc.nextDouble();

        Expense expense = new Expense(id, category, amount);

        expenses.add(expense);

        System.out.println("Expense added successfully!");
    }

    static void viewExpenses() {

        if (expenses.isEmpty()) {
            System.out.println("No expenses found.");
            return;
        }

        for (Expense e : expenses) {
            System.out.println(e);
        }
    }

    static void calculateTotal() {

        double total = 0;

        for (Expense e : expenses) {
            total += e.getAmount();
        }

        System.out.println("Total Expense: ₹" + total);
    }

    static void searchByCategory() {

        System.out.print("Enter category: ");
        String category = sc.next();

        boolean found = false;

        for (Expense e : expenses) {

            if (e.getCategory().equalsIgnoreCase(category)) {
                System.out.println(e);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No expense found.");
        }
    }

    static void deleteExpense() {

        System.out.print("Enter expense ID: ");
        int id = sc.nextInt();

        boolean removed = expenses.removeIf(e -> e.getId() == id);

        if (removed) {
            System.out.println("Expense deleted successfully!");
        } else {
            System.out.println("Expense not found.");
        }
    }
}