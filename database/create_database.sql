-- Script de création de la base de données company_db
-- Exécuter ce script avec MySQL pour créer la base de données

CREATE DATABASE IF NOT EXISTS company_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE company_db;

-- Note: Les tables seront créées automatiquement par Hibernate avec hbm2ddl.auto=update
-- Ce script crée uniquement la base de données

-- Si vous souhaitez créer les tables manuellement, voici la structure :

CREATE TABLE IF NOT EXISTS products (
    ref VARCHAR(255) PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    stock DOUBLE NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS purchases (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    date_p DATE NOT NULL,
    quantity DOUBLE NOT NULL,
    product_ref VARCHAR(255),
    FOREIGN KEY (product_ref) REFERENCES products(ref) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE TABLE IF NOT EXISTS sales (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    date_p DATE NOT NULL,
    quantity DOUBLE NOT NULL,
    product_ref VARCHAR(255),
    FOREIGN KEY (product_ref) REFERENCES products(ref) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
