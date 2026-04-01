package entity;



public class OrderItemView {
    private int id;
    private String name;
    private int quantity;
    private String status;
    private double price;

    public OrderItemView(int id, String name, int quantity, String status, double price) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.status = status;
        this.price = price;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getQuantity() { return quantity; }
    public String getStatus() { return status; }
    public double getPrice() { return price; }
}