import java.util.ArrayList;

public class Person {
    String name;
    String id;
    ArrayList<Expense> expenses;

    public Person(String name, String id) {
        this.name = name;
        this.id = id;
        this.expenses = new ArrayList<>();
    }

    public void addExpense(Expense expense) {
        expenses.add(expense);
    }

    public void info() {
        System.out.println("The person has the following info:");
        System.out.println("name: " + name);
        System.out.println("id: " + id);

        System.out.println("Expenses:");

        for (Expense expense : expenses) {
            expense.expinfo();
        }
    }
}