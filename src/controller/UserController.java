package controller;

import dao.UserDAO;
import model.User;
import java.util.List;

public class UserController {

    private final UserDAO dao = new UserDAO();

    public boolean createUser(String name, String email, String phone) {
        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPhone(phone);
        return dao.addUser(user);
    }

    public List<User> listUsers() {
        return dao.listUsers();
    }

    public User getUserById(int id) {
        return dao.getUserById(id);
    }

    public boolean deleteUser(int id) {
        return dao.deleteUser(id);
    }
}
