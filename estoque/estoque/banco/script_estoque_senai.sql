CREATE DATABASE IF NOT EXISTS estoque_senai
  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE estoque_senai;

CREATE TABLE IF NOT EXISTS usuarios (
  id_usuario BIGINT NOT NULL AUTO_INCREMENT,
  nome       VARCHAR(100) NOT NULL,
  login      VARCHAR(50)  NOT NULL,
  senha      VARCHAR(100) NOT NULL,
  PRIMARY KEY (id_usuario),
  UNIQUE KEY uk_usuarios_login (login)
) ENGINE=InnoDB;
