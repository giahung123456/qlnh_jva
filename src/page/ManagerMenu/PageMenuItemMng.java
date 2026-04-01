//package page.ManagerMenu;
//
//import dao.itf.MenuItemDAO;
//import dao.impl.MenuItemDAOImpl;
//import entity.MenuItem;
//
//import java.util.List;
//import java.util.Scanner;
//
//public interface PageMenuItemMng {
//    static MenuItemDAO menuDAO = new MenuItemDAOImpl();
//
//    public static  void pa_MenuItemMng(){
//        Scanner sc = new Scanner(System.in);
//        int choice;
//        try {
//            do {
//                System.out.println("\n===== QUẢN LÝ MENU (MÓN ĂN / ĐỒ UỐNG) =====");
//                System.out.println("1. Hiển thị danh sách món");
//                System.out.println("2. Thêm món mới");
//                System.out.println("3. Sửa thông tin món");
//                System.out.println("4. Xóa món");
//                System.out.println("5. Tìm kiếm món theo tên");
//                System.out.println("0. Quay lại");
//
//                System.out.print("Chọn: ");
//                choice = Integer.parseInt(sc.nextLine());
//
//                switch (choice) {
//                    case 1:
//                        System.out.println("-> Hiển thị danh sách món");
//                        showMenuItems();
//                        break;
//                    case 2:
//                        System.out.println("-> Thêm món mới");
//                        addMenuItem();
//                        break;
//                    case 3:
//                        System.out.println("-> Sửa món");
//                        updateMenuItem();
//                        break;
//                    case 4:
//                        System.out.println("-> Xóa món");
//                        deleteMenuItem();
//                        break;
//                    case 5:
//                        System.out.println("-> Tìm kiếm món");
//                        searchMenuItem();
//                        break;
//                    case 0:
//                        System.out.println("Quay lại menu Manager");
//                        break;
//                    default:
//                        System.out.println("Sai lựa chọn!");
//                }
//
//            } while (choice != 0);
//        }catch (Exception e){
//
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
//    public static void addMenuItem() {
//        System.out.println("\n=== THÊM MÓN ===");
//        Scanner sc = new Scanner(System.in);
//        System.out.print("Tên món: ");
//        String name = sc.nextLine();
//
//        System.out.print("Giá: ");
//        double price = Double.parseDouble(sc.nextLine());
//
//        System.out.print("Loại (FOOD/DRINK): ");
//        String type = sc.nextLine();
//
//        System.out.print("Số lượng (có thể bỏ trống): ");
//        String stockInput = sc.nextLine();
//
//        Integer stock = null;
//        if (!stockInput.isEmpty()) {
//            stock = Integer.parseInt(stockInput);
//        }
//
//        System.out.print("Trạng thái (AVAILABLE/OUT_OF_STOCK): ");
//        String status = sc.nextLine();
//
//        MenuItem item = new MenuItem(name, price, type, stock, status);
//
//        boolean result = menuDAO.createMenuItem(item);
//
//        if (result) {
//            System.out.println(" Thêm món thành công!");
//        } else {
//            System.out.println(" Thêm thất bại!");
//        }
//    }
//    public static void updateMenuItem() {
//        Scanner sc = new Scanner(System.in);
//        System.out.print("Nhập ID cần sửa: ");
//        int id = Integer.parseInt(sc.nextLine());
//
//        System.out.print("Tên mới: ");
//        String name = sc.nextLine();
//
//        System.out.print("Giá mới: ");
//        double price = Double.parseDouble(sc.nextLine());
//
//        System.out.print("Loại: ");
//        String type = sc.nextLine();
//
//        System.out.print("Stock: ");
//        String s = sc.nextLine();
//        Integer stock = s.isEmpty() ? null : Integer.parseInt(s);
//
//        System.out.print("Status: ");
//        String status = sc.nextLine();
//
//        MenuItem item = new MenuItem(name, price, type, stock, status);
//        item.setId(id);
//
//        if (menuDAO.updateMenuItem(item)) {
//            System.out.println(" Sửa thành công!");
//        } else {
//            System.out.println(" Không tìm thấy ID!");
//        }
//    }
//    public static void deleteMenuItem() {
//        Scanner sc = new Scanner(System.in);
//        System.out.print("Nhập ID cần xóa: ");
//        int id = Integer.parseInt(sc.nextLine());
//
//        System.out.print("Bạn có chắc không? (y/n): ");
//        String confirm = sc.nextLine();
//
//        if (confirm.equalsIgnoreCase("y")) {
//            if (menuDAO.deleteMenuItem(id)) {
//                System.out.println("Xóa thành công!");
//            } else {
//                System.out.println("Không tồn tại ID!");
//            }
//        }
//    }
//    public static void searchMenuItem() {
//        Scanner sc = new Scanner(System.in);
//        System.out.print("Nhập tên món: ");
//        String name = sc.nextLine();
//
//        List<MenuItem> list = menuDAO.searchMenuItem(name);
//
//        if (list.isEmpty()) {
//            System.out.println("Không tìm thấy!");
//        } else {
//            for (MenuItem item : list) {
//                System.out.println(item);
//            }
//        }
//    }
//
//}
package page.ManagerMenu;

