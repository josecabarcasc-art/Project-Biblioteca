package dao;

import database.ConnectionDB;
import model.Author;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AuthorDAO {

    // ─── CREATE ───────────────────────────────────────────────────────────────
    public boolean addAuthor(Author author) {
        String sql = "INSERT INTO authors (name, nationality) VALUES (?, ?)";
        Connection conn = ConnectionDB.connect();
        if (conn == null) {
            System.out.println("Error: No se pudo conectar a la base de datos.");
            return false;
        }

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, author.getName());
            ps.setString(2, author.getNationality());
            ps.executeUpdate();
            System.out.println("✔ Autor registrado: " + author.getName());
            return true;
        } catch (SQLException e) {
            System.out.println("Error al registrar autor: " + e.getMessage());
            return false;
        } finally {
            try { conn.close(); } catch (SQLException ex) { }
        }
    }

    // ─── READ ALL ─────────────────────────────────────────────────────────────
    public List<Author> listAuthors() {
        List<Author> authors = new ArrayList<>();
        String sql = "SELECT * FROM authors";
        try (Connection conn = ConnectionDB.connect();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                authors.add(new Author(
                    rs.getInt("id_author"),
                    rs.getString("name"),
                    rs.getString("nationality")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar autores: " + e.getMessage());
        }
        return authors;
    }

    // ─── READ BY ID ───────────────────────────────────────────────────────────
    public Author getAuthorById(int id) {
        String sql = "SELECT * FROM authors WHERE id_author = ?";
        try (Connection conn = ConnectionDB.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Author(
                    rs.getInt("id_author"),
                    rs.getString("name"),
                    rs.getString("nationality")
                );
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar autor: " + e.getMessage());
        }
        return null;
    }
}
