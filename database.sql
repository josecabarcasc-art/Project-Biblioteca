-- ============================================================
--  SCRIPT DE BASE DE DATOS - SISTEMA DE BIBLIOTECA
--  Ejecutar en MySQL / phpMyAdmin / DBeaver
-- ============================================================

CREATE DATABASE IF NOT EXISTS library
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE library;

-- ─── TABLA USERS ────────────────────────────────────────────
CREATE TABLE IF NOT EXISTS users (
    id_user INT         PRIMARY KEY AUTO_INCREMENT,
    name    VARCHAR(100) NOT NULL,
    email   VARCHAR(100),
    phone   VARCHAR(20)
);

-- ─── TABLA AUTHORS ──────────────────────────────────────────
CREATE TABLE IF NOT EXISTS authors (
    id_author   INT         PRIMARY KEY AUTO_INCREMENT,
    name        VARCHAR(100) NOT NULL,
    nationality VARCHAR(50)
);

-- ─── TABLA BOOKS ────────────────────────────────────────────
CREATE TABLE IF NOT EXISTS books (
    id_book   INT          PRIMARY KEY AUTO_INCREMENT,
    title     VARCHAR(150) NOT NULL,
    isbn      VARCHAR(20),
    year      INT,
    id_author INT,
    FOREIGN KEY (id_author) REFERENCES authors(id_author)
        ON DELETE SET NULL
        ON UPDATE CASCADE
);

-- ─── TABLA LOANS ────────────────────────────────────────────
CREATE TABLE IF NOT EXISTS loans (
    id_loan     INT  PRIMARY KEY AUTO_INCREMENT,
    loan_date   DATE NOT NULL,
    return_date DATE NOT NULL,
    id_user     INT,
    id_book     INT,
    FOREIGN KEY (id_user) REFERENCES users(id_user)
        ON DELETE CASCADE
        ON UPDATE CASCADE,
    FOREIGN KEY (id_book) REFERENCES books(id_book)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);

-- ─── DATOS DE PRUEBA (opcional) ─────────────────────────────
-- INSERT INTO authors (name, nationality) VALUES ('Gabriel García Márquez', 'Colombiana');
-- INSERT INTO books   (title, isbn, year, id_author) VALUES ('Cien años de soledad', '978-0307474728', 1967, 1);
-- INSERT INTO users   (name, email, phone) VALUES ('Carlos Pérez', 'carlos@email.com', '3001234567');
-- INSERT INTO loans   (loan_date, return_date, id_user, id_book) VALUES ('2026-04-01', '2026-04-15', 1, 1);
