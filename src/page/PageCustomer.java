//package page;
//
//import dao.itf.MenuItemDAO;
//import entity.MenuItem;
//import page.ManagerMenu.PageTableMng;
//
//import java.util.List;
//import java.util.Scanner;
//
//public class PageCustomer {
//    static MenuItemDAO menuDAO = new dao.impl.MenuItemDAOImpl();
//    static dao.itf.OrderDAO orderDAO = new dao.impl.OrderDAOImpl();
//    static dao.itf.OrderItemDAO itemDAO = new dao.impl.OrderItemDAOImpl();
//    static int currentOrderId = -1;
//    static int currentTableId = -1;
//
//   public static void pa_customer(){
//        Scanner sc = new Scanner(System.in);
//
//        int choice;
//        try {
//            do {
//                System.out.println("\n===== CUSTOMER MENU =====");
//                System.out.println("1. Xem Menu");
//                System.out.println("2. Chọn bàn");
//                System.out.println("3. Gọi món");
//                System.out.println("4. Xem món đã gọi");
//                System.out.println("5. Hủy món");
//                System.out.println("6. Thanh toán");
//                System.out.println("0. Thoát");
//
//                System.out.print("Chọn: ");
//                choice = Integer.parseInt(sc.nextLine());
//
//                switch (choice) {
//                    case 1:
//                        System.out.println("-> Xem menu");
//                        showMenuItems();
//                        break;
//                    case 2:
//                        System.out.print("Nhập ID bàn: ");
//                        currentTableId = Integer.parseInt(sc.nextLine());
//
//                        currentOrderId = orderDAO.createOrder(1, currentTableId); // userId = 1 demo
//
//                        System.out.println(" Đã tạo order ID: " + currentOrderId);
//                        break;
//                    case 3:
//                        if (currentOrderId == -1) {
//                            System.out.println("Bạn chưa chọn bàn!");
//                            break;
//                        }
//
//                        System.out.print("Nhập ID món: ");
//                        int foodId = Integer.parseInt(sc.nextLine());
//
//                        System.out.print("Số lượng: ");
//                        int qty = Integer.parseInt(sc.nextLine());
//
//                        boolean ok = itemDAO.addItem(currentOrderId, foodId, qty);
//
//                        System.out.println(ok ? "Gọi món thành công" : " Thất bại");
//                        break;
//                    case 4:
//                        if (currentOrderId == -1) {
//                            System.out.println("Chưa có order!");
//                            break;
//                        }
//
//                        System.out.println("===== MÓN ĐÃ GỌI =====");
//                        itemDAO.getItems(currentOrderId).forEach(System.out::println);
//                        break;
//                    case 5:
//                        System.out.print("Nhập ID order_item: ");
//                        int itemId = Integer.parseInt(sc.nextLine());
//
//                        String result = itemDAO.cancelItem(itemId);
//
//                        if ("CANCEL_SUCCESS".equals(result)) {
//                            System.out.println("Hủy thành công");
//                        } else {
//                            System.out.println("Không thể hủy (đã chế biến)");
//                        }
//                        break;
//                    case 6:
//                        System.out.println("Thanh toán (demo)");
//                        currentOrderId = -1;
//                        currentTableId = -1;
//                        break;
//                    case 0:
//                        System.out.println("Thoát Customer");
//                        break;
//                    default:
//                        System.out.println("Sai lựa chọn!");
//                }
//
//            } while (choice != 0);
//        }catch (Exception e){
//            e.printStackTrace();
//        }
//
//    }
//    public static void showMenuItems() {
//
//
//        System.out.println("\n===== DANH SÁCH MÓN =====");
//        List<MenuItem> list = menuDAO.getMenuItems();
//        for (MenuItem item : list) {
//            System.out.println(item);
//        }
//    }
//}
package page;

