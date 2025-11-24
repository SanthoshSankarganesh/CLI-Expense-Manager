public class Expense {
    private int id;
    private double amount;
    private String category;
    private String description;

    // Constructor
    public Expense(int id, double amount, String category, String description) {
        this.id = id;
        this.amount = amount;
        this.category = category;
        this.description = description;
    }

    // Method to format data for the text file (CSV style)
    public String toFileString() {
        return id + "," + amount + "," + category + "," + description;
    }
    //Setter
    public void setExpenses(int id, double amount, String category, String description){
        this.amount =  amount;
        this.id = id;
        this.category = category;
        this.description = description;
    }

    //Getter

    public int getId() {
        return id;
    }

    public double getAmount(){
        return amount;
    }

    public String getCategory(){
        return category;
    }

    public String getDescription(){
        return description;
    }

    public String toString() {
        return "ID: " + id + " | Category: " + category + " | Amount: " + amount + " | Desc: " + description;
    }


    // Add Getters and Setters here...
    // Add a toString() for printing to console...
}