import dao.itf.MenuItemDAO;
import dao.impl.MenuItemDAOImpl;
import entity.MenuItem;

import java.util.List;
import java.util.Scanner;

public interface PageMenuItemMng {

    static MenuItemDAO menuDAO = new MenuItemDAOImpl();
    static Scanner sc = new Scanner(System.in);

    public static void pa_MenuItemMng() {
        int choice;

        do {
            printMenu();
            choice = inputInt(" Chọn: ");

            switch (choice) {

                case 1:
                    showMenuItems();
                    break;

                case 2:
                    addMenuItem();
                    break;

                case 3:
                    updateMenuItem();
                    break;

                case 4:
                    deleteMenuItem();
                    break;

                case 5:
                    searchMenuItem();
                    break;

                case 0:
                    System.out.println("↩ Quay lại");
                    break;

                default:
                    System.out.println("⚠ Sai lựa chọn!");
            }

        } while (choice != 0);
    }

    // ===== MENU UI =====
    static void printMenu() {
        System.out.println("\n+--------------------------------------------------+");
        System.out.println("|      QUẢN LÝ MENU (MÓN ĂN / ĐỒ UỐNG)            |");
        System.out.println("+-----+--------------------------------------------+");
        System.out.println("|  1  | Hiển thị danh sách món                    |");
        System.out.println("|  2  | Thêm món mới                              |");
        System.out.println("|  3  | Sửa thông tin món                         |");
        System.out.println("|  4  | Xóa món                                   |");
        System.out.println("|  5  | Tìm kiếm món theo tên                     |");
        System.out.println("|  0  | Quay lại                                  |");
        System.out.println("+-----+--------------------------------------------+");
    }

    // ===== HIỂN THỊ TABLE =====
    public static void showMenuItems() {
        List<MenuItem> list = menuDAO.getMenuItems();

        System.out.println("\n+----+----------------------+----------+--------+----------------+");
        System.out.println("| ID | Tên món              | Giá      | Loại   | Trạng thái     |");
        System.out.println("+----+----------------------+----------+--------+----------------+");

        for (MenuItem item : list) {
            System.out.printf("| %-2d | %-20s | %-8.2f | %-6s | %-14s |\n",
                    item.getId(),
                    item.getName(),
                    item.getPrice(),
                    item.getType(),
                    item.getStatus());
        }

        System.out.println("+----+----------------------+----------+--------+----------------+");
    }

    // ===== ADD =====
//    public static void addMenuItem() {
//        System.out.println("\n=== THÊM MÓN ===");
//
//        System.out.print("Tên món: ");
//        String name = sc.nextLine();
//
//        double price = inputDouble("Giá: ");
//
//        System.out.print("Loại (FOOD/DRINK): ");
//        String type = sc.nextLine();
//
//        System.out.print("Số lượng (có thể bỏ trống): ");
//        String stockInput = sc.nextLine();
//
//        Integer stock = stockInput.isEmpty() ? null : Integer.parseInt(stockInput);
//
//        System.out.print("Trạng thái (AVAILABLE/OUT_OF_STOCK): ");
//        String status = sc.nextLine();
//
//        MenuItem item = new MenuItem(name, price, type, stock, status);
//
//        boolean result = menuDAO.createMenuItem(item);
//
//        System.out.println(result ? " Thêm thành công!" : "Thất bại!");
//    }
    public static void addMenuItem() {
        System.out.println("\n=== THÊM MÓN ===");

        String name = inputString("Tên món: ");

        double price;
        while (true) {
            price = inputDouble("Giá: ");
            if (price > 0) break;
            System.out.println(" Giá phải > 0!");
        }

        String type = inputType("Loại (FOOD/DRINK): ");

        Integer stock = inputOptionalInt("Số lượng (Enter để bỏ qua): ");

        String status = inputStatus("Trạng thái (AVAILABLE/OUT_OF_STOCK): ");

        MenuItem item = new MenuItem(name, price, type, stock, status);

        boolean result = menuDAO.createMenuItem(item);

        System.out.println(result ? " Thêm thành công!" : " Thất bại!");
    }
    // ===== UPDATE =====
    public static void updateMenuItem() {
        int id = inputInt("Nhập ID cần sửa: ");

        System.out.print("Tên mới: ");
        String name = sc.nextLine();

        double price = inputDouble("Giá mới: ");

        System.out.print("Loại: ");
        String type = sc.nextLine();

        System.out.print("Stock: ");
        String s = sc.nextLine();
        Integer stock = s.isEmpty() ? null : Integer.parseInt(s);

        System.out.print("Status: ");
        String status = sc.nextLine();

        MenuItem item = new MenuItem(name, price, type, stock, status);
        item.setId(id);

        System.out.println(
                menuDAO.updateMenuItem(item) ? " Sửa thành công!" : " Không tìm thấy ID!"
        );
    }

