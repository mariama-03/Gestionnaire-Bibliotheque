# Gestionnaire de Bibliothèque Municipale

Projet Java développé dans le cadre du cours de programmation orientée objet —
L2 GLSI · ESP/UCAD · 2025-2026

## Description

Application Java en ligne de commande permettant de gérer une bibliothèque
municipale : catalogue de livres, emprunts, amendes, livraisons inter-annexes
et surveillance des conditions de conservation.

## Technologies

- Java 21
- PostgreSQL 13
- JDBC (postgresql-42.7.10.jar)
- Git

## Prérequis

- JDK 21 ou supérieur
- PostgreSQL (port 5432)
- VS Code avec l'extension Java Pack

## Installation

1. Cloner le dépôt
   git clone https://github.com/...

2. Initialiser la base de données
   psql -U postgres
   \i sql/init.sql
   \i sql/data.sql

3. Lancer le programme
   Ouvrir le projet dans VS Code et exécuter Main.java

## Structure

| Dossier / Fichier | Contenu |
|---|---|
| `src/config/` | Connexion PostgreSQL (Singleton) |
| `src/enums/` | 7 types énumérés |
| `src/models/` | 14 classes métier |
| `src/requetes/` | Accès base de données |
| `src/Main.java` | Scénario principal |
| `sql/init.sql` | Création de la base et des tables |
| `sql/data.sql` | Données initiales |
| `lib/` | Driver JDBC PostgreSQL |

## Modules

| Module | Périmètre |
|--------|-----------|
| M1 — Catalogue | Auteurs, livres, exemplaires |
| M2 — Membres & Emprunts | Inscription, emprunt, retour |
| M3 — Amendes & Caisse | Amendes, paiements, transactions |
| M4 — Livraisons | Véhicules, livraisons inter-annexes |
| M5 — Conservation | Capteurs, alertes environnementales |

## Équipe

| Membre | Module |
|--------|--------|
| Falilou Diouf | M5 — Conservation & Main |
| Aminata Gueye | M1 — Catalogue |
| Mahuna Olympe Atchatin | M3 — Amendes & Caisse |
| Mariama Diallo | M2 — Membres & Emprunts |
| Mamoudou Talibe Diallo | M4 — Livraisons |
