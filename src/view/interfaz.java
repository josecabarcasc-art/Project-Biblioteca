package view;

import controller.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.time.LocalDate;
import model.Author;
import model.Book;
import model.User;
import model.Loan;

public class interfaz extends JFrame {

    // Controladores
    AuthorController authorCtrl = new AuthorController();
    BookController bookCtrl = new BookController();
    UserController userCtrl = new UserController();
    LoanController loanCtrl = new LoanController(); // Asegúrate de tener este archivo creado

    // Modelos de tabla
    DefaultTableModel modeloAutores;
    DefaultTableModel modeloLibros;
    DefaultTableModel modeloUsuarios;
    DefaultTableModel modeloPrestamos;
    
    // Componentes compartidos
    JComboBox<Author> cbAuthors = new JComboBox<>();
    JComboBox<Book> cbBooks = new JComboBox<>();
    JComboBox<User> cbUsers = new JComboBox<>();

    public interfaz() {
        setTitle("Sistema de Gestión de Biblioteca - Universidad");
        setSize(800, 600); // Aumenté un poco el ancho para que quepa la tabla bien
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTabbedPane pestañas = new JTabbedPane();

        // 1. PESTAÑA AUTORES
        pestañas.addTab("Autores", crearPanelAutores());

        // 2. PESTAÑA LIBROS
        pestañas.addTab("Libros", crearPanelLibros());

        // 3. PESTAÑA USUARIOS
        pestañas.addTab("Usuarios", crearPanelUsuarios());

        // 4. PESTAÑA PRÉSTAMOS
        pestañas.addTab("Préstamos", crearPanelPrestamos());

        add(pestañas);
        setLocationRelativeTo(null);

        // Cargar datos al iniciar
        listarAutores();
        listarLibros();
        listarUsuarios();
        listarPrestamosActivos();
    }

