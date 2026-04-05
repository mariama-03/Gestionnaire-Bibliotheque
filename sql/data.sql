-- ANNEXES
INSERT INTO annexe (nom, adresse) VALUES
    ('Annexe Centrale',     '12 Rue de la République, Dakar'),
    ('Annexe Plateau',      '5 Avenue Léopold Sédar Senghor, Dakar'),
    ('Annexe Grand-Yoff',   '78 Route de Ouakam, Dakar'),
    ('Annexe Pikine',       '15 Avenue Bourguiba, Pikine'),
    ('Annexe Guédiawaye',   '32 Rue des Écoles, Guédiawaye');


-- VEHICULES
INSERT INTO vehicule (immatriculation, etat, capacite) VALUES
    ('DK-4521-A', 'DISPONIBLE', 200),
    ('DK-8834-B', 'EN_PANNE', 200),
    ('DK-1103-C', 'DISPONIBLE', 150),
    ('DK-7762-D', 'INDISPONIBLE', 250);


-- AUTEURS
INSERT INTO auteur (nom, prenom, nationalite, biographie) VALUES
    ('Diop',        'Birago',           'Sénégalais',    'Poète et conteur sénégalais, vétérinaire de formation, connu pour ses Contes d''Amadou Koumba publiés en 1947.'),
    ('Kane',        'Cheikh Hamidou',   'Sénégalais',    'Diplomate et écrivain sénégalais, auteur de L''Aventure ambiguë paru en 1961, roman philosophique majeur de la littérature africaine.'),
    ('Sembène',     'Ousmane',          'Sénégalais',    'Romancier et cinéaste sénégalais engagé, considéré comme le père du cinéma africain. Auteur des Bouts de bois de Dieu paru en 1960.'),
    ('Senghor',     'Léopold Sédar',    'Sénégalais',    'Poète, homme politique et premier président du Sénégal. Figure majeure de la Négritude avec Aimé Césaire.'),
    ('Diallo',      'Nafissatou',       'Sénégalaise',   'Première femme écrivaine sénégalaise reconnue, auteure de De Tilène au Plateau, récit autobiographique paru en 1975.'),
    ('Bâ',          'Mariama',          'Sénégalaise',   'Romancière sénégalaise, auteure de Une si longue lettre, roman épistolaire primé au niveau international en 1979.'),
    ('Kourouma',    'Ahmadou',          'Ivoirien',      'Romancier ivoirien auteur des Soleils des indépendances paru en 1968, pionnier de l''écriture africaine francophone moderne.'),
    ('Oyono',       'Ferdinand',        'Camerounais',   'Romancier camerounais auteur de Une vie de boy paru en 1956, satire de la colonisation française en Afrique.'),
    ('Laye',        'Camara',           'Guinéen',       'Écrivain guinéen auteur de L''Enfant noir paru en 1953, récit autobiographique sur son enfance en Guinée.'),
    ('Hugo',        'Victor',           'Français',      'Poète, romancier et dramaturge français du XIXe siècle, figure du romantisme, auteur de Notre-Dame de Paris et Les Misérables.');


-- LIVRES
INSERT INTO livre (isbn, titre, genre, annee_publication) VALUES
    ('978-2-07-036822-7', 'Les Contes d''Amadou Koumba',       'Conte',         1947),
    ('978-2-07-036024-5', 'L''Aventure ambiguë',               'Roman',         1961),
    ('978-2-07-040850-4', 'Les Bouts de bois de Dieu',         'Roman',         1960),
    ('978-2-02-005157-4', 'Chants d''ombre',                   'Poésie',        1945),
    ('978-2-07-072491-5', 'De Tilène au Plateau',              'Autobiographie', 1975),
    ('978-2-07-036808-1', 'Une si longue lettre',              'Roman',         1979),
    ('978-2-07-036278-2', 'Les Soleils des indépendances',     'Roman',         1968),
    ('978-2-07-036329-1', 'Une vie de boy',                    'Roman',         1956),
    ('978-2-07-036314-7', 'L''Enfant noir',                    'Autobiographie', 1953),
    ('978-2-07-040077-5', 'Le Dernier de l''Empire',           'Roman',         1981),
    ('978-2-07-036824-1', 'Xala',                              'Roman',         1973),
    ('978-2-07-041239-6', 'Notre-Dame de Paris',               'Roman',         1831);


