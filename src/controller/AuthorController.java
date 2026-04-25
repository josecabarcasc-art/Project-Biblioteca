package controller;

import dao.AuthorDAO;
import model.Author;
import java.util.List;

public class AuthorController {

    private final AuthorDAO dao = new AuthorDAO();

    public boolean createAuthor(String name, String nationality) {
        Author author = new Author();
        author.setName(name);
        author.setNationality(nationality);
        return dao.addAuthor(author);
    }

    public List<Author> listAuthors() {
        return dao.listAuthors();
    }

    public Author getAuthorById(int id) {
        return dao.getAuthorById(id);
    }
}
