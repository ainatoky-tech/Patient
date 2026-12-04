-- psql -U postgres
CREATE DATABASE santesys;
CREATE USER administrator WITH PASSWORD 'administrator';
GRANT ALL PRIVILEGES ON DATABASE santesys TO administrator;

-- psql -U postgres -d santesys
ALTER SCHEMA public OWNER TO administrator;
GRANT ALL ON SCHEMA public to administrator;

-- \q

-- Rêgle de gestion 
-- 1 patient -> plusieur symptôme comme 1 ou plusieur symptôme -> plusieur patient
-- 1 identite -> plusieur rôle (normalement on peut à la fois être médecin et patient lorsqu'on est malade)
-- 1 rôle peut correspondre à plusieur identite
-- 1 maladie -> plusieur symptome
-- 1 patient -> plusieur maladie

CREATE TABLE symptome(
    id SERIAL PRIMARY KEY,
    libelle VARCHAR(50) NOT NULL
);
CREATE TABLE genre(
    id SERIAL PRIMARY KEY,
    titre TEXT
);
CREATE TABLE identite(
    id SERIAL PRIMARY KEY,
    nom VARCHAR(255) NOT NULL,
    prenom VARCHAR(255) NOT NULL,
    age INTEGER NOT NULL,
    adresse VARCHAR(255)
);

CREATE TABLE roles(
    id SERIAL PRIMARY KEY,
    titre TEXT NOT NULL
);

CREATE TABLE identite_role(
    id_identite INT NOT NULL,
    id_role INT NOT NULL,
    FOREIGN KEY (id_identite) REFERENCES identite(id) ON DELETE CASCADE,
    FOREIGN KEY (id_role) REFERENCES roles(id) ON DELETE CASCADE
);

CREATE SEQUENCE seq_code_patient START WITH 1 INCREMENT BY 1;

CREATE TABLE fiche_patient(
    code_patient VARCHAR(20) PRIMARY KEY,
    id_identite INT NOT NULL,
    id_symptome INT NOT NULL,
    date_saisie TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (id_identite) REFERENCES identite(id) ON DELETE CASCADE,
    FOREIGN KEY (id_symptome) REFERENCES symptome(id) ON DELETE CASCADE
);


-- trigger générateur de code patient CREATE OR REPLACE : permet de remplacer le trigger en place en cas d'erreur
CREATE OR REPLACE FUNCTION generer_code_patient_unique()
RETURNS TRIGGER AS $$
DECLARE
    code_existant VARCHAR(50);
    prochain_id INT;
BEGIN
    SELECT code_patient INTO code_existant FROM fiche_patient WHERE id_identite = NEW.id_identite LIMIT 1;

    IF code_existant IS NOT NULL THEN
        NEW.code_patient := code_existant;
    ELSE     
        -- On récupère la valeur suivante de la séquence dédiée
        prochain_id := nextval('seq_code_patient');
        -- Correction de LAPD -> LPAD et utilisation de prochain_id
        NEW.code_patient := 'patient' || LPAD(prochain_id::text, 4, '0');
    END IF;
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

-- Insertion du trigger dans l'insertion de la table fiche_patient
CREATE OR REPLACE TRIGGER trg_code_patient_unique 
BEFORE INSERT ON fiche_patient 
FOR EACH ROW 
EXECUTE FUNCTION generer_code_patient_unique();



ALTER TABLE identite ADD COLUMN id_genre INT;
ALTER TABLE identite ADD CONSTRAINT genre_identite FOREIGN KEY (id_genre) REFERENCES genre(id) ON DELETE CASCADE;
ALTER TABLE fiche_patient ADD COLUMN temperature DECIMAL(10,2);
ALTER TABLE fiche_patient ADD COLUMN tension_systol INT;
ALTER TABLE fiche_patient ADD COLUMN tension_dyastol INT;
ALTER TABLE fiche_patient ADD COLUMN id_fk SERIAL;
ALTER TABLE fiche_patient DROP CONSTRAINT fiche_patient_pkey;
ALTER TABLE fiche_patient ADD CONSTRAINT pk_fiche_patient PRIMARY KEY (id_fk);
ALTER TABLE fiche_patient ALTER COLUMN tension_dyastol SET NOT NULL;
ALTER TABLE fiche_patient ALTER COLUMN tension_systol SET NOT NULL;
ALTER TABLE fiche_patient ALTER COLUMN temperature SET NOT NULL;

 
CREATE TABLE maladie(
    id SERIAL PRIMARY KEY,
    titre TEXT
);

CREATE TABLE maladie_symptome(
    id_ms SERIAL PRIMARY KEY,
    id_maladie INT,
    id_symptome INT,
    FOREIGN KEY (id_maladie) REFERENCES maladie(id) ON DELETE CASCADE,
    FOREIGN KEY (id_symptome) REFERENCES symptome(id) ON DELETE CASCADE
);



