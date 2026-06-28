CREATE DATABASE IF NOT EXISTS muzicka_skola_db;
USE muzicka_skola_db;

DROP TABLE IF EXISTS casovi;
DROP TABLE IF EXISTS ucenici;
DROP TABLE IF EXISTS profesori;
DROP TABLE IF EXISTS instrumenti;

CREATE TABLE ucenici (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    ime VARCHAR(100) NOT NULL,
    prezime VARCHAR(100) NOT NULL,
    email VARCHAR(150),
    telefon VARCHAR(50),
    aktivan BOOLEAN NOT NULL
);

CREATE TABLE profesori (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    ime VARCHAR(100) NOT NULL,
    prezime VARCHAR(100) NOT NULL,
    email VARCHAR(150),
    telefon VARCHAR(50)
);

CREATE TABLE instrumenti (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    naziv VARCHAR(100) NOT NULL,
    opis VARCHAR(255)
);

CREATE TABLE casovi (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    datum DATE NOT NULL,
    vreme TIME NOT NULL,
    trajanje_minuta INT NOT NULL,
    cena DOUBLE NOT NULL,
    status VARCHAR(50),
    ucenik_id BIGINT NOT NULL,
    profesor_id BIGINT NOT NULL,
    instrument_id BIGINT NOT NULL,

    CONSTRAINT fk_cas_ucenik
        FOREIGN KEY (ucenik_id)
        REFERENCES ucenici(id)
        ON DELETE CASCADE,

    CONSTRAINT fk_cas_profesor
        FOREIGN KEY (profesor_id)
        REFERENCES profesori(id)
        ON DELETE CASCADE,

    CONSTRAINT fk_cas_instrument
        FOREIGN KEY (instrument_id)
        REFERENCES instrumenti(id)
        ON DELETE CASCADE
);

INSERT INTO ucenici (ime, prezime, email, telefon, aktivan) VALUES
('Marko', 'Markovic', 'marko@gmail.com', '060123456', true),
('Ana', 'Jovanovic', 'ana@gmail.com', '061222333', true),
('Petar', 'Petrovic', 'petar@gmail.com', '064555666', false);

INSERT INTO profesori (ime, prezime, email, telefon) VALUES
('Milan', 'Petrovic', 'milan.petrovic@gmail.com', '060111222'),
('Jelena', 'Nikolic', 'jelena.nikolic@gmail.com', '063333444');

INSERT INTO instrumenti (naziv, opis) VALUES
('Klavir', 'Individualni casovi klavira'),
('Gitara', 'Casovi gitare'),
('Violina', 'Casovi violine');

INSERT INTO casovi (datum, vreme, trajanje_minuta, cena, status, ucenik_id, profesor_id, instrument_id) VALUES
('2026-06-25', '10:00:00', 45, 1500, 'ZAKAZAN', 1, 1, 1),
('2026-06-25', '11:00:00', 45, 1500, 'ODRZAN', 2, 1, 1),
('2026-06-26', '12:00:00', 60, 2000, 'ZAKAZAN', 1, 2, 2),
('2026-06-27', '13:00:00', 45, 1500, 'OTKAZAN', 2, 2, 3);