    // ===== DELETE =====
    public static void deleteMenuItem() {
        int id = inputInt("Nhập ID cần xóa: ");

        System.out.print("Bạn có chắc không? (y/n): ");
        String confirm = sc.nextLine();

        if (confirm.equalsIgnoreCase("y")) {
            System.out.println(
                    menuDAO.deleteMenuItem(id) ? " Xóa thành công!" : " Không tồn tại ID!"
            );
        }
    }

    // ===== SEARCH =====
    public static void searchMenuItem() {
        System.out.print("Nhập tên món: ");
        String name = sc.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Tên món không được để trống!");
            return;
        }

        List<MenuItem> list = menuDAO.searchMenuItem(name);

        if (list.isEmpty()) {
            System.out.println("Không tìm thấy món nào!");
        } else {
            System.out.println("\nKẾT QUẢ TÌM KIẾM:");

            System.out.println("+----+----------------------+----------+--------+----------------+");
            System.out.println("| ID | Tên món              | Giá      | Loại   | Trạng thái     |");
            System.out.println("+----+----------------------+----------+--------+----------------+");

            for (MenuItem item : list) {
                System.out.printf("| %-2d | %-20s | %-8.2f | %-6s | %-14s |\n",
                        item.getId(),
                        item.getName(),
                        item.getPrice(),
                        item.getType(),
                        item.getStatus());
            }

            System.out.println("+----+----------------------+----------+--------+----------------+");
        }
    }

    // ===== VALIDATE =====
    static int inputInt(String msg) {
        while (true) {
            System.out.print(msg);
            String input = sc.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("Không được để trống!");
                continue;
            }

            try {
                return Integer.parseInt(input);
            } catch (Exception e) {
                System.out.println(" Nhập số!");
            }
        }
    }

    static double inputDouble(String msg) {
        while (true) {
            System.out.print(msg);
            String input = sc.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println(" Không được để trống!");
                continue;
            }

            try {
                return Double.parseDouble(input);
            } catch (Exception e) {
                System.out.println(" Nhập số hợp lệ!");
            }
        }
    }
    static String inputString(String msg) {
        while (true) {
            System.out.print(msg);
            String input = sc.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println(" Không được để trống!");
            } else {
                return input;
            }
        }
    }
    static String inputType(String msg) {
        while (true) {
            System.out.print(msg);
            String input = sc.nextLine().trim().toUpperCase();

            if (input.equals("FOOD") || input.equals("DRINK")) {
                return input;
            }

            System.out.println(" Chỉ nhập FOOD hoặc DRINK!");
        }
    }
    static String inputStatus(String msg) {
        while (true) {
            System.out.print(msg);
            String input = sc.nextLine().trim().toUpperCase();

            if (input.equals("AVAILABLE") || input.equals("OUT_OF_STOCK")) {
                return input;
            }

            System.out.println(" Chỉ nhập AVAILABLE hoặc OUT_OF_STOCK!");
        }
    }
    static Integer inputOptionalInt(String msg) {
        while (true) {
            System.out.print(msg);
            String input = sc.nextLine().trim();

            if (input.isEmpty()) return null;

            try {
                int value = Integer.parseInt(input);
                if (value >= 0) return value;

                System.out.println(" Phải >= 0!");
            } catch (Exception e) {
                System.out.println(" Nhập số!");
            }
        }
    }
}