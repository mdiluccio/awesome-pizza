-- Crea il database se non esiste
IF NOT EXISTS (SELECT * FROM sys.databases WHERE name = 'awesomepizza')
BEGIN
    CREATE DATABASE awesomepizza;
END
GO
USE awesomepizza;
GO

IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'clienti')
BEGIN
-- Tabella clienti
CREATE TABLE clienti (
    id INT IDENTITY(1,1) PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    email VARCHAR(150) UNIQUE,
    telefono VARCHAR(20),
    indirizzo VARCHAR(255)
);
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'pizze')
-- Tabella pizze
CREATE TABLE pizze (
    id INT IDENTITY(1,1) PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    note VARCHAR(255),
    prezzo DECIMAL(6,2) NOT NULL
);
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'ordini')
-- Tabella ordini
CREATE TABLE ordini (
    id INT IDENTITY(1,1) PRIMARY KEY,
    codice_ordine VARCHAR(10),
    id_cliente INT NOT NULL,
    data_ordine DATETIME2 NULL DEFAULT SYSUTCDATETIME(),
    totale DECIMAL(8,2),
    stato  NVARCHAR(50) DEFAULT 'DA_EVADERE',
    FOREIGN KEY (id_cliente) REFERENCES clienti(id)
);
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'ordini_pizze')
-- Tabella ordini_pizze (molti-a-molti tra ordini e pizze)
CREATE TABLE ordini_pizze (
    id INT IDENTITY(1,1) PRIMARY KEY,
    id_ordine INT NOT NULL,
    id_pizza INT NOT NULL,
    quantita INT DEFAULT 1,
    FOREIGN KEY (id_ordine) REFERENCES ordini(id) ON DELETE CASCADE ON UPDATE CASCADE,
    FOREIGN KEY (id_pizza) REFERENCES pizze(id)
);

-- Tabella ingredienti_extra
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'ingredienti_extra')
CREATE TABLE ingredienti_extra (
    id INT IDENTITY(1,1) PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    prezzo DECIMAL(5,2) NOT NULL
);

-- Tabella ordine_pizze_ingredienti_extra (molti-a-molti tra ordini_pizze e ingredienti_extra)
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'ordine_pizze_ingredienti_extra')
CREATE TABLE ordine_pizze_ingredienti_extra (
    id INT IDENTITY(1,1) PRIMARY KEY,
    id_ordine_pizza INT NOT NULL,
    id_ingrediente_extra INT NOT NULL,
    FOREIGN KEY (id_ordine_pizza) REFERENCES ordini_pizze(id) ON DELETE CASCADE ON UPDATE CASCADE,
    FOREIGN KEY (id_ingrediente_extra) REFERENCES ingredienti_extra(id)
);

-- Tabella pagamenti
IF NOT EXISTS (SELECT * FROM sys.tables WHERE name = 'pagamenti')
CREATE TABLE pagamenti (
    id INT IDENTITY(1,1) PRIMARY KEY,
    id_ordine INT NOT NULL,
    data_pagamento DATETIME2 NULL DEFAULT SYSUTCDATETIME(),
    importo DECIMAL(8,2) NOT NULL DEFAULT 1.0,
    metodo VARCHAR(20),
    stato NVARCHAR(50) DEFAULT 'IN_ATTESA',
    FOREIGN KEY (id_ordine) REFERENCES ordini(id) ON DELETE CASCADE ON UPDATE CASCADE
);
END
GO

-- Inserisci i dati iniziali
-- Inserimento clienti
INSERT INTO clienti (nome, email, telefono, indirizzo)
VALUES
('Marco Rossi', 'marco.rossi@example.com', '3451234567', 'Via Roma 12, Torino'),
('Lucia Bianchi', 'lucia.bianchi@example.com', '3479876543', 'Corso Vittorio 45, Torino'),
('Giovanni Verdi', 'giovanni.verdi@example.com', '3398765432', 'Piazza Castello 3, Torino'),
('Francesca Neri', 'francesca.neri@example.com', '3481122334', 'Via Garibaldi 22, Torino'),
('Alessandro Gialli', 'alessandro.gialli@example.com', '3465566778', 'Corso Francia 90, Torino'),
('Sara Blu', 'sara.blu@example.com', '3459988776', 'Via Po 11, Torino'),
('Luca Viola', 'luca.viola@example.com', '3474455667', 'Piazza San Carlo 5, Torino'),
('Elena Rosa', 'elena.rosa@example.com', '3396677889', 'Via Sacchi 8, Torino'),
('Matteo Grigio', 'matteo.grigio@example.com', '3482233445', 'Corso Re Umberto 17, Torino'),
('Chiara Arancio', 'chiara.arancio@example.com', '3463344556', 'Via Mazzini 19, Torino');

-- Inserimento pizze
INSERT INTO pizze (nome, note, prezzo)
VALUES
('Margherita', 'Pomodoro, mozzarella, basilico', 5.50),
('Diavola', 'Pomodoro, mozzarella, salame piccante', 6.50),
('Capricciosa', 'Pomodoro, mozzarella, funghi, prosciutto cotto, carciofi', 7.50),
('Quattro Formaggi', 'Mozzarella, gorgonzola, fontina, parmigiano', 8.00),
('Prosciutto e Funghi', 'Pomodoro, mozzarella, prosciutto cotto, funghi', 7.00),
('Vegetariana', 'Pomodoro, mozzarella, verdure miste', 6.50),
('Tonno e Cipolla', 'Pomodoro, mozzarella, tonno, cipolla', 7.00),
('Hawaiian', 'Pomodoro, mozzarella, prosciutto cotto, ananas', 7.50),
('Marinara', 'Pomodoro, aglio, origano, olio extravergine', 5.00),
('Bufalina', 'Pomodoro, mozzarella di bufala, basilico', 8.50);

INSERT INTO ingredienti_extra (nome, prezzo)
VALUES
('Mozzarella extra', 1.00),
('Prosciutto cotto extra', 1.50),
('Funghi extra', 1.20),
('Carciofi extra', 1.50),
('Olive nere', 0.80),
('Peperoni', 0.90),
('Tonno', 1.50),
('Ananas', 1.20),
('Gorgonzola', 1.50),
('Basilico fresco', 0.50);;
GO