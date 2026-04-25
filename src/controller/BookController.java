package controller;

import dao.AuthorDAO;
import dao.BookDAO;
import model.Author;
import model.Book;
import java.util.List;

public class BookController {

    private final BookDAO   bookDao   = new BookDAO();
    private final AuthorDAO authorDao = new AuthorDAO();

    public boolean createBook(String title, String isbn, int year, int idAuthor) {
        Author author = authorDao.getAuthorById(idAuthor);
        if (author == null) {
            System.out.println("Error: Autor con id=" + idAuthor + " no encontrado.");
            return false;
        }
        Book book = new Book();
        book.setTitle(title);
        book.setIsbn(isbn);
        book.setYear(year);
        book.setAuthor(author);
        return bookDao.addBook(book);
    }

    public List<Book> listBooks() {
        return bookDao.listBooks();
    }

    public Book getBookById(int id) {
        return bookDao.getBookById(id);
    }

    public List<Book> searchBookByTitle(String keyword) {
        return bookDao.searchByTitle(keyword);
    }
}
