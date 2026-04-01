package test;

import dao.itf.UserDAO;
import dao.impl.UserDAOImpl;
import entity.Role;
import entity.Status;
import entity.User;

import page.PageChef;
import page.PageCustomer;
import page.PageManager;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

public class AuthService {

    static Scanner sc = new Scanner(System.in);
    static UserDAO userDAO = new UserDAOImpl();

    public static void main(String[] args) {
        try {
            while (true) {
                System.out.println("\n+--------------------------------------+");
                System.out.println("|     HỆ THỐNG QUẢN LÝ NHÀ HÀNG        |");
                System.out.println("+--------------------------------------+");
                System.out.println("| STT | Chức năng                      |");
                System.out.println("+-----+--------------------------------+");
                System.out.printf("| %-3s | %-30s |\n", "1", "Đăng ký");
                System.out.printf("| %-3s | %-30s |\n", "2", "Đăng nhập");

                System.out.printf("| %-3s | %-30s |\n", "0", "Thoát");
                System.out.println("+-----+--------------------------------+");

                System.out.print(" Chọn: ");
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        register();
                        break;
                    case 2:
                        login();

                        break;

                    case 0:
                        System.out.println("Bye!");
                        return;
                    default:
                        System.out.println("Sai lựa chọn!");
                        break;
                }
            }
        }catch(Exception e){
            e.printStackTrace();
        }

    }

    // ================= REGISTER =================
    public static void register() {
        System.out.println("\n=== ĐĂNG KÝ ===");

        System.out.print("Username: ");
        String username = sc.nextLine();
        if (userDAO.existsByUsername(username)) {
            System.err.println(" Username đã tồn tại!");
            return;
        }
        System.out.print("Password: ");
        String password = sc.nextLine();

        System.out.print("Role (CUSTOMER / CHEF / MANAGER): ");
        Role role;

        while (true) {
            System.out.print("Role (CUSTOMER / CHEF): ");
            String input = sc.nextLine().trim().toUpperCase();

            //  Không cho chọn MANAGER
            if (input.equals("MANAGER")) {
                System.out.println("Không thể đăng ký tài khoản MANAGER!");
                continue;
            }

            try {
                role = Role.valueOf(input);
                break;
            } catch (Exception e) {
                System.err.println("Role không hợp lệ! Chỉ được nhập CUSTOMER hoặc CHEF.");
            }
        }

        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setRole(role);
        user.setStatus(Status.ACTIVE);
        user.setCreatedAt(LocalDateTime.now());

        boolean result = userDAO.addUser(user);

        if (result) {
            System.out.println("Đăng ký thành công!");
        } else {
            System.err.println("Đăng ký thất bại!");

        }
    }

    // ================= LOGIN =================
    public static void login() {
        System.out.println("\n=== ĐĂNG NHẬP ===");

        while (true) {
            System.out.print("Username: ");
            String username = sc.nextLine();
            if(!userDAO.existsByUsername(username)){
                System.err.println("tài khoản không tồn tại");
                return;
            }
            System.out.print("Password: ");
            String password = sc.nextLine();

            List<User> users = userDAO.getUsers();

            User foundUser = null;

            // 🔍 tìm user theo username
            for (User user : users) {
                if (user.getUsername().equals(username)) {
                    foundUser = user;
                    break;
                }
            }



            // ❌ password sai
            if (!foundUser.getPassword().equals(password)) {
                System.out.println("\n!!!!!!!!!!!!!! Mật khẩu không đúng!!!!!!!!!!!!!!!!!!!!\n");

                continue;
            }

            // ❌ bị khóa
            if (foundUser.getStatus() == Status.BANNED) {
                System.out.println("\n Tài khoản bị khóa!\n");
                return;
            }

            // ✅ đăng nhập thành công
            System.out.println("Đăng nhập thành công!");
            System.out.println("Xin chào: " + foundUser.getUsername());
            System.out.println("Role: " + foundUser.getRole());

            // 👉 phân quyền
            switch (foundUser.getRole()) {
                case MANAGER:
                    PageManager.pa_manager();
                    break;
                case CHEF:
                    PageChef.pa_chef();
                    break;
                case CUSTOMER:
                    PageCustomer.pa_customer();
                    break;
            }

            return;
        }
    }

    // ================= SHOW USERS =================
    public static void showUsers() {
        List<User> users = userDAO.getUsers();

        System.out.println("\n=== DANH SÁCH USER ===");
        for (User user : users) {
            System.out.println(user);
        }
    }
}