package entity;

public class DiningTable {
    private int id;
    private int tableNumber;
    private int capacity;
    private String status; // AVAILABLE / OCCUPIED

    public DiningTable() {}

    public DiningTable(int tableNumber, int capacity, String status) {
        this.tableNumber = tableNumber;
        this.capacity = capacity;
        this.status = status;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getTableNumber() { return tableNumber; }
    public void setTableNumber(int tableNumber) { this.tableNumber = tableNumber; }

    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "Table{" +
                "id=" + id +
                ", number=" + tableNumber +
                ", capacity=" + capacity +
                ", status='" + status + '\'' +
                '}';
    }
}