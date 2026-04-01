package page;

import page.ManagerMenu.PageMenuItemMng;
import page.ManagerMenu.PageTableMng;
import page.ManagerMenu.PageUserMng;

import java.util.Scanner;

public interface PageManager {
   public static void pa_manager(){
        Scanner sc = new Scanner(System.in);
        int choice;
        try {
            do {
                System.out.println("\n+----------------------------------------------+");
                System.out.println("|                 MANAGER MENU                 |");
                System.out.println("+-----+----------------------------------------+");
                System.out.println("|  1  | Quản lý Menu        (Món / Nước)       |");
                System.out.println("|  2  | Quản lý Bàn                           |");
                System.out.println("|  3  | Tìm kiếm món                          |");
                System.out.println("|  4  | Quản lý Người dùng                    |");
                System.out.println("|  5  | Duyệt món theo bàn                    |");
                System.out.println("|  6  | Thống kê / Báo cáo                    |");
                System.out.println("|  0  | Thoát                                 |");
                System.out.println("+-----+----------------------------------------+");
                System.out.print(" Chọn chức năng: ");
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        System.out.println("-> Quản lý Menu");
                        PageMenuItemMng.pa_MenuItemMng();
                        break;
                    case 2:
                        System.out.println("-> Quản lý Bàn");
                        PageTableMng.pa_TableMng();
                        break;
                    case 3:
                        System.out.println("-> Tìm kiếm món");
                        break;
                    case 4:
                        System.out.println("-> Quản lý User");
                        PageUserMng.pa_UserMng();
                        break;
                    case 5:
                        System.out.println("-> Duyệt món theo bàn");
                        break;
                    case 6:
                        System.out.println("-> Thống kê");
                        break;
                    case 0:
                        System.out.println("Thoát Manager");
                        break;
                    default:
                        System.out.println("Sai lựa chọn!");
                        break;
                }

            } while (choice != 0);
        }catch (Exception e){
            e.printStackTrace();
        }

    }
}
