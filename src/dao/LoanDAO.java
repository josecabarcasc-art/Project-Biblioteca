package dao;

import database.ConnectionDB;
import model.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LoanDAO {

    // ─── CREATE ───────────────────────────────────────────────────────────────
    public boolean addLoan(Loan loan) {
        String sql = "INSERT INTO loans (loan_date, return_date, id_user, id_book) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConnectionDB.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDate(1, loan.getLoanDate());
            ps.setDate(2, loan.getReturnDate());
            ps.setInt (3, loan.getUser().getIdUser());
            ps.setInt (4, loan.getBook().getIdBook());
            ps.executeUpdate();
            System.out.println("✔ Préstamo registrado para usuario id=" + loan.getUser().getIdUser());
            return true;

        } catch (SQLException e) {
            System.out.println("Error al registrar préstamo: " + e.getMessage());
            return false;
        }
    }

    // ─── LIST ALL LOANS ───────────────────────────────────────────────────────
    public List<Loan> listLoans() {
        List<Loan> loans = new ArrayList<>();
        String sql =
            "SELECT l.id_loan, l.loan_date, l.return_date, " +
            "       u.id_user, u.name AS user_name, u.email, u.phone, " +
            "       b.id_book, b.title, b.isbn, b.year, " +
            "       a.id_author, a.name AS author_name, a.nationality " +
            "FROM loans l " +
            "JOIN users   u ON l.id_user  = u.id_user " +
            "JOIN books   b ON l.id_book  = b.id_book " +
            "JOIN authors a ON b.id_author = a.id_author";
        try (Connection conn = ConnectionDB.connect();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                loans.add(buildLoan(rs));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar préstamos: " + e.getMessage());
        }
        return loans;
    }

    // ─── LIST ACTIVE LOANS (no return yet or return_date >= today) ────────────
    public List<Loan> listActiveLoans() {
        List<Loan> loans = new ArrayList<>();
        String sql =
            "SELECT l.id_loan, l.loan_date, l.return_date, " +
            "       u.id_user, u.name AS user_name, u.email, u.phone, " +
            "       b.id_book, b.title, b.isbn, b.year, " +
            "       a.id_author, a.name AS author_name, a.nationality " +
            "FROM loans l " +
            "JOIN users   u ON l.id_user  = u.id_user " +
            "JOIN books   b ON l.id_book  = b.id_book " +
            "JOIN authors a ON b.id_author = a.id_author " +
            "WHERE l.return_date >= CURDATE()";
        try (Connection conn = ConnectionDB.connect();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                loans.add(buildLoan(rs));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar préstamos activos: " + e.getMessage());
        }
        return loans;
    }

    // ─── RETURN BOOK (mark as returned by setting return_date = today) ────────
    public boolean returnBook(int idLoan) {
        String sql = "UPDATE loans SET return_date = CURDATE() WHERE id_loan = ?";
        try (Connection conn = ConnectionDB.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idLoan);
            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("✔ Libro devuelto para préstamo id=" + idLoan);
                return true;
            }
        } catch (SQLException e) {
            System.out.println("Error al devolver libro: " + e.getMessage());
        }
        return false;
    }

    // ─── LOAN HISTORY BY USER ─────────────────────────────────────────────────
    public List<Loan> loanHistoryByUser(int idUser) {
        List<Loan> loans = new ArrayList<>();
        String sql =
            "SELECT l.id_loan, l.loan_date, l.return_date, " +
            "       u.id_user, u.name AS user_name, u.email, u.phone, " +
            "       b.id_book, b.title, b.isbn, b.year, " +
            "       a.id_author, a.name AS author_name, a.nationality " +
            "FROM loans l " +
            "JOIN users   u ON l.id_user  = u.id_user " +
            "JOIN books   b ON l.id_book  = b.id_book " +
            "JOIN authors a ON b.id_author = a.id_author " +
            "WHERE l.id_user = ?";
        try (Connection conn = ConnectionDB.connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idUser);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                loans.add(buildLoan(rs));
            }
        } catch (SQLException e) {
            System.out.println("Error al consultar historial: " + e.getMessage());
        }
        return loans;
    }

    // ─── HELPER ───────────────────────────────────────────────────────────────
    private Loan buildLoan(ResultSet rs) throws SQLException {
        Author author = new Author(
            rs.getInt("id_author"),
            rs.getString("author_name"),
            rs.getString("nationality")
        );
        Book book = new Book(
            rs.getInt("id_book"),
            rs.getString("title"),
            rs.getString("isbn"),
            rs.getInt("year"),
            author
        );
        User user = new User(
            rs.getInt("id_user"),
            rs.getString("user_name"),
            rs.getString("email"),
            rs.getString("phone")
        );
        return new Loan(
            rs.getInt("id_loan"),
            rs.getDate("loan_date"),
            rs.getDate("return_date"),
            user,
            book
        );
    }
}
