package test;

import controller.*;
import model.*;
import java.util.List;

/**
 * Clase de prueba para verificar todas las funcionalidades del sistema.
 * Ejecutar desde NetBeans: clic derecho → Run File
 *
 * REQUISITO: Tener la base de datos creada con el script database.sql
 */
public class TestService {

    static AuthorController authorCtrl = new AuthorController();
    static BookController   bookCtrl   = new BookController();
    static UserController   userCtrl   = new UserController();
    static LoanController   loanCtrl   = new LoanController();

    public static void main(String[] args) {

        separator("SISTEMA DE BIBLIOTECA - PRUEBAS");

        // ── 1. Registrar autor ─────────────────────────────────────────────
        separator("1. REGISTRAR AUTOR");
        authorCtrl.createAuthor("Gabriel García Márquez", "Colombiana");
        authorCtrl.createAuthor("Isabel Allende",         "Chilena");

        // ── 2. Listar autores ──────────────────────────────────────────────
        separator("2. LISTAR AUTORES");
        List<Author> authors = authorCtrl.listAuthors();
        for (Author a : authors) System.out.println(a);

        // ── 3. Registrar usuario ───────────────────────────────────────────
        separator("3. REGISTRAR USUARIO");
        userCtrl.createUser("Carlos Pérez", "carlos@email.com", "3001234567");
        userCtrl.createUser("Ana López",    "ana@email.com",    "3019876543");

        // ── 4. Listar usuarios ─────────────────────────────────────────────
        separator("4. LISTAR USUARIOS");
        List<User> users = userCtrl.listUsers();
        for (User u : users) System.out.println(u);

        // ── 5. Registrar libro ─────────────────────────────────────────────
        separator("5. REGISTRAR LIBRO");
        // Usamos el id del primer autor disponible
        if (!authors.isEmpty()) {
            int idAuthor = authors.get(0).getIdAuthor();
            bookCtrl.createBook("Cien años de soledad", "978-0307474728", 1967, idAuthor);
            bookCtrl.createBook("El amor en los tiempos del cólera", "978-0307389732", 1985, idAuthor);
        }
        if (authors.size() > 1) {
            int idAuthor2 = authors.get(1).getIdAuthor();
            bookCtrl.createBook("La casa de los espíritus", "978-1501117015", 1982, idAuthor2);
        }

        // ── 6. Buscar libro por título ─────────────────────────────────────
        separator("6. BUSCAR LIBRO POR TÍTULO: 'amor'");
        List<Book> found = bookCtrl.searchBookByTitle("amor");
        for (Book b : found) System.out.println(b);

        // ── 7. Listar libros ───────────────────────────────────────────────
        separator("7. LISTAR LIBROS");
        List<Book> books = bookCtrl.listBooks();
        for (Book b : books) System.out.println(b);

        // ── 8. Registrar préstamo ──────────────────────────────────────────
        separator("8. REGISTRAR PRÉSTAMO");
        if (!users.isEmpty() && !books.isEmpty()) {
            int idUser = users.get(0).getIdUser();
            int idBook = books.get(0).getIdBook();
            loanCtrl.createLoan(idUser, idBook, "2026-04-01", "2026-04-15");
        }
        if (users.size() > 1 && books.size() > 1) {
            int idUser2 = users.get(1).getIdUser();
            int idBook2 = books.get(1).getIdBook();
            loanCtrl.createLoan(idUser2, idBook2, "2026-04-05", "2026-04-20");
        }

        // ── 9. Listar todos los préstamos ──────────────────────────────────
        separator("9. HISTORIAL COMPLETO DE PRÉSTAMOS");
        List<Loan> allLoans = loanCtrl.listAllLoans();
        for (Loan l : allLoans) System.out.println(l);

        // ── 10. Préstamos activos ──────────────────────────────────────────
        separator("10. PRÉSTAMOS ACTIVOS");
        List<Loan> active = loanCtrl.listActiveLoans();
        System.out.println("Total activos: " + active.size());
        for (Loan l : active) System.out.println(l);

        // ── 11. Devolver libro ─────────────────────────────────────────────
        separator("11. DEVOLVER LIBRO");
        if (!allLoans.isEmpty()) {
            int idLoan = allLoans.get(0).getIdLoan();
            loanCtrl.returnBook(idLoan);
        }

        // ── 12. Historial por usuario ──────────────────────────────────────
        separator("12. HISTORIAL POR USUARIO");
        if (!users.isEmpty()) {
            int idUser = users.get(0).getIdUser();
            List<Loan> history = loanCtrl.loanHistoryByUser(idUser);
            System.out.println("Préstamos del usuario id=" + idUser + ":");
            for (Loan l : history) System.out.println(l);
        }

        // ── 13. Eliminar usuario ───────────────────────────────────────────
        // (comentado para no borrar datos en cada ejecución)
        // separator("13. ELIMINAR USUARIO");
        // userCtrl.deleteUser(1);

        separator("FIN DE PRUEBAS");
    }

    private static void separator(String title) {
        System.out.println("\n══════════════════════════════════════════");
        System.out.println("  " + title);
        System.out.println("══════════════════════════════════════════");
    }
}
