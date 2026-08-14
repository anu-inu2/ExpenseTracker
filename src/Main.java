public class Main {
    public static void main(String[] args) {

        Person sarah = new Person("Sarah", "abc123");

        Expense expense1 = new Expense(340, "eating tasty stuff", "food");
        Expense expense2 = new Expense(200, "movie", "entertainment");
        Expense expense3 = new Expense(500, "groceries", "food");

        sarah.addExpense(expense1);
        sarah.addExpense(expense2);
        sarah.addExpense(expense3);

        sarah.info();
    }
}