import dao.itf.MenuItemDAO;
import entity.MenuItem;
import entity.OrderItemFullView;
import entity.OrderItemView;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class PageCustomer {

    static MenuItemDAO menuDAO = new dao.impl.MenuItemDAOImpl();
    static dao.itf.OrderDAO orderDAO = new dao.impl.OrderDAOImpl();
    static dao.itf.OrderItemDAO itemDAO = new dao.impl.OrderItemDAOImpl();

    static int currentOrderId = -1;
    static int currentTableId = -1;

    public static void pa_customer() {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            printMenu();
            choice = inputNumber(sc, " Chọn (0-6): ");

            switch (choice) {

                case 1:
                    System.out.println("\n DANH SÁCH MÓN");
                    showMenuItems();
                    break;



                case 2:
                    // ===== CHỌN BÀN =====
                    while (true) {
                        System.out.print("Nhập ID bàn (nhập 't' để tiếp tục gọi món): ");
                        String input = sc.nextLine();

                        if (input.equalsIgnoreCase("t")) {
                            break;
                        }

                        try {
                            currentTableId = Integer.parseInt(input);
                            currentOrderId = orderDAO.createOrder(1, currentTableId);
                            System.out.println(" Đã chọn bàn " + currentTableId +
                                    " | Order ID: " + currentOrderId);
                        } catch (NumberFormatException e) {
                            System.out.println(" Vui lòng nhập số hoặc 't'!");
                        }
                    }

                    // ===== GỌI MÓN =====
                    if (currentOrderId == -1) {
                        System.out.println(" Bạn chưa chọn bàn!");
                        break;
                    }

                    while (true) {
                        System.out.print("Nhập ID món (nhập 't' để dừng): ");
                        String input = sc.nextLine();

                        if (input.equalsIgnoreCase("t")) {
                            break;
                        }

                        try {
                            int foodId = Integer.parseInt(input);
                            int qty = inputNumber(sc, "Số lượng: ");

                            boolean ok = itemDAO.addItem(currentOrderId, foodId, qty);
                            System.out.println(ok ? " Gọi món thành công" : " Thất bại");

                        } catch (NumberFormatException e) {
                            System.out.println(" Vui lòng nhập số hoặc 't'!");
                        }
                    }

                    break;

                case 4:
                    if (currentOrderId == -1) {
                        System.out.println(" Chưa có order!");
                        break;
                    }

                    List<OrderItemFullView> list = itemDAO.getItemsByOrder(currentOrderId);

                    if (list.isEmpty()) {
                        System.out.println(" Không có món nào");
                        break;
                    }

                    int tableId = list.get(0).getTableId();

                    System.out.println("\n+======================================+");
                    System.out.println("|          ORDER HIỆN TẠI              |");
                    System.out.println("+======================================+");
                    System.out.println(" Bàn: " + tableId);
                    System.out.println("\n Danh sách món:");
                    System.out.println(" --------------------------------------");

                    int i = 1;
                    int total = 0;

                    for (OrderItemFullView item : list) {
                        System.out.printf("  %d. %-15s | SL: %d\n",
                                i++, item.getName(), item.getQuantity());
                        total += item.getQuantity();
                    }

                    System.out.println(" --------------------------------------");
                    System.out.println(" Tổng số món: " + total);
                    System.out.println("+======================================+\n");

                    break;
                case 5:
                    int itemId = inputNumber(sc, "Nhập ID order_item: ");
                    String result = itemDAO.cancelItem(itemId);

                    if ("CANCEL_SUCCESS".equals(result)) {
                        System.out.println(" Hủy thành công");
                    } else {
                        System.err.println(" Không thể hủy (đã chế biến)");
                    }
                    break;

                case 6:
                    System.out.println(" Thanh toán thành công (demo)");
                    currentOrderId = -1;
                    currentTableId = -1;
                    break;

                case 0:
                    System.out.println(" Thoát Customer");
                    break;

                default:
                    System.out.println(" Sai lựa chọn!");
                    break;
            }

        } while (choice != 0);
    }

    // ===== MENU UI =====
    static void printMenu() {
        System.out.println("\n+--------------------------------------+");
        System.out.println("|          CUSTOMER MENU               |");
        System.out.println("+--------------------------------------+");
        System.out.println("| 1 | Xem Menu                         |");
        System.out.println("| 2 | Chọn bàn & Gọi món              |");

        System.out.println("| 4 | Xem món đã gọi                   |");
        System.out.println("| 5 | Hủy món                          |");
        System.out.println("| 6 | Thanh toán                       |");
        System.out.println("| 0 | Thoát                            |");
        System.out.println("+--------------------------------------+");
    }

    // ===== VALIDATE INPUT =====
    static int inputNumber(Scanner sc, String message) {
        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println(" Vui lòng nhập số!");
            }
        }
    }

    // ===== HIỂN THỊ MENU ITEM =====
    public static void showMenuItems() {
        List<MenuItem> list = menuDAO.getMenuItems();

        System.out.println("\n+----+----------------------+----------+");
        System.out.println("| ID | Ten mon              | Gia      |");
        System.out.println("+----+----------------------+----------+");

        for (MenuItem item : list) {
            System.out.printf("| %-2d | %-20s | %-8.2f |\n",
                    item.getId(),
                    item.getName(),
                    item.getPrice());
        }

        System.out.println("+----+----------------------+----------+");
    }

}