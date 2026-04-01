package page.ManagerMenu;



import dao.itf.UserDAO;
import dao.impl.UserDAOImpl;
import entity.User;
import entity.Role;
import entity.Status;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

public interface PageUserMng {

    static UserDAO userDAO = new UserDAOImpl();

    static void pa_UserMng() {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n+------------------------------------------+");
            System.out.println("|           QUẢN LÝ NGƯỜI DÙNG             |");
            System.out.println("+-----+------------------------------------+");
            System.out.println("|  1  | Hiển thị danh sách                 |");
            System.out.println("|  2  | Cập nhật người dùng                |");
            System.out.println("|  0  | Thoát                              |");
            System.out.println("+-----+------------------------------------+");
            System.out.print("Chọn: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    showUsers();
                    break;
                case 2:
                    updateUser(sc);
                    break;
                case 3:

                    break;
                case 0:
                    System.out.println("Thoát User Manager!");
                    break;
                default:
                    System.err.println("Sai lựa chọn!");
                    break;
            }

        } while (choice != 0);
    }

    // ================= ADD =================
    static void addUser(Scanner sc) {
        try {
            System.out.println("\n--- THÊM USER ---");

            System.out.print("Username: ");
            String username = sc.nextLine();

            // validate trùng
            if (userDAO.existsByUsername(username)) {

                return;
            }

            System.out.print("Password: ");
            String password = sc.nextLine();

            // validate role
            System.out.print("Role (ADMIN / CUSTOMER / CHEF): ");
            Role role;
            try {
                role = Role.valueOf(sc.nextLine().toUpperCase());
            } catch (Exception e) {
                System.err.println(" Role không hợp lệ!");
                return;
            }

            User user = new User();
            user.setUsername(username);
            user.setPassword(password);
            user.setRole(role);
            user.setStatus(Status.ACTIVE);
            user.setCreatedAt(LocalDateTime.now());

            boolean result = userDAO.addUser(user);

            if (result) {
                System.out.println(" Thêm user thành công!");
            } else {
                System.err.println(" Thêm thất bại!");
            }

        } catch (Exception e) {
            System.err.println(" Lỗi nhập dữ liệu!");
        }
    }

    // ================= SHOW =================
    static void showUsers() {
        List<User> list = userDAO.getUsers();

        System.out.println("\n+----+--------------+----------+----------+---------------------+");
        System.out.println("| ID | Username     | Role     | Status   | Created At          |");
        System.out.println("+----+--------------+----------+----------+---------------------+");

        for (User u : list) {
            System.out.printf("| %-2d | %-12s | %-8s | %-8s | %-19s |\n",
                    u.getId(),
                    u.getUsername(),
                    u.getRole(),
                    u.getStatus(),
                    u.getCreatedAt());
        }

        System.out.println("+----+--------------+----------+----------+---------------------+");
    }

    // ================= UPDATE =================
    static void updateUser(Scanner sc) {
        try {
            System.out.print("Nhập ID user cần update: ");
            int id = Integer.parseInt(sc.nextLine());

            List<User> list = userDAO.getUsers();
            User user = list.stream()
                    .filter(u -> u.getId() == id)
                    .findFirst()
                    .orElse(null);

            if (user == null) {
                System.err.println(" Không tìm thấy user!");
                return;
            }

            System.out.println("Đang sửa: " + user.getUsername());

            System.out.print("Password mới (enter để bỏ qua): ");
            String pass = sc.nextLine();
            if (!pass.isEmpty()) {
                user.setPassword(pass);
            }

            System.out.print("Role mới (ADMIN / CUSTOMER / CHEF): ");
            String roleStr = sc.nextLine();
            if (!roleStr.isEmpty()) {
                try {
                    user.setRole(Role.valueOf(roleStr.toUpperCase()));
                } catch (Exception e) {
                    System.err.println(" Role sai!");
                    return;
                }
            }

            System.out.print("Status (ACTIVE / INACTIVE): ");
            String statusStr = sc.nextLine();
            if (!statusStr.isEmpty()) {
                try {
                    user.setStatus(Status.valueOf(statusStr.toUpperCase()));
                } catch (Exception e) {
                    System.err.println(" Status sai!");
                    return;
                }
            }

            boolean updated=userDAO.updateUser(user);

            if (updated) {
                System.out.println(" Update thành công!");
            } else {
                System.err.println(" Update thất bại!");
            }

        } catch (Exception e) {
            System.err.println(" Lỗi nhập!");
        }
    }


}