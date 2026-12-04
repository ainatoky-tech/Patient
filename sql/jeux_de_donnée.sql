-- 1. Alimentation des Genres
INSERT INTO genre (titre) VALUES ('Homme'), ('Femme');

-- 2. Alimentation des Rôles
INSERT INTO roles (titre) VALUES ('Médecin'), ('Patient'), ('Anonyme');

-- 3. Alimentation des Symptômes
INSERT INTO symptome (libelle) VALUES ('Fièvre'), ('Toux Sèche'), ('Maux de tête'), ('Courbatures');

-- 4. Alimentation des Maladies (Pour la correspondance théorique)
INSERT INTO maladie (titre) VALUES ('Grippe'), ('Hypertension'), ('Bronchite');

-- 5. Correspondance théorique Maladie <-> Symptômes
INSERT INTO maladie_symptome (id_maladie, id_symptome) VALUES 
(1, 1), (1, 4), -- Grippe -> Fièvre, Courbatures
(2, 3),         -- Hypertension -> Maux de tête
(3, 2);         -- Bronchite -> Toux Sèche

-- 6. Insertion des Identités (Membres)
-- Patient 1 : Toky (Homme, 22 ans)
INSERT INTO identite (nom, prenom, age, adresse, id_genre) VALUES ('Raza', 'Toky', 22, 'Antananarivo', 1);
-- Patient 2 : Dr Sanda (Femme, 34 ans, qui est à la fois médecin et malade)
INSERT INTO identite (nom, prenom, age, adresse, id_genre) VALUES ('Rakoto', 'Sanda', 34, 'Tamatave', 2);

-- 7. Attribution des Rôles (Many-to-Many)
INSERT INTO identite_role (id_identite, id_role) VALUES 
(1, 2), -- Toky est Patient
(2, 1), -- Sanda est Médecin
(2, 2); -- Sanda est AUSSI Patiente (Règle de gestion respectée)

-- 8. Création des Fiches Patients (Consultations Multi-Symptômes)
-- Toky consulte pour une suspicion de Grippe (Fièvre + Courbatures)
INSERT INTO fiche_patient (id_identite, id_symptome, temperature, tension_systol, tension_dyastol) VALUES 
(1, 1, 39.2, 12, 8),
(1, 4, 39.2, 12, 8); -- Le trigger va automatiquement lier ces deux lignes sous le même code_patient

-- Dr Sanda s'auto-consulte pour des Maux de tête dus à de la tension
INSERT INTO fiche_patient (id_identite, id_symptome, temperature, tension_systol, tension_dyastol) VALUES 
(2, 3, 36.7, 16, 10);


-- en cas d'erreur d'insertion 
DROP SCHEMA public CASCADE;
CREATE SCHEMA public;
GRANT ALL ON SCHEMA public TO administrator;
ALTER SCHEMA public OWNER TO administrator;