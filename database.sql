-- database.sql
-- Création de la base
CREATE DATABASE gestion_affectations
    WITH ENCODING 'UTF8';

-- Se connecter ensuite à gestion_affectations avant d'exécuter la suite
-- \c gestion_affectations

-- Table EMPLOYE
CREATE TABLE employe (
    codeemp     BIGSERIAL PRIMARY KEY,
    nom         VARCHAR(100) NOT NULL,
    prenom      VARCHAR(100) NOT NULL,
    poste       VARCHAR(100) NOT NULL
);

-- Table LIEU
CREATE TABLE lieu (
    codelieu    BIGSERIAL PRIMARY KEY,
    designation VARCHAR(150) NOT NULL,
    province    VARCHAR(100) NOT NULL
);

-- Table AFFECTER (clé composite codeemp + codelieu + date)
CREATE TABLE affecter (
    codeemp     BIGINT NOT NULL,
    codelieu    BIGINT NOT NULL,
    date        DATE NOT NULL,
    PRIMARY KEY (codeemp, codelieu, date),
    CONSTRAINT fk_affecter_employe
        FOREIGN KEY (codeemp) REFERENCES employe(codeemp)
        ON DELETE CASCADE,
    CONSTRAINT fk_affecter_lieu
        FOREIGN KEY (codelieu) REFERENCES lieu(codelieu)
        ON DELETE CASCADE
);

-- Données de test

INSERT INTO employe (nom, prenom, poste) VALUES
('Dupont', 'Jean', 'Développeur'),
('Rakoto', 'Marie', 'Analyste'),
('Randria', 'Paul', 'Chef de projet');

INSERT INTO lieu (designation, province) VALUES
('Antananarivo', 'Analamanga'),
('Fianarantsoa', 'Haute Matsiatra'),
('Toamasina', 'Atsinanana');

INSERT INTO affecter (codeemp, codelieu, date) VALUES
(1, 2, '2026-08-29'),
(2, 1, '2026-07-15'),
(3, 3, '2026-06-01'),
(1, 3, '2026-09-10');
