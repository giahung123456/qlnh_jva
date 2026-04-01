package page;

import dao.itf.OrderItemDAO;
import entity.ChefView;
import entity.OrderItemView;

import java.util.List;
import java.util.Scanner;

public class PageChef {

    static OrderItemDAO itemDAO = new dao.impl.OrderItemDAOImpl();

    public static void pa_chef() {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            printMenu();
            choice = inputNumber(sc, "Chọn: ");

            switch (choice) {

                case 1:
//                    showItems();
                    break;

                case 2:
//                    updateStatus(sc);
                    break;

                case 0:
                    System.out.println("Thoát Chef");
                    break;

                default:
                    System.out.println("Sai lựa chọn!");
            }

        } while (choice != 0);
    }

    // ===== MENU =====
    static void printMenu() {
        System.out.println("\n+----------------------------------------------+");
        System.out.println("|                  CHEF MENU                   |");
        System.out.println("+-----+----------------------------------------+");
        System.out.println("|  1  | Xem danh sách món cần làm             |");
        System.out.println("|  2  | Cập nhật trạng thái món              |");
        System.out.println("|  0  | Thoát                                 |");
        System.out.println("+-----+----------------------------------------+");
    }

    // ===== INPUT =====
    static int inputNumber(Scanner sc, String msg) {
        while (true) {
            try {
                System.out.print(msg);
                return Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Vui lòng nhập số!");
            }
        }
    }
}
