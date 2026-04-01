package dao.itf;

import entity.ChefView;
import entity.OrderItem;
import entity.OrderItemFullView;
import entity.OrderItemView;

import java.util.List;

public interface OrderItemDAO {

    boolean addItem(int orderId, int menuItemId, int quantity);

    List<OrderItemView> getItems(int orderId);

    String cancelItem(int orderItemId);
    String updateStatus(int itemId, String status);
//    List<OrderItemView> getAllActiveItems(); // cho đầu bếp
//    List<ChefView> getChefItems();
    List<OrderItemFullView> getAllItemsWithTable();
    List<OrderItemFullView> getItemsByOrder(int orderId);

}