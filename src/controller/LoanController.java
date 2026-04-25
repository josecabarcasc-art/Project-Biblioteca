package controller;

import dao.BookDAO;
import dao.LoanDAO;
import dao.UserDAO;
import model.Book;
import model.Loan;
import model.User;

import java.sql.Date;
import java.util.List;

public class LoanController {

    private final LoanDAO loanDao = new LoanDAO();
    private final UserDAO userDao = new UserDAO();
    private final BookDAO bookDao = new BookDAO();

    public boolean createLoan(int idUser, int idBook, String loanDate, String returnDate) {
        User user = userDao.getUserById(idUser);
        Book book = bookDao.getBookById(idBook);

        if (user == null) {
            System.out.println("Error: Usuario con id=" + idUser + " no encontrado.");
            return false;
        }
        if (book == null) {
            System.out.println("Error: Libro con id=" + idBook + " no encontrado.");
            return false;
        }

        Loan loan = new Loan();
        loan.setUser(user);
        loan.setBook(book);
        loan.setLoanDate(Date.valueOf(loanDate));       // formato: "YYYY-MM-DD"
        loan.setReturnDate(Date.valueOf(returnDate));   // formato: "YYYY-MM-DD"

        return loanDao.addLoan(loan);
    }

    public List<Loan> listAllLoans() {
        return loanDao.listLoans();
    }

    public List<Loan> listActiveLoans() {
        return loanDao.listActiveLoans();
    }

    public boolean returnBook(int idLoan) {
        return loanDao.returnBook(idLoan);
    }

    public List<Loan> loanHistoryByUser(int idUser) {
        return loanDao.loanHistoryByUser(idUser);
    }
}
