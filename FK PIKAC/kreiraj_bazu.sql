-- KREIRANJE BAZE I SVIH TABELA
-- Pokreni ovo u phpMyAdmin (tab SQL) ili MySQL konzoli

CREATE DATABASE IF NOT EXISTS fudbalski_klubovi 
    DEFAULT CHARACTER SET utf8mb4 
    COLLATE utf8mb4_unicode_ci;

USE fudbalski_klubovi;

-- Drzava
CREATE TABLE Drzava (
    DrzavaID INT PRIMARY KEY AUTO_INCREMENT,
    Naziv VARCHAR(100) NOT NULL
);

-- Grad
CREATE TABLE Grad (
    GradID INT PRIMARY KEY AUTO_INCREMENT,
    Grad VARCHAR(100) NOT NULL,
    PozivniBroj VARCHAR(20),
    PostanskiBroj VARCHAR(20),
    BrojStanovnika INT,
    DrzavaID INT NOT NULL,
    FOREIGN KEY (DrzavaID) REFERENCES Drzava(DrzavaID)
);

-- Stadion
CREATE TABLE Stadion (
    StadionID INT PRIMARY KEY AUTO_INCREMENT,
    Naziv VARCHAR(100) NOT NULL,
    Adresa VARCHAR(200),
    Kapacitet INT,
    BrojUlaza INT,
    GradID INT NOT NULL,
    FOREIGN KEY (GradID) REFERENCES Grad(GradID)
);

-- Klub
CREATE TABLE Klub (
    KlubID INT PRIMARY KEY AUTO_INCREMENT,
    NazivKluba VARCHAR(100) NOT NULL,
    StadionID INT,
    Email VARCHAR(100),
    Sajt VARCHAR(200),
    ZiroRacun VARCHAR(50),
    Amblem VARCHAR(255),
    GradID INT NOT NULL,
    FOREIGN KEY (StadionID) REFERENCES Stadion(StadionID),
    FOREIGN KEY (GradID) REFERENCES Grad(GradID)
);

-- Takmicenje
CREATE TABLE Takmicenje (
    TakmicenjeID INT PRIMARY KEY AUTO_INCREMENT,
    Naziv VARCHAR(100) NOT NULL
);

-- Utakmica
CREATE TABLE Utakmica (
    UtakmicaID INT PRIMARY KEY AUTO_INCREMENT,
    DatumIgranja DATE NOT NULL,
    VremeIgranja TIME,
    TakmicenjeID INT NOT NULL,
    DomacinID INT NOT NULL,
    GostID INT NOT NULL,
    GolovaDomacin INT DEFAULT 0,
    GolovaGost INT DEFAULT 0,
    FOREIGN KEY (TakmicenjeID) REFERENCES Takmicenje(TakmicenjeID),
    FOREIGN KEY (DomacinID) REFERENCES Klub(KlubID),
    FOREIGN KEY (GostID) REFERENCES Klub(KlubID)
);

-- PROŠIRENJE: Igrac
CREATE TABLE Igrac (
    IgracID INT PRIMARY KEY AUTO_INCREMENT,
    Ime VARCHAR(50) NOT NULL,
    Prezime VARCHAR(50) NOT NULL,
    DatumRodjenja DATE,
    DrzavaID INT,
    FOREIGN KEY (DrzavaID) REFERENCES Drzava(DrzavaID)
);

-- PROŠIRENJE: IgracKlub
CREATE TABLE IgracKlub (
    IgracKlubID INT PRIMARY KEY AUTO_INCREMENT,
    IgracID INT NOT NULL,
    KlubID INT NOT NULL,
    DatumOd DATE NOT NULL,
    DatumDo DATE,
    FOREIGN KEY (IgracID) REFERENCES Igrac(IgracID),
    FOREIGN KEY (KlubID) REFERENCES Klub(KlubID),
    CONSTRAINT chk_datum CHECK (DatumDo IS NULL OR DatumDo >= DatumOd)
);

-- ==========================================
-- TESTNI PODACI
-- ==========================================

