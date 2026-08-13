public class Expense {
    int amount;
    String description;
    String category;

    public Expense(int amount, String description, String category){
        this.amount= amount;
        this.description=description;
        this.category=category;

    }
    public void expinfo(){
        System.out.println("The expense info has the following:\n"+"amount"+amount+"\n"+"description"+description+"\n"+"category"+category+"\n");
    }
}
