package entity;

public class OrderItemFullView {
    private int tableId;
    private String name;
    private int quantity;
    private String status;

    public OrderItemFullView(int tableId, String name, int quantity, String status) {
        this.tableId = tableId;
        this.name = name;
        this.quantity = quantity;
        this.status = status;
    }

    public int getTableId() { return tableId; }
    public String getName() { return name; }
    public int getQuantity() { return quantity; }
    public String getStatus() { return status; }
}