-- LIAISONS LIVRE <-> AUTEUR
INSERT INTO est_auteur (livre_id, auteur_id) VALUES
    (1,  1),   -- Les Contes d'Amadou Koumba       → Birago Diop
    (2,  2),   -- L'Aventure ambiguë               → Cheikh Hamidou Kane
    (3,  3),   -- Les Bouts de bois de Dieu        → Ousmane Sembène
    (4,  4),   -- Chants d'ombre                   → Léopold Sédar Senghor
    (5,  5),   -- De Tilène au Plateau              → Nafissatou Diallo
    (6,  6),   -- Une si longue lettre              → Mariama Bâ
    (7,  7),   -- Les Soleils des indépendances     → Ahmadou Kourouma
    (8,  8),   -- Une vie de boy                   → Ferdinand Oyono
    (9,  9),   -- L'Enfant noir                    → Camara Laye
    (10, 3),   -- Le Dernier de l'Empire           → Ousmane Sembène
    (11, 3),   -- Xala                             → Ousmane Sembène
    (12, 10);  -- Notre-Dame de Paris              → Victor Hugo


-- MEMBRES
INSERT INTO membre (nom, prenom, date_inscription, solde_amendes) VALUES
    ('Ndiaye',  'Aminata',  '2024-09-01', 0.00),
    ('Fall',    'Ibrahima', '2024-09-15', 500.00),
    ('Diallo',  'Fatou',    '2024-10-03', 0.00),
    ('Sarr',    'Moussa',   '2024-10-20', 0.00),
    ('Mbaye',   'Rokhaya',  '2024-11-05', 250.00),
    ('Gueye',   'Cheikh',   '2024-11-18', 0.00),
    ('Cissé',   'Marième',  '2025-01-07', 0.00),
    ('Diouf',   'Pape',     '2025-01-22', 0.00),
    ('Touré',   'Aïssatou', '2025-02-10', 0.00),
    ('Sow',     'Mamadou',  '2025-03-01', 750.00);


-- EXEMPLAIRES
INSERT INTO exemplaire (etat, livre_id, annexe_id) VALUES
    ('DISPONIBLE', 1,  1),
    ('DISPONIBLE', 1,  2),
    ('DISPONIBLE', 1,  4),
    ('EMPRUNTE',   2,  1),
    ('DISPONIBLE', 2,  3),
    ('DISPONIBLE', 3,  1),
    ('EMPRUNTE',   3,  2),
    ('ENDOMMAGE',  3,  5),
    ('DISPONIBLE', 4,  1),
    ('DISPONIBLE', 4,  3),
    ('DISPONIBLE', 5,  2),
    ('EMPRUNTE',   5,  4),
    ('DISPONIBLE', 6,  1),
    ('DISPONIBLE', 6,  2),
    ('DISPONIBLE', 6,  5),
    ('DISPONIBLE', 7,  1),
    ('ENDOMMAGE',  7,  3),
    ('DISPONIBLE', 8,  2),
    ('DISPONIBLE', 8,  4),
    ('DISPONIBLE', 9,  1),
    ('DISPONIBLE', 9,  5),
    ('EMPRUNTE',   10, 1),
    ('DISPONIBLE', 10, 3),
    ('DISPONIBLE', 11, 2),
    ('DISPONIBLE', 11, 4),
    ('DISPONIBLE', 12, 1),
    ('DISPONIBLE', 12, 3);


