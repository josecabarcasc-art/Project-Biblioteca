package model;

public class Book {

    private int    idBook;
    private String title;
    private String isbn;
    private int    year;
    private Author author;

    public Book() {}

    public Book(int idBook, String title, String isbn, int year, Author author) {
        this.idBook  = idBook;
        this.title   = title;
        this.isbn    = isbn;
        this.year    = year;
        this.author  = author;
    }

    // Getters y Setters
    public int getIdBook()             { return idBook; }
    public void setIdBook(int id)      { this.idBook = id; }

    public String getTitle()               { return title; }
    public void setTitle(String title)     { this.title = title; }

    public String getIsbn()                { return isbn; }
    public void setIsbn(String isbn)       { this.isbn = isbn; }

    public int getYear()                   { return year; }
    public void setYear(int year)          { this.year = year; }

    public Author getAuthor()              { return author; }
    public void setAuthor(Author author)   { this.author = author; }

    @Override
    public String toString() {
        return title; // Modificado para JComboBox
    }
}
