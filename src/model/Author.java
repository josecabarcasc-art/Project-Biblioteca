package model;

public class Author {

    private int    idAuthor;
    private String name;
    private String nationality;

    public Author() {}

    public Author(int idAuthor, String name, String nationality) {
        this.idAuthor     = idAuthor;
        this.name         = name;
        this.nationality  = nationality;
    }

    // Getters y Setters
    public int getIdAuthor()              { return idAuthor; }
    public void setIdAuthor(int id)       { this.idAuthor = id; }

    public String getName()               { return name; }
    public void setName(String name)      { this.name = name; }

    public String getNationality()                  { return nationality; }
    public void setNationality(String nationality)  { this.nationality = nationality; }

    @Override
    public String toString() {
        return name; // Modificado para que el JComboBox muestre solo el nombre
    }
}