-- EMPRUNTS
INSERT INTO emprunt (membre_id, exemplaire_id, date_emprunt, date_retour_prevue, date_retour_effective, statut) VALUES
    (1,  4,  '2026-02-10', '2026-03-10', NULL,         'EN_COURS'),
    (2,  7,  '2026-01-05', '2026-02-05', '2026-02-20', 'TERMINE'),
    (3,  12, '2026-02-20', '2026-03-20', NULL,         'EN_COURS'),
    (4,  22, '2026-03-01', '2026-04-01', NULL,         'EN_COURS'),
    (5,  6,  '2025-12-01', '2026-01-01', '2026-01-15', 'TERMINE'),
    (6,  13, '2026-03-10', '2026-04-10', NULL,         'EN_COURS'),
    (7,  18, '2026-01-15', '2026-02-15', '2026-02-14', 'TERMINE'),
    (8,  20, '2026-02-05', '2026-03-05', '2026-03-04', 'TERMINE'),
    (9,  16, '2026-03-15', '2026-04-15', NULL,         'EN_COURS'),
    (10, 24, '2025-11-01', '2025-12-01', '2025-12-20', 'TERMINE');


-- AMENDES
INSERT INTO amende (emprunt_id, date_emission, montant, statut) VALUES
    (2,  '2026-02-06', 500.00, 'NON_PAYEE'),
    (5,  '2026-01-02', 250.00, 'NON_PAYEE'),
    (10, '2025-12-02', 750.00, 'NON_PAYEE');


-- CAISSE
INSERT INTO caisse (id, solde) VALUES (1, 50000.00);


-- TRANSACTIONS
INSERT INTO transaction (caisse_id, motif_id, montant, date, type, description) VALUES
    (1, 1,    500.00,  '2026-02-06',  'AMENDE',      'Amende retard - Ibrahima Fall'),
    (1, 2,    250.00,  '2026-01-02',  'AMENDE',      'Amende retard - Rokhaya Mbaye'),
    (1, 3,    750.00,  '2025-12-02',  'AMENDE',      'Amende retard - Mamadou Sow');


-- CAPTEURS ENVIRONNEMENT
INSERT INTO capteur_environnement (annexe_id, type, valeur_actuelle, seuil_min, seuil_max) VALUES
    (1, 'TEMPERATURE', 24.5, 15.0, 25.0),
    (1, 'HUMIDITE',    62.0, 30.0, 60.0),
    (2, 'TEMPERATURE', 21.0, 15.0, 25.0),
    (2, 'HUMIDITE',    48.0, 30.0, 60.0),
    (3, 'TEMPERATURE', 27.0, 15.0, 25.0),
    (3, 'HUMIDITE',    55.0, 30.0, 60.0),
    (4, 'TEMPERATURE', 23.0, 15.0, 25.0),
    (5, 'HUMIDITE',    40.0, 30.0, 60.0);


-- ALERTES CONSERVATION
INSERT INTO alerte_conservation (capteur_id, valeur_mesuree, type_alerte, horodatage, traitee) VALUES
    (2, 68.5, 'HUMIDITE_ELEVEE',    '2026-03-15 10:23:00', FALSE),
    (1, 26.2, 'TEMPERATURE_ELEVEE', '2026-03-20 14:05:00', TRUE),
    (5, 28.3, 'TEMPERATURE_ELEVEE', '2026-03-22 09:15:00', FALSE),
    (5, 29.1, 'TEMPERATURE_ELEVEE', '2026-03-25 11:40:00', FALSE);


-- LIVRAISONS
INSERT INTO livraison (vehicule_id, annexe_depart_id, annexe_arrivee_id, date_depart, date_arrivee, statut) VALUES
    (1, 1, 2, '2026-02-15', '2026-02-15', 'TERMINEE'),
    (3, 1, 4, '2026-03-01', '2026-03-01', 'TERMINEE'),
    (1, 2, 3, '2026-03-25', NULL,         'EN_COURS'),
    (3, 1, 5, '2026-03-27', NULL,         'EN_COURS');


-- LIVRAISON_EXEMPLAIRE
INSERT INTO livraison_exemplaire (livraison_id, exemplaire_id, etat_reception) VALUES
    (1, 11, 'BON'),
    (1, 14, 'BON'),
    (2, 19, 'BON'),
    (2, 25, 'ENDOMMAGE'),
    (3, 5,  NULL),
    (3, 23, NULL),
    (4, 15, NULL),
    (4, 21, NULL);
