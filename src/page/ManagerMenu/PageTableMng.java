//package page.ManagerMenu;
//
//import dao.impl.TableDAOImpl;
//import dao.itf.TableDAO;
//import entity.DiningTable;
//
//import java.util.List;
//import java.util.Scanner;
//
//public interface PageTableMng {
//    static Scanner sc = new Scanner(System.in);
//    static TableDAO tableDAO = new TableDAOImpl();
//
//    public static void pa_TableMng() {
//        int choice;
//
//        do {
//            System.out.println("\n===== QUẢN LÝ BÀN =====");
//            System.out.println("1. Hiển thị bàn");
//            System.out.println("2. Thêm bàn");
//            System.out.println("3. Sửa bàn");
//            System.out.println("4. Xóa bàn");
//            System.out.println("0. Quay lại");
//
//            choice = Integer.parseInt(sc.nextLine());
//
//            switch (choice) {
//                case 1:
//                    List<DiningTable> list = tableDAO.getTables();
//                    list.forEach(System.out::println);
//                    break;
//
//                case 2:
//                    System.out.print("Số bàn: ");
//                    int number = Integer.parseInt(sc.nextLine());
//
//                    System.out.print("Sức chứa: ");
//                    int cap = Integer.parseInt(sc.nextLine());
//
//                    DiningTable t = new DiningTable(number, cap, "AVAILABLE");
//
//                    System.out.println(
//                            tableDAO.addTable(t) ? " OK" : " Fail"
//                    );
//                    break;
//
//                case 3:
//                    System.out.print("ID: ");
//                    int id = Integer.parseInt(sc.nextLine());
//
//                    System.out.print("Số bàn: ");
//                    int num = Integer.parseInt(sc.nextLine());
//
//                    System.out.print("Sức chứa: ");
//                    int c = Integer.parseInt(sc.nextLine());
//
//                    System.out.print("Status: ");
//                    String st = sc.nextLine();
//
//                    DiningTable t2 = new DiningTable(num, c, st);
//                    t2.setId(id);
//
//                    System.out.println(
//                            tableDAO.updateTable(t2) ? " OK" : "Fail"
//                    );
//                    break;
//
//                case 4:
//                    System.out.print("ID xóa: ");
//                    int delId = Integer.parseInt(sc.nextLine());
//
//                    System.out.println(
//                            tableDAO.deleteTable(delId) ? " OK" : " Fail"
//                    );
//                    break;
//            }
//
//        } while (choice != 0);
//    }
//}
//
package page.ManagerMenu;

import dao.impl.TableDAOImpl;
import dao.itf.TableDAO;
import entity.DiningTable;

import java.util.List;
import java.util.Scanner;

public interface PageTableMng {

    static Scanner sc = new Scanner(System.in);
    static TableDAO tableDAO = new TableDAOImpl();

    public static void pa_TableMng() {
        int choice;

        do {
            printMenu();
            choice = inputNumber(" Chọn: ");

            switch (choice) {

                case 1:
                    List<DiningTable> list = tableDAO.getTables();

                    System.out.println("\n+----+--------+-----------+-------------+");
                    System.out.println("| ID | So ban | Suc chua  | Trang thai  |");
                    System.out.println("+----+--------+-----------+-------------+");

                    for (DiningTable t : list) {
                        System.out.printf("| %-2d | %-6d | %-9d | %-11s |\n",
                                t.getId(),
                                t.getTableNumber(),
                                t.getCapacity(),
                                t.getStatus());
                    }

                    System.out.println("+----+--------+-----------+-------------+");
                    break;

                case 2:
                    int number = inputNumber("Số bàn: ");
                    int cap = inputNumber("Sức chứa: ");

                    DiningTable t = new DiningTable(number, cap, "AVAILABLE");

                    System.out.println(
                            tableDAO.addTable(t) ? " Thêm thành công" : " Thất bại"
                    );
                    break;

                case 3:
                    int id = inputNumber("ID: ");
                    int num = inputNumber("Số bàn: ");
                    int c = inputNumber("Sức chứa: ");

                    System.out.print("Trạng thái: ");
                    String st = sc.nextLine();

                    DiningTable t2 = new DiningTable(num, c, st);
                    t2.setId(id);

                    System.out.println(
                            tableDAO.updateTable(t2) ? " Cập nhật thành công" : " Thất bại"
                    );
                    break;

                case 4:
                    int delId = inputNumber("ID xóa: ");

                    System.out.println(
                            tableDAO.deleteTable(delId) ? " Xóa thành công" : " Thất bại"
                    );
                    break;

                case 0:
                    System.out.println(" Quay lại");
                    break;

                default:
                    System.out.println(" Sai lựa chọn!");
                    break;
            }

        } while (choice != 0);
    }

    // ===== MENU UI =====
    static void printMenu() {
        System.out.println("\n+----------------------------------------------+");
        System.out.println("|               QUẢN LÝ BÀN                    |");
        System.out.println("+-----+----------------------------------------+");
        System.out.println("|  1  | Hiển thị bàn                          |");
        System.out.println("|  2  | Thêm bàn                              |");
        System.out.println("|  3  | Sửa bàn                               |");
        System.out.println("|  4  | Xóa bàn                               |");
        System.out.println("|  0  | Quay lại                              |");
        System.out.println("+-----+----------------------------------------+");
    }

    // ===== VALIDATE INPUT =====
    static int inputNumber(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println(" Vui lòng nhập số!");
            }
        }
    }
}