package dao;

import database.ConnectionDB;
import model.Author;
import model.Book;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {

    // ─── CREATE ───────────────────────────────────────────────────────────────
    public boolean addBook(Book book) {
        String sql = "INSERT INTO books (title, isbn, year, id_author) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConnectionDB.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, book.getTitle());
            ps.setString(2, book.getIsbn());
            ps.setInt   (3, book.getYear());
            ps.setInt   (4, book.getAuthor().getIdAuthor());
            ps.executeUpdate();
            System.out.println("✔ Libro registrado: " + book.getTitle());
            return true;

        } catch (SQLException e) {
            System.out.println("Error al registrar libro: " + e.getMessage());
            return false;
        }
    }

    // ─── READ ALL ─────────────────────────────────────────────────────────────
    public List<Book> listBooks() {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT b.*, a.id_author, a.name AS author_name, a.nationality " +
                     "FROM books b " +
                     "JOIN authors a ON b.id_author = a.id_author";
        try (Connection conn = ConnectionDB.connect();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Author author = new Author(
                    rs.getInt("id_author"),
                    rs.getString("author_name"),
                    rs.getString("nationality")
                );
                books.add(new Book(
                    rs.getInt("id_book"),
                    rs.getString("title"),
                    rs.getString("isbn"),
                    rs.getInt("year"),
                    author
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar libros: " + e.getMessage());
        }
        return books;
    }

    // ─── READ BY ID ───────────────────────────────────────────────────────────
    public Book getBookById(int id) {
        String sql = "SELECT b.*, a.id_author, a.name AS author_name, a.nationality " +
                     "FROM books b " +
                     "JOIN authors a ON b.id_author = a.id_author " +
                     "WHERE b.id_book = ?";
        try (Connection conn = ConnectionDB.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Author author = new Author(
                    rs.getInt("id_author"),
                    rs.getString("author_name"),
                    rs.getString("nationality")
                );
                return new Book(
                    rs.getInt("id_book"),
                    rs.getString("title"),
                    rs.getString("isbn"),
                    rs.getInt("year"),
                    author
                );
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar libro: " + e.getMessage());
        }
        return null;
    }

    // ─── SEARCH BY TITLE ──────────────────────────────────────────────────────
    public List<Book> searchByTitle(String keyword) {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT b.*, a.id_author, a.name AS author_name, a.nationality " +
                     "FROM books b " +
                     "JOIN authors a ON b.id_author = a.id_author " +
                     "WHERE b.title LIKE ?";
        try (Connection conn = ConnectionDB.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Author author = new Author(
                    rs.getInt("id_author"),
                    rs.getString("author_name"),
                    rs.getString("nationality")
                );
                books.add(new Book(
                    rs.getInt("id_book"),
                    rs.getString("title"),
                    rs.getString("isbn"),
                    rs.getInt("year"),
                    author
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar libros: " + e.getMessage());
        }
        return books;
    }
}