INSERT INTO Drzava (Naziv) VALUES 
('Srbija'), ('Hrvatska'), ('Španija'), ('Italija'), ('Nemačka'), ('Engleska');

INSERT INTO Grad (Grad, DrzavaID, PozivniBroj, PostanskiBroj, BrojStanovnika) VALUES
('Beograd', 1, '+381 11', '11000', 1200000),
('Novi Sad', 1, '+381 21', '21000', 300000),
('Zagreb', 2, '+385 1', '10000', 800000),
('Split', 2, '+385 21', '21000', 180000),
('Madrid', 3, '+34 91', '28001', 3200000),
('Barcelona', 3, '+34 93', '08001', 1600000),
('Milano', 4, '+39 02', '20121', 1350000),
('Rim', 4, '+39 06', '00118', 2800000),
('Manchester', 6, '+44 161', 'M1 1AA', 550000);

INSERT INTO Stadion (Naziv, Adresa, Kapacitet, BrojUlaza, GradID) VALUES
('Stadion Rajko Mitić', 'Ljutice Bogdana 1a', 55538, 4, 1),
('Stadion Maksimir', 'Maksimirska cesta 128', 25136, 4, 3),
('Santiago Bernabeu', 'Avenida Concha Espina 1', 81044, 8, 5),
('Camp Nou', 'Carrer d Aristides Maillol 12', 99354, 10, 6),
('San Siro', 'Piazzale Angelo Moratti', 80018, 6, 7),
('Stadio Olimpico', 'Viale dei Gladiatori 2', 70634, 5, 8),
('Old Trafford', 'Sir Matt Busby Way', 74310, 8, 9);

INSERT INTO Klub (NazivKluba, StadionID, Email, Sajt, ZiroRacun, Amblem, GradID) VALUES
('Crvena Zvezda', 1, 'info@crvenazvezda.rs', 'https://www.crvenazvezda.rs', '123-456789', 'czvezda.png', 1),
('Dinamo Zagreb', 2, 'info@gnkdinamo.hr', 'https://www.gnkdinamo.hr', '234-567890', 'dinamo.png', 3),
('Real Madrid', 3, 'atencionpublico@realmadrid.com', 'https://www.realmadrid.com', '345-678901', 'realmadrid.png', 5),
('Barcelona', 4, 'oab@fcbarcelona.com', 'https://www.fcbarcelona.com', '456-789012', 'barcelona.png', 6),
('Milan', 5, 'info@acmilan.com', 'https://www.acmilan.com', '567-890123', 'milan.png', 7),
('Roma', 6, 'info@asroma.com', 'https://www.asroma.com', '678-901234', 'roma.png', 8),
('Manchester United', 7, 'enquiries@manutd.co.uk', 'https://www.manutd.com', '789-012345', 'manutd.png', 9);

INSERT INTO Takmicenje (Naziv) VALUES
('Liga šampiona'), ('Evropska liga'), ('La Liga'), ('Serie A'), 
('Super liga Srbije'), ('Prva HNL'), ('Premier League');

INSERT INTO Utakmica (DatumIgranja, VremeIgranja, TakmicenjeID, DomacinID, GostID, GolovaDomacin, GolovaGost) VALUES
('2026-05-21', '20:45:00', 3, 3, 4, 2, 1),
('2026-05-21', '18:30:00', 4, 5, 6, 1, 1),
('2026-05-22', '21:00:00', 3, 4, 3, 0, 3),
('2026-05-22', '19:00:00', 7, 7, 5, 2, 0);

INSERT INTO Igrac (Ime, Prezime, DatumRodjenja, DrzavaID) VALUES
('Luka', 'Modrić', '1985-09-09', 2),
('Dušan', 'Tadić', '1988-11-20', 1),
('Federico', 'Valverde', '1998-07-22', 3);

INSERT INTO IgracKlub (IgracID, KlubID, DatumOd, DatumDo) VALUES
(1, 3, '2012-08-01', NULL),
(2, 1, '2020-07-01', '2023-06-30'),
(2, 3, '2023-07-01', NULL),
(3, 3, '2016-07-01', NULL);