CREATE DATABASE IF NOT EXISTS anjadjukic_baza CHARACTER SET utf8mb4;
USE anjadjukic_baza;

CREATE TABLE mesto (
    idMesto BIGINT AUTO_INCREMENT PRIMARY KEY,
    naziv VARCHAR(100) NOT NULL,
    postanskiBroj VARCHAR(20) NOT NULL
);

CREATE TABLE gledalac (
    idGledalac BIGINT AUTO_INCREMENT PRIMARY KEY,
    naziv VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    telefon VARCHAR(20) NOT NULL,
    idMesto BIGINT NOT NULL,
    FOREIGN KEY (idMesto) REFERENCES mesto (idMesto)
);

CREATE TABLE blagajnik (
    idBlagajnik BIGINT AUTO_INCREMENT PRIMARY KEY,
    ime VARCHAR(50) NOT NULL,
    prezime VARCHAR(50) NOT NULL,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL
);

CREATE TABLE smena (
    idSmena BIGINT AUTO_INCREMENT PRIMARY KEY,
    tipSmene VARCHAR(50) NOT NULL,
    napomena VARCHAR(255),
    trajanjeSmene DOUBLE NOT NULL
);

CREATE TABLE blagajniksmena (
    idBlagajnik BIGINT NOT NULL,
    idSmena BIGINT NOT NULL,
    datum DATE NOT NULL,
    PRIMARY KEY (idBlagajnik, idSmena, datum),
    FOREIGN KEY (idBlagajnik) REFERENCES blagajnik (idBlagajnik),
    FOREIGN KEY (idSmena) REFERENCES smena (idSmena)
);

CREATE TABLE vrstakarte (
    idVrstaKarte BIGINT AUTO_INCREMENT PRIMARY KEY,
    tip VARCHAR(100) NOT NULL,
    cena DOUBLE NOT NULL,
    opis VARCHAR(255)
);

CREATE TABLE racun (
    idRacun BIGINT AUTO_INCREMENT PRIMARY KEY,
    datumVreme DATETIME NOT NULL,
    naziv VARCHAR(100) NOT NULL,
    ukupanIznos DOUBLE NOT NULL,
    idBlagajnik BIGINT NOT NULL,
    idGledalac BIGINT NOT NULL,
    FOREIGN KEY (idBlagajnik) REFERENCES blagajnik (idBlagajnik),
    FOREIGN KEY (idGledalac) REFERENCES gledalac (idGledalac)
);

CREATE TABLE stavkaracuna (
    rb BIGINT AUTO_INCREMENT PRIMARY KEY,
    idRacun BIGINT NOT NULL,
    kolicina INT NOT NULL,
    cena DOUBLE NOT NULL,
    popust DOUBLE NOT NULL,
    iznos DOUBLE NOT NULL,
    idVrstaKarte BIGINT NOT NULL,
    FOREIGN KEY (idRacun) REFERENCES racun (idRacun),
    FOREIGN KEY (idVrstaKarte) REFERENCES vrstakarte (idVrstaKarte)
);

-- Demo cashier for the first login
INSERT INTO blagajnik (ime, prezime, username, password)
VALUES ('Demo', 'Blagajnik', 'demo', 'demo1234');
