-- Lo schema del corso: due tabelle, con una chiave esterna.

DROP TABLE IF EXISTS prodotto;
DROP TABLE IF EXISTS categoria;

CREATE TABLE categoria (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    nome        VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE prodotto (
    id           INT AUTO_INCREMENT PRIMARY KEY,
    codice       VARCHAR(20)  NOT NULL UNIQUE,
    nome         VARCHAR(100) NOT NULL,
    prezzo       DECIMAL(10,2) NOT NULL,
    giacenza     INT NOT NULL DEFAULT 0,
    categoria_id INT,
    CONSTRAINT fk_prodotto_categoria FOREIGN KEY (categoria_id) REFERENCES categoria(id)
);

INSERT INTO categoria (nome) VALUES ('COMPUTER'), ('ACCESSORI'), ('AUDIO');

INSERT INTO prodotto (codice, nome, prezzo, giacenza, categoria_id) VALUES
    ('P001', 'Laptop Pro 14',      1249.00, 12, 1),
    ('P002', 'Monitor 27',          319.00, 30, 1),
    ('P003', 'Mouse wireless',       29.50, 150, 2),
    ('P004', 'Tastiera meccanica',   89.90, 45, 2),
    ('P005', 'Cuffie BT',            79.90, 60, 3),
    ('P006', 'Microfono USB',       119.00, 18, 3);
