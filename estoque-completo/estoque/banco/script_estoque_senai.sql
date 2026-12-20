CREATE DATABASE IF NOT EXISTS estoque_senai
  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE estoque_senai;

CREATE TABLE IF NOT EXISTS usuarios (
  id_usuario BIGINT       NOT NULL AUTO_INCREMENT,
  nome       VARCHAR(100) NOT NULL,
  login      VARCHAR(50)  NOT NULL,
  senha      VARCHAR(100) NOT NULL,
  PRIMARY KEY (id_usuario),
  UNIQUE KEY uk_usuarios_login (login)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS categorias (
  id_categoria BIGINT       NOT NULL AUTO_INCREMENT,
  nome         VARCHAR(100) NOT NULL,
  descricao    VARCHAR(255) NULL,
  PRIMARY KEY (id_categoria)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS produtos (
  id_produto   BIGINT         NOT NULL AUTO_INCREMENT,
  nome         VARCHAR(150)   NOT NULL,
  quantidade   INT            NOT NULL DEFAULT 0,
  preco        DECIMAL(12,2)  NOT NULL,
  id_categoria BIGINT         NOT NULL,
  id_usuario   BIGINT         NOT NULL,
  PRIMARY KEY (id_produto),
  CONSTRAINT ck_produtos_quantidade CHECK (quantidade >= 0),
  CONSTRAINT ck_produtos_preco      CHECK (preco > 0),
  CONSTRAINT fk_produtos_categoria FOREIGN KEY (id_categoria)
    REFERENCES categorias (id_categoria),
  CONSTRAINT fk_produtos_usuario FOREIGN KEY (id_usuario)
    REFERENCES usuarios (id_usuario),
  INDEX idx_produtos_nome (nome)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS movimentacoes (
  id_movimentacao BIGINT      NOT NULL AUTO_INCREMENT,
  tipo            VARCHAR(10) NOT NULL,
  quantidade      INT         NOT NULL,
  data_hora       DATETIME    NOT NULL,
  id_produto      BIGINT      NOT NULL,
  id_usuario      BIGINT      NOT NULL,
  PRIMARY KEY (id_movimentacao),
  CONSTRAINT ck_mov_tipo       CHECK (tipo IN ('ENTRADA', 'SAIDA')),
  CONSTRAINT ck_mov_quantidade CHECK (quantidade > 0),
  CONSTRAINT fk_mov_produto FOREIGN KEY (id_produto)
    REFERENCES produtos (id_produto),
  CONSTRAINT fk_mov_usuario FOREIGN KEY (id_usuario)
    REFERENCES usuarios (id_usuario),
  INDEX idx_mov_data (data_hora)
) ENGINE=InnoDB;
