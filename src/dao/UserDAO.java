package dao;

import database.ConnectionDB;
import model.User;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {

    // ─── CREATE ───────────────────────────────────────────────────────────────
    public boolean addUser(User user) {
        String sql = "INSERT INTO users (name, email, phone) VALUES (?, ?, ?)";
        try (Connection conn = ConnectionDB.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPhone());
            ps.executeUpdate();
            System.out.println("✔ Usuario registrado: " + user.getName());
            return true;

        } catch (SQLException e) {
            System.out.println("Error al registrar usuario: " + e.getMessage());
            return false;
        }
    }

    // ─── READ ALL ─────────────────────────────────────────────────────────────
    public List<User> listUsers() {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM users";
        try (Connection conn = ConnectionDB.connect();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                User u = new User(
                    rs.getInt("id_user"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("phone")
                );
                users.add(u);
            }
        } catch (SQLException e) {
            System.out.println("Error al listar usuarios: " + e.getMessage());
        }
        return users;
    }

    // ─── READ BY ID ───────────────────────────────────────────────────────────
    public User getUserById(int id) {
        String sql = "SELECT * FROM users WHERE id_user = ?";
        try (Connection conn = ConnectionDB.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new User(
                    rs.getInt("id_user"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("phone")
                );
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar usuario: " + e.getMessage());
        }
        return null;
    }

    // ─── DELETE ───────────────────────────────────────────────────────────────
    public boolean deleteUser(int id) {
        String sql = "DELETE FROM users WHERE id_user = ?";
        try (Connection conn = ConnectionDB.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("✔ Usuario eliminado con id: " + id);
                return true;
            }
        } catch (SQLException e) {
            System.out.println("Error al eliminar usuario: " + e.getMessage());
        }
        return false;
    }
}
