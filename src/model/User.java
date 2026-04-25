package model;

public class User {

    private int    idUser;
    private String name;
    private String email;
    private String phone;

    public User() {}

    public User(int idUser, String name, String email, String phone) {
        this.idUser = idUser;
        this.name   = name;
        this.email  = email;
        this.phone  = phone;
    }

    // Getters y Setters
    public int getIdUser()           { return idUser; }
    public void setIdUser(int id)    { this.idUser = id; }

    public String getName()          { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail()             { return email; }
    public void setEmail(String email)   { this.email = email; }

    public String getPhone()             { return phone; }
    public void setPhone(String phone)   { this.phone = phone; }

    @Override
    public String toString() {
        return name; // Modificado para JComboBox
    }
}
