# Sistema de Gestión de Biblioteca - Universidad 📚

Una aplicación de escritorio robusta desarrollada en **Java (Swing)** con conexión a **MySQL**, diseñada para gestionar de forma integral los procesos de una biblioteca universitaria.

## 🚀 Características Principales

El sistema cuenta con una interfaz gráfica intuitiva dividida en 4 módulos principales, todos enlazados y validados en tiempo real:

- **👥 Gestión de Usuarios:** Registro y eliminación de usuarios con validaciones estrictas de formato para correos electrónicos (`@dominio.com`) y teléfonos (solo números).
- **✍️ Gestión de Autores:** Registro de autores y nacionalidades, validando rigurosamente que solo se ingresen letras y espacios.
- **📖 Gestión de Libros:** 
  - Catálogo de libros con asociación a los autores mediante listas desplegables dinámicas (`JComboBox`) que se sincronizan con la base de datos.
  - Auto-formateo inteligente de códigos ISBN (separación por guiones automáticos cada 5 dígitos generados mientras el usuario teclea).
  - Buscador integrado para encontrar libros por su título.
- **🤝 Sistema de Préstamos:** Asignación de libros a usuarios de forma rápida mediante selecciones desplegables automatizadas, calculando las fechas límite de entrega y registrando historiales.

## 🛠️ Tecnologías y Herramientas

- **Lenguaje:** Java
- **Interfaz Gráfica:** Java Swing
- **Base de Datos:** MySQL Server
- **Controlador DB:** MySQL Connector/J (JDBC 8.x)
- **Gestor de Compilación:** Ant (Apache NetBeans)

## ⚙️ Configuración e Instalación

### 1. Base de Datos
1. Abre tu gestor de base de datos preferido (MySQL Workbench, DBeaver, phpMyAdmin, etc.).
2. Ejecuta todo el script contenido en el archivo [`database.sql`](database.sql) que está en la raíz del proyecto. Esto creará la base de datos `library` con sus 4 tablas y algunos datos de prueba.
3. Asegúrate de que tu servidor MySQL local esté corriendo en el puerto **3306** y que las credenciales coincidan con las del sistema (usuario: `root` / contraseña: `root`). *(Si usas otras credenciales, cámbialas dentro de `src/database/ConnectionDB.java`)*.

### 2. Proyecto en NetBeans
1. Clona este repositorio en tu equipo local:
   ```bash
   git clone https://github.com/josecabarcasc-art/Project-Biblioteca.git
   ```
2. Abre Apache NetBeans y usa la opción **File -> Open Project** para abrir la carpeta `biblioteca-main`.
3. Haz clic en el botón de **Clean and Build** (el martillo con la escoba) para compilar las dependencias.
4. Ejecuta el proyecto.

---
*Desarrollado con pasión para facilitar la gestión de bibliotecas.*
