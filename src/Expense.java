public class Expense {
    int amount;
    String description;
    String category;

    public Expense(int amount, String description, String category) {
        this.amount = amount;
        this.description = description;
        this.category = category;
    }

    public void expinfo() {
        System.out.println(
            "amount: " + amount +
            "\ndescription: " + description +
            "\ncategory: " + category +
            "\n"
        );
    }
}