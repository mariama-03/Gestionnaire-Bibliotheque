-- Supprimer l'utilisateur s'il existe déjà
DROP USER IF EXISTS bibliotheque_user;

-- Créer l'utilisateur
CREATE USER bibliotheque_user WITH PASSWORD 'biblio1234';

-- Création de la base de données
DROP DATABASE IF EXISTS bibliotheque;
CREATE DATABASE bibliotheque
    WITH OWNER = bibliotheque_user
    ENCODING = 'UTF8'
    LC_COLLATE = 'French_France.1252'
    LC_CTYPE   = 'French_France.1252'
    TEMPLATE = template0;

-- Accorder tous les privilèges sur la base de données à l'utilisateur
GRANT ALL PRIVILEGES ON DATABASE bibliotheque TO bibliotheque_user;
GRANT ALL PRIVILEGES ON ALL TABLES IN SCHEMA public TO bibliotheque_user;
GRANT ALL PRIVILEGES ON ALL SEQUENCES IN SCHEMA public TO bibliotheque_user;
-- Se connecter à la base de données bibliotheque
\c bibliotheque bibliotheque_user


-- Nettoyage préalable
DROP TABLE IF EXISTS alerte_conservation    CASCADE;
DROP TABLE IF EXISTS capteur_environnement  CASCADE;
DROP TABLE IF EXISTS transaction            CASCADE;
DROP TABLE IF EXISTS caisse                 CASCADE;
DROP TABLE IF EXISTS amende                 CASCADE;
DROP TABLE IF EXISTS emprunt                CASCADE;
DROP TABLE IF EXISTS livraison_exemplaire   CASCADE;
DROP TABLE IF EXISTS livraison              CASCADE;
DROP TABLE IF EXISTS exemplaire             CASCADE;
DROP TABLE IF EXISTS est_auteur             CASCADE;
DROP TABLE IF EXISTS livre                  CASCADE;
DROP TABLE IF EXISTS auteur                 CASCADE;
DROP TABLE IF EXISTS membre                 CASCADE;
DROP TABLE IF EXISTS vehicule               CASCADE;
DROP TABLE IF EXISTS annexe                 CASCADE;
 
DROP TYPE IF EXISTS enum_etat_livre         CASCADE;
DROP TYPE IF EXISTS enum_etat_voiture       CASCADE;
DROP TYPE IF EXISTS enum_statut_emprunt     CASCADE;
DROP TYPE IF EXISTS enum_statut_livraison   CASCADE;
DROP TYPE IF EXISTS enum_etat_reception     CASCADE;
DROP TYPE IF EXISTS enum_statut_amende      CASCADE;
DROP TYPE IF EXISTS enum_type_transaction   CASCADE;


-- Créer les enums d'abord
CREATE TYPE enum_etat_livre AS ENUM(
    'DISPONIBLE',
    'EMPRUNTE',
    'ENDOMMAGE'
);

CREATE TYPE enum_etat_voiture AS ENUM(
    'DISPONIBLE',
    'INDISPONIBLE',
    'EN_PANNE'
);

CREATE TYPE enum_statut_emprunt AS ENUM(
    'EN_COURS',
    'TERMINE'
    -- 'RETARD'
);

CREATE TYPE enum_statut_livraison AS ENUM(
    'EN_COURS',
    'TERMINEE'
);

CREATE TYPE enum_etat_reception AS ENUM(
    'BON',
    'ENDOMMAGE'
);

CREATE TYPE enum_statut_amende AS ENUM(
    'PAYEE',
    'NON_PAYEE'
);

CREATE TYPE enum_type_transaction AS ENUM(
    'AMENDE',
    'COTISATION',
    'INSCRIPTION'
);


-- Création des tables
CREATE TABLE annexe (
    id      SERIAL       PRIMARY KEY,
    nom     VARCHAR(100) NOT NULL,
    adresse VARCHAR(255) NOT NULL
);

CREATE TABLE vehicule (
    id              SERIAL            PRIMARY KEY,
    immatriculation VARCHAR(20)       NOT NULL UNIQUE,
    etat            enum_etat_voiture NOT NULL DEFAULT 'DISPONIBLE',
    capacite        INTEGER           NOT NULL DEFAULT 100
);
 
CREATE TABLE auteur (
    id          SERIAL        PRIMARY KEY,
    nom         VARCHAR(100)  NOT NULL,
    prenom      VARCHAR(100)  NOT NULL,
    nationalite VARCHAR(100),
    biographie  TEXT
);

CREATE TABLE livre (
    id                SERIAL        PRIMARY KEY,
    isbn              VARCHAR(20)   NOT NULL UNIQUE,
    titre             VARCHAR(255)  NOT NULL,
    genre             VARCHAR(100),
    annee_publication INTEGER
        CONSTRAINT ck_livre_annee CHECK (annee_publication BETWEEN 1700 AND 2100)
);

CREATE TABLE est_auteur (
    livre_id  INTEGER NOT NULL REFERENCES livre  (id) ON DELETE CASCADE,
    auteur_id INTEGER NOT NULL REFERENCES auteur (id) ON DELETE CASCADE,
    PRIMARY KEY (livre_id, auteur_id)
);

