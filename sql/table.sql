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

CREATE TABLE genre(
    id SERIAL PRIMARY KEY,
    titre TEXT NOT NULL
);

CREATE TABLE roles(
    id SERIAL PRIMARY KEY,
    titre TEXT NOT NULL UNIQUE
);

CREATE TABLE symptome(
    id SERIAL PRIMARY KEY,
    libelle VARCHAR(50) NOT NULL
);

CREATE TABLE maladie(
    id SERIAL PRIMARY KEY,
    titre TEXT NOT NULL
);

CREATE TABLE medicament(
    id SERIAL PRIMARY KEY,
    nom VARCHAR(255) NOT NULL
);

CREATE TABLE etablissement(
    id SERIAL PRIMARY KEY,
    nom VARCHAR(255) NOT NULL
);


CREATE TABLE identite(
    id SERIAL PRIMARY KEY,
    nom VARCHAR(255) NOT NULL,
    prenom VARCHAR(255) NOT NULL,
    age INTEGER NOT NULL,
    adresse VARCHAR(255),
    id_genre INT NOT NULL,
    FOREIGN KEY (id_genre) REFERENCES genre(id) 
);


CREATE TABLE identite_role(
    id_identite INT NOT NULL ,
    id_role INT NOT NULL,
    PRIMARY KEY (id_identite,id_role),
    FOREIGN KEY (id_identite) REFERENCES identite(id) ON DELETE CASCADE,
    FOREIGN KEY (id_role) REFERENCES roles(id) ON DELETE CASCADE
);



CREATE TABLE patient(
    id SERIAL PRIMARY KEY,
    code_patient VARCHAR(20) GENERATED ALWAYS AS ('patient' || LPAD(id::text, 4, '0')) STORED UNIQUE,
    id_identite INT NOT NULL,
    date_saisie TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (id_identite) REFERENCES identite(id) ON DELETE CASCADE
);

CREATE TABLE consultation(
    id SERIAL PRIMARY KEY,
    id_patient INT NOT NULL,
    id_medecin INT NOT NULL,
    id_etablissement INT NOT NULL,
    date_consultation TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    temperature DECIMAL(4,1) NOT NULL,
    poids DECIMAL(5,2),
    pouls INT,
    tension_systol INT NOT NULL,
    tension_diastol INT NOT NULL,
    FOREIGN KEY (id_patient) REFERENCES patient(id) ON DELETE CASCADE,
    FOREIGN KEY (id_medecin) REFERENCES identite(id),
    FOREIGN KEY (id_etablissement) REFERENCES etablissement(id)
);

CREATE TABLE consultation_symptome(
    id_consultation INT NOT NULL,
    id_symptome INT NOT NULL,
    CONSTRAINT fk_consultation FOREIGN KEY (id_consultation) REFERENCES consultation(id) ON DELETE CASCADE,
    CONSTRAINT fk_symptome FOREIGN KEY (id_symptome) REFERENCES symptome(id),   
    PRIMARY KEY (id_consultation,id_symptome)
);

CREATE TABLE ordonnance(
    id SERIAL PRIMARY KEY,
    id_consultation INT NOT NULL,
    CONSTRAINT fk_consultation_ordonnance FOREIGN KEY (id_consultation) REFERENCES consultation(id) ON DELETE CASCADE
);

CREATE TABLE medicament_ordonnance(
    id_ordonnance INT NOT NULL,
    id_medicament INT NOT NULL,
    posologie TEXT NOT NULL,
    nb_jours INT NOT NULL,
    PRIMARY KEY (id_ordonnance,id_medicament),
    CONSTRAINT fk_id_ordonnance_mo FOREIGN KEY (id_ordonnance) REFERENCES ordonnance(id) ON DELETE CASCADE,
    CONSTRAINT fk_id_medicament_mo FOREIGN KEY (id_medicament) REFERENCES medicament(id),
    CONSTRAINT ck_nb_jours CHECK (nb_jours > 0 )
);


CREATE TABLE maladie_symptome(
    id_maladie INT NOT NULL,
    id_symptome INT NOT NULL,
    CONSTRAINT fk_maladie_ms FOREIGN KEY (id_maladie) REFERENCES maladie(id) ON DELETE CASCADE,
    CONSTRAINT fk_symptome_ms FOREIGN KEY (id_symptome) REFERENCES symptome(id) ON DELETE CASCADE
);

CREATE TABLE patient_maladie(
    id SERIAL PRIMARY KEY,
    id_patient INT NOT NULL REFERENCES patient(id) ON DELETE CASCADE,
    id_maladie INT NOT NULL REFERENCES maladie(id),
    date_diagnostic DATE NOT NULL DEFAULT CURRENT_DATE,
    date_guerison DATE,  -- NULL = toujours malade
    CHECK (date_guerison IS NULL OR date_guerison >= date_diagnostic)
);

CREATE TABLE compte(
    id_compte SERIAL PRIMARY KEY,
    id_identite INT NOT NULL,
    login VARCHAR(100) NOT NULL,
    password_hash VARCHAR(500) NOT NULL,
    CONSTRAINT fk_compte_identite FOREIGN KEY (id_identite) REFERENCES identite(id)
);

/*modification*/
ALTER TABLE identite_role ADD COLUMN deleted_at TIMESTAMP;
ALTER TABLE identite_role ALTER COLUMN deleted_at DROP DEFAULT;
UPDATE identite_role SET deleted_at = NULL 
/*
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

*/

/*ALTER TABLE identite ADD COLUMN id_genre INT;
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
ALTER TABLE fiche_patient ADD COLUMN pouls INT;
ALTER TABLE fiche_patient ADD COLUMN poids DECIMAL(10,2);
ALTER TABLE fiche_patient ALTER COLUMN pouls SET NOT NULL;
ALTER TABLE fiche_patient ALTER COLUMN poids SET NOT NULL;
ALTER TABLE patient ALTER COLUMN code_patient VARCHAR(50) GENERATED ALWAYS AS ('patient' || LPAD(id::text, 4, '0')) STORED UNIQUE
*/
