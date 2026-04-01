package entity;



public class MenuItem {
    private int id;
    private String name;
    private double price;
    private String type;   // FOOD / DRINK
    private Integer stock; // có thể null
    private String status; // AVAILABLE / OUT_OF_STOCK

    public MenuItem() {}

    public MenuItem(String name, double price, String type, Integer stock, String status) {
        this.name = name;
        this.price = price;
        this.type = type;
        this.stock = stock;
        this.status = status;
    }

    // Getter & Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "MenuItem{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", type='" + type + '\'' +
                ", stock=" + stock +
                ", status='" + status + '\'' +
                '}';
    }
}