CREATE TABLE membre (
    id                SERIAL          PRIMARY KEY,
    nom               VARCHAR(100)    NOT NULL,
    prenom            VARCHAR(100)    NOT NULL,
    date_inscription  DATE            NOT NULL DEFAULT CURRENT_DATE,
    solde_amendes     NUMERIC(10,2)   NOT NULL DEFAULT 0.00
        CONSTRAINT ck_membre_solde CHECK (solde_amendes >= 0)
);

CREATE TABLE exemplaire (
    id          SERIAL              PRIMARY KEY,
    etat        enum_etat_livre     NOT NULL DEFAULT 'DISPONIBLE',
    livre_id    INTEGER             NOT NULL REFERENCES livre  (id) ON DELETE RESTRICT,
    annexe_id   INTEGER             NOT NULL REFERENCES annexe (id) ON DELETE RESTRICT
);
 
CREATE TABLE emprunt (
    id                      SERIAL              PRIMARY KEY,
    membre_id               INTEGER             NOT NULL REFERENCES membre    (id) ON DELETE RESTRICT,
    exemplaire_id           INTEGER             NOT NULL REFERENCES exemplaire(id) ON DELETE RESTRICT,
    date_emprunt            DATE                NOT NULL DEFAULT CURRENT_DATE,
    date_retour_prevue      DATE                NOT NULL,
    date_retour_effective   DATE,
    statut                  enum_statut_emprunt NOT NULL DEFAULT 'EN_COURS',
    CONSTRAINT ck_emprunt_dates  CHECK (date_retour_prevue > date_emprunt),
    CONSTRAINT ck_emprunt_retour CHECK (
        date_retour_effective IS NULL
        OR date_retour_effective >= date_emprunt
    )
);

CREATE TABLE amende (
    id              SERIAL              PRIMARY KEY,
    emprunt_id      INTEGER             NOT NULL REFERENCES emprunt(id) ON DELETE RESTRICT,
    date_emission   DATE                NOT NULL DEFAULT CURRENT_DATE,
    montant         NUMERIC(10,2)       NOT NULL
        CONSTRAINT ck_amende_montant CHECK (montant > 0),
    statut          enum_statut_amende  NOT NULL DEFAULT 'NON_PAYEE'
);

CREATE TABLE caisse (
    id      SERIAL          PRIMARY KEY,
    solde   NUMERIC(12,2)   NOT NULL DEFAULT 0.00
        CONSTRAINT ck_caisse_solde  CHECK (solde >= 0)
        -- CONSTRAINT ck_caisse_unique     CHECK (id = 1)
);

CREATE TABLE transaction (
    id          SERIAL                  PRIMARY KEY,
    caisse_id   INTEGER                 NOT NULL REFERENCES caisse(id) ON DELETE RESTRICT,
    motif_id    INTEGER                          REFERENCES amende(id) ON DELETE SET NULL,
    montant     NUMERIC(10,2)           NOT NULL
        CONSTRAINT ck_transaction_montant CHECK (montant > 0),
    date        DATE                    NOT NULL DEFAULT CURRENT_DATE,
    type        enum_type_transaction   NOT NULL,
    description TEXT
);

CREATE TABLE capteur_environnement (
    id              SERIAL          PRIMARY KEY,
    annexe_id       INTEGER         NOT NULL REFERENCES annexe(id) ON DELETE CASCADE,
    type            VARCHAR(50)     NOT NULL,
    valeur_actuelle NUMERIC(6,2),
    seuil_min       NUMERIC(6,2)    NOT NULL,
    seuil_max       NUMERIC(6,2)    NOT NULL,
    CONSTRAINT ck_capteur_seuils CHECK (seuil_min < seuil_max)
);

CREATE TABLE alerte_conservation (
    id              SERIAL          PRIMARY KEY,
    capteur_id      INTEGER         NOT NULL REFERENCES capteur_environnement(id) ON DELETE CASCADE,
    valeur_mesuree  NUMERIC(6,2)    NOT NULL,
    type_alerte     VARCHAR(100)    NOT NULL,
    horodatage      TIMESTAMP       NOT NULL DEFAULT NOW(),
    traitee         BOOLEAN         NOT NULL DEFAULT FALSE
);

CREATE TABLE livraison (
    id                  SERIAL                  PRIMARY KEY,
    vehicule_id         INTEGER                 NOT NULL REFERENCES vehicule(id) ON DELETE RESTRICT,
    annexe_depart_id    INTEGER                 NOT NULL REFERENCES annexe(id)   ON DELETE RESTRICT,
    annexe_arrivee_id   INTEGER                 NOT NULL REFERENCES annexe(id)   ON DELETE RESTRICT,
    date_depart         DATE                    NOT NULL,
    date_arrivee        DATE,
    statut              enum_statut_livraison   NOT NULL DEFAULT 'EN_COURS',
    CONSTRAINT ck_livraison_annexes CHECK (annexe_depart_id <> annexe_arrivee_id),
    CONSTRAINT ck_livraison_dates   CHECK (date_arrivee IS NULL OR date_arrivee >= date_depart)
);
 
CREATE TABLE livraison_exemplaire (
    livraison_id        INTEGER                 NOT NULL REFERENCES livraison (id) ON DELETE CASCADE,
    exemplaire_id       INTEGER                 NOT NULL REFERENCES exemplaire(id) ON DELETE RESTRICT,
    etat_reception      enum_etat_reception,
    PRIMARY KEY (livraison_id, exemplaire_id)
);

