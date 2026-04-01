package dao.itf;

import entity.User;

import java.util.List;

public interface UserDAO {
    boolean addUser(User user);
    List<User> getUsers();
    boolean existsByUsername(String username);
    boolean updateUser(User user);
}
