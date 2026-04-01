package entity;

public class ChefView {
    private String name;
    private int quantity;
    private String status;

    public ChefView(String name, int quantity, String status) {
        this.name = name;
        this.quantity = quantity;
        this.status = status;
    }

    public String getName() { return name; }
    public int getQuantity() { return quantity; }
    public String getStatus() { return status; }
}