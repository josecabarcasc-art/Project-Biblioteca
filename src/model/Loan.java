package model;

import java.sql.Date;

public class Loan {

    private int    idLoan;
    private Date   loanDate;
    private Date   returnDate;
    private User   user;
    private Book   book;

    public Loan() {}

    public Loan(int idLoan, Date loanDate, Date returnDate, User user, Book book) {
        this.idLoan     = idLoan;
        this.loanDate   = loanDate;
        this.returnDate = returnDate;
        this.user       = user;
        this.book       = book;
    }

    // Getters y Setters
    public int getIdLoan()              { return idLoan; }
    public void setIdLoan(int id)       { this.idLoan = id; }

    public Date getLoanDate()               { return loanDate; }
    public void setLoanDate(Date loanDate)  { this.loanDate = loanDate; }

    public Date getReturnDate()                 { return returnDate; }
    public void setReturnDate(Date returnDate)  { this.returnDate = returnDate; }

    public User getUser()              { return user; }
    public void setUser(User user)     { this.user = user; }

    public Book getBook()              { return book; }
    public void setBook(Book book)     { this.book = book; }

    @Override
    public String toString() {
        String userName = (user != null) ? user.getName() : "N/A";
        String bookTitle = (book != null) ? book.getTitle() : "N/A";
        return "Loan{id=" + idLoan + ", user='" + userName + "', book='" + bookTitle +
               "', loanDate=" + loanDate + ", returnDate=" + returnDate + "}";
    }
}