    // --- DISEÑO PESTAÑA AUTORES ---
    private JPanel crearPanelAutores() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));

        // Formulario a la izquierda
        JPanel form = new JPanel(new GridLayout(3, 2, 5, 5));
        form.setBorder(BorderFactory.createTitledBorder("Registrar Autor"));

        JTextField txtName = new JTextField();
        JTextField txtNac = new JTextField();
        JButton btnSave = new JButton("Guardar Autor");

        form.add(new JLabel("Nombre:"));
        form.add(txtName);
        form.add(new JLabel("Nacionalidad:"));
        form.add(txtNac);
        form.add(new JLabel(""));
        form.add(btnSave);

        // Panel izquierdo para contener el formulario y que no se estire hacia abajo
        JPanel panelIzquierdo = new JPanel(new BorderLayout());
        panelIzquierdo.add(form, BorderLayout.NORTH);

        // Tabla a la derecha/centro
        modeloAutores = new DefaultTableModel(new Object[] { "ID", "Nombre", "Nacionalidad" }, 0);
        JTable tablaAutores = new JTable(modeloAutores);
        JScrollPane scrollTabla = new JScrollPane(tablaAutores);
        scrollTabla.setBorder(BorderFactory.createTitledBorder("Lista de Autores"));

        btnSave.addActionListener(e -> {
            String nombre = txtName.getText().trim();
            String nacion = txtNac.getText().trim();
            
            if (nombre.isEmpty() || nacion.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!nombre.matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+$")) {
                JOptionPane.showMessageDialog(this, "El nombre solo debe contener letras.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!nacion.matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+$")) {
                JOptionPane.showMessageDialog(this, "La nacionalidad solo debe contener letras.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            boolean guardado = authorCtrl.createAuthor(nombre, nacion);
            if (guardado) {
                JOptionPane.showMessageDialog(this, "Autor guardado exitosamente!");
                listarAutores(); // Actualizamos la tabla
                txtName.setText(""); // Limpiamos campos
                txtNac.setText("");
            } else {
                JOptionPane.showMessageDialog(this,
                        "Error al guardar en la base de datos.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Añadimos las partes al panel principal de la pestaña
        panel.add(panelIzquierdo, BorderLayout.WEST);
        panel.add(scrollTabla, BorderLayout.CENTER);

        return panel;
    }

    private void listarAutores() {
        modeloAutores.setRowCount(0);
        cbAuthors.removeAllItems(); // Actualizar combo de libros
        List<Author> lista = authorCtrl.listAuthors();
        if (lista != null) {
            for (Author a : lista) {
                modeloAutores.addRow(new Object[] { a.getIdAuthor(), a.getName(), a.getNationality() });
                cbAuthors.addItem(a);
            }
        }
    }

    // --- DISEÑO PESTAÑA LIBROS ---
    private JPanel crearPanelLibros() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));

        // Formulario a la izquierda
        JPanel form = new JPanel(new GridLayout(5, 2, 5, 5));
        form.setBorder(BorderFactory.createTitledBorder("Registrar Libro"));

        JTextField txtTitle = new JTextField();
        JTextField txtIsbn = new JTextField();
        txtIsbn.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                // Ignorar teclas de borrado y flechas para no interferir con la edición
                int key = evt.getKeyCode();
                if (key == java.awt.event.KeyEvent.VK_BACK_SPACE || key == java.awt.event.KeyEvent.VK_DELETE ||
                    key == java.awt.event.KeyEvent.VK_LEFT || key == java.awt.event.KeyEvent.VK_RIGHT) {
                    return;
                }
                String text = txtIsbn.getText().replaceAll("[^0-9]", ""); // Solo permite números
                StringBuilder formatted = new StringBuilder();
                for (int i = 0; i < text.length(); i++) {
                    if (i > 0 && i % 5 == 0) {
                        formatted.append("-");
                    }
                    formatted.append(text.charAt(i));
                }
                txtIsbn.setText(formatted.toString());
            }
        });
        JTextField txtYear = new JTextField();
        JButton btnSave = new JButton("Registrar Libro");

        form.add(new JLabel("Título:"));
        form.add(txtTitle);
        form.add(new JLabel("ISBN:"));
        form.add(txtIsbn);
        form.add(new JLabel("Año:"));
        form.add(txtYear);
        form.add(new JLabel("Autor:"));
        form.add(cbAuthors);
        form.add(new JLabel(""));
        form.add(btnSave);

        JPanel panelIzquierdo = new JPanel(new BorderLayout());
        panelIzquierdo.add(form, BorderLayout.NORTH);

        // Buscador arriba de la tabla
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JTextField txtSearch = new JTextField(15);
        JButton btnSearch = new JButton("Buscar Título");
        JButton btnReset = new JButton("Ver Todos");
        searchPanel.add(new JLabel("Buscar:"));
        searchPanel.add(txtSearch);
        searchPanel.add(btnSearch);
        searchPanel.add(btnReset);

        // Tabla a la derecha
        modeloLibros = new DefaultTableModel(new Object[] { "ID", "Título", "ISBN", "Año", "Autor ID" }, 0);
        JTable tablaLibros = new JTable(modeloLibros);
        JScrollPane scrollTabla = new JScrollPane(tablaLibros);

        JPanel panelDerecho = new JPanel(new BorderLayout());
        panelDerecho.setBorder(BorderFactory.createTitledBorder("Lista de Libros"));
        panelDerecho.add(searchPanel, BorderLayout.NORTH);
        panelDerecho.add(scrollTabla, BorderLayout.CENTER);

        // Acciones
        btnSave.addActionListener(e -> {
            String titulo = txtTitle.getText().trim();
            String isbn = txtIsbn.getText().trim();
            String yearStr = txtYear.getText().trim();

            if (titulo.isEmpty() || isbn.isEmpty() || yearStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Todos los campos de texto son obligatorios.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!yearStr.matches("^\\d+$")) {
                JOptionPane.showMessageDialog(this, "El año solo debe contener números.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                Author autorSeleccionado = (Author) cbAuthors.getSelectedItem();
                if (autorSeleccionado == null) {
                    JOptionPane.showMessageDialog(this, "Debe seleccionar un autor.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                boolean exito = bookCtrl.createBook(titulo, isbn,
                        Integer.parseInt(yearStr), autorSeleccionado.getIdAuthor());
                if (exito) {
                    JOptionPane.showMessageDialog(this, "Libro guardado exitosamente");
                    listarLibros();
                    txtTitle.setText("");
                    txtIsbn.setText("");
                    txtYear.setText("");
                    if(cbAuthors.getItemCount() > 0) cbAuthors.setSelectedIndex(0);
                } else {
                    JOptionPane.showMessageDialog(this, "Error al guardar el libro.", "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "El Año debe ser numérico.", "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        btnSearch.addActionListener(e -> {
            String keyword = txtSearch.getText();
            if (!keyword.isEmpty()) {
                List<Book> filtrados = bookCtrl.searchBookByTitle(keyword);
                llenarTablaLibros(filtrados);
            }
        });

        btnReset.addActionListener(e -> {
            txtSearch.setText("");
            listarLibros();
        });

        panel.add(panelIzquierdo, BorderLayout.WEST);
        panel.add(panelDerecho, BorderLayout.CENTER);
        return panel;
    }

    private void listarLibros() {
        cbBooks.removeAllItems();
        List<Book> lista = bookCtrl.listBooks();
        if (lista != null) {
            for (Book b : lista) {
                cbBooks.addItem(b);
            }
        }
        llenarTablaLibros(lista);
    }

    private void llenarTablaLibros(List<Book> lista) {
        modeloLibros.setRowCount(0);
        if (lista != null) {
            for (Book b : lista) {
                int idAutor = (b.getAuthor() != null) ? b.getAuthor().getIdAuthor() : 0;
                modeloLibros.addRow(new Object[] { b.getIdBook(), b.getTitle(), b.getIsbn(), b.getYear(), idAutor });
            }
        }
    }

    // --- DISEÑO PESTAÑA USUARIOS ---
    private JPanel crearPanelUsuarios() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));

        // Formulario a la izquierda
        JPanel form = new JPanel(new GridLayout(4, 2, 5, 5));
        form.setBorder(BorderFactory.createTitledBorder("Gestión de Usuarios"));

        JTextField txtUName = new JTextField();
        JTextField txtUEmail = new JTextField();
        JTextField txtUPhone = new JTextField();
        JButton btnSaveU = new JButton("Registrar Usuario");

        form.add(new JLabel("Nombre:"));
        form.add(txtUName);
        form.add(new JLabel("Email:"));
        form.add(txtUEmail);
        form.add(new JLabel("Teléfono:"));
        form.add(txtUPhone);
        form.add(new JLabel(""));
        form.add(btnSaveU);

        JPanel panelIzquierdo = new JPanel(new BorderLayout());
        panelIzquierdo.add(form, BorderLayout.NORTH);

        // Tabla a la derecha
        modeloUsuarios = new DefaultTableModel(new Object[] { "ID", "Nombre", "Email", "Teléfono" }, 0);
        JTable tablaUsuarios = new JTable(modeloUsuarios);
        JScrollPane scrollTabla = new JScrollPane(tablaUsuarios);
        scrollTabla.setBorder(BorderFactory.createTitledBorder("Lista de Usuarios"));

        JButton btnDeleteU = new JButton("Eliminar Usuario Seleccionado");
        btnDeleteU.setBackground(new Color(255, 100, 100));

        JPanel panelDerecho = new JPanel(new BorderLayout());
        panelDerecho.add(scrollTabla, BorderLayout.CENTER);
        panelDerecho.add(btnDeleteU, BorderLayout.SOUTH);

        // Acciones
        btnSaveU.addActionListener(e -> {
            String name = txtUName.getText().trim();
            String email = txtUEmail.getText().trim();
            String phone = txtUPhone.getText().trim();

            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "El nombre no puede estar vacío.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!name.matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+$")) {
                JOptionPane.showMessageDialog(this, "El nombre solo debe contener letras.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!email.isEmpty() && !email.matches("^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$")) {
                JOptionPane.showMessageDialog(this, "El correo electrónico no tiene un formato válido (ej. correo@dominio.com).", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!phone.isEmpty() && !phone.matches("^\\d+$")) {
                JOptionPane.showMessageDialog(this, "El teléfono solo debe contener números.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            boolean exito = userCtrl.createUser(name, email, phone);
            if (exito) {
                JOptionPane.showMessageDialog(this, "Usuario guardado exitosamente");
                listarUsuarios();
                txtUName.setText("");
                txtUEmail.setText("");
                txtUPhone.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Error al guardar usuario", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnDeleteU.addActionListener(e -> {
            int fila = tablaUsuarios.getSelectedRow();
            if (fila >= 0) {
                int idUser = (int) modeloUsuarios.getValueAt(fila, 0);
                int confirm = JOptionPane.showConfirmDialog(this, "¿Seguro que deseas eliminar este usuario?",
                        "Confirmar", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    boolean exito = userCtrl.deleteUser(idUser);
                    if (exito) {
                        JOptionPane.showMessageDialog(this, "Usuario eliminado");
                        listarUsuarios();
                    } else {
                        JOptionPane.showMessageDialog(this, "No se pudo eliminar el usuario", "Error",
                                JOptionPane.ERROR_MESSAGE);
                    }
                }
            } else {
                JOptionPane.showMessageDialog(this, "Selecciona un usuario de la tabla para eliminarlo");
            }
        });

        panel.add(panelIzquierdo, BorderLayout.WEST);
        panel.add(panelDerecho, BorderLayout.CENTER);
        return panel;
    }

    private void listarUsuarios() {
        modeloUsuarios.setRowCount(0);
        cbUsers.removeAllItems();
        List<User> lista = userCtrl.listUsers();
        if (lista != null) {
            for (User u : lista) {
                modeloUsuarios.addRow(new Object[] { u.getIdUser(), u.getName(), u.getEmail(), u.getPhone() });
                cbUsers.addItem(u);
            }
        }
    }

    // --- DISEÑO PESTAÑA PRÉSTAMOS ---
    private JPanel crearPanelPrestamos() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        JPanel form = new JPanel(new GridLayout(3, 2, 5, 5));
        form.setBorder(BorderFactory.createTitledBorder("Registrar Préstamo"));

        JButton btnLoan = new JButton("Realizar Préstamo");

        form.add(new JLabel("Libro:"));
        form.add(cbBooks);
        form.add(new JLabel("Usuario:"));
        form.add(cbUsers);
        form.add(new JLabel(""));
        form.add(btnLoan);

        // Tabla para historial y botones de acción
        modeloPrestamos = new DefaultTableModel(new Object[] { "ID Préstamo", "ID Libro", "Libro", "ID Usuario",
                "Usuario", "Fecha Préstamo", "Fecha Devolución" }, 0);
        JTable tabla = new JTable(modeloPrestamos);
        JScrollPane scrollTabla = new JScrollPane(tabla);
        scrollTabla.setBorder(BorderFactory.createTitledBorder("Préstamos Activos"));

        JButton btnReturn = new JButton("Devolver Libro Seleccionado");
        btnReturn.setBackground(new Color(255, 200, 200));

        JPanel panelSur = new JPanel();
        panelSur.add(btnReturn);

        btnLoan.addActionListener(e -> {
            Book libroSeleccionado = (Book) cbBooks.getSelectedItem();
            User usuarioSeleccionado = (User) cbUsers.getSelectedItem();

            if (libroSeleccionado == null || usuarioSeleccionado == null) {
                JOptionPane.showMessageDialog(this, "Debe seleccionar un libro y un usuario.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            int idBook = libroSeleccionado.getIdBook();
            int idUser = usuarioSeleccionado.getIdUser();

            String fechaPrestamo = LocalDate.now().toString();
            String fechaDevolucion = LocalDate.now().plusDays(7).toString();

            boolean exito = loanCtrl.createLoan(idUser, idBook, fechaPrestamo, fechaDevolucion);
            if (exito) {
                JOptionPane.showMessageDialog(this,
                        "Préstamo registrado exitosamente\nFecha límite de devolución: " + fechaDevolucion);
                listarPrestamosActivos();
                if(cbBooks.getItemCount() > 0) cbBooks.setSelectedIndex(0);
                if(cbUsers.getItemCount() > 0) cbUsers.setSelectedIndex(0);
            } else {
                JOptionPane.showMessageDialog(this, "Error al registrar el préstamo en la base de datos.", "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        btnReturn.addActionListener(e -> {
            int fila = tabla.getSelectedRow();
            if (fila >= 0) {
                int idLoan = (int) modeloPrestamos.getValueAt(fila, 0);
                boolean exito = loanCtrl.returnBook(idLoan);
                if (exito) {
                    JOptionPane.showMessageDialog(this, "Libro devuelto exitosamente");
                    listarPrestamosActivos();
                } else {
                    JOptionPane.showMessageDialog(this, "Error al devolver el libro.", "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Selecciona un préstamo activo de la tabla.");
            }
        });

        panel.add(form, BorderLayout.NORTH);
        panel.add(scrollTabla, BorderLayout.CENTER);
        panel.add(panelSur, BorderLayout.SOUTH);
        return panel;
    }

    private void listarPrestamosActivos() {
        modeloPrestamos.setRowCount(0);
        List<Loan> lista = loanCtrl.listActiveLoans();
        if (lista != null) {
            for (Loan l : lista) {
                int idLibro = (l.getBook() != null) ? l.getBook().getIdBook() : 0;
                String titulo = (l.getBook() != null) ? l.getBook().getTitle() : "N/A";
                int idUser = (l.getUser() != null) ? l.getUser().getIdUser() : 0;
                String nombreUser = (l.getUser() != null) ? l.getUser().getName() : "N/A";

                modeloPrestamos.addRow(new Object[] {
                        l.getIdLoan(),
                        idLibro, titulo,
                        idUser, nombreUser,
                        l.getLoanDate(), l.getReturnDate()
                });
            }
        }
    }

    public static void main(String[] args) {
        // Estilo visual del sistema operativo
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
        }
        new interfaz().setVisible(true);
    }
}