--- select complexe pour les informations du patient :
SELECT 
    i.nom,
    i.prenom,
    i.age,
    r.titre as role,
    g.titre as gender,
    s.libelle as symptome,
    f.temperature,
    f.tension_dyastol,
    f.tension_systol,
    f.code_patient
FROM fiche_patient f 
FULL OUTER JOIN identite i ON i.id = f.id_identite
FULL OUTER JOIN genre g ON g.id = i.id_genre
FULL OUTER JOIN identite_role ir ON ir.id_identite = i.id
FULL OUTER JOIN roles r ON ir.id_role = r.id
FULL OUTER JOIN symptome s ON s.id = f.id_symptome
WHERE r.titre LIKE 'Patient'
;

-- select pour la listes des patients pris en charge par un médecin 
-- pas besoin de identite_role car on filtre déjà via le login donc 
SELECT 
    c.id_patient AS patient_id,
    c.id_medecin AS medecin_id,
    i.nom,
    i.prenom,
    i.age,
    i.adresse,
    g.id,
    g.titre,
    c.id_etablissement AS etablissement_id,
    e.nom AS etablissement
    c.date_consultation,
    c.temperature,
    c.poids,
    c.pouls,
    c.tension_systol AS tension_systol,
    c.tension_diastol AS tension_diastol,
FROM consultation c JOIN 
    etablissement e ON c.id_etablissement = e.id JOIN 
    identite i ON i.id = c.id_medecin JOIN 
    genre g ON  g.id = i.id_genre JOIN 
    patient p 




-- select pour les maladies et les symptôme qui devrait allé avec 
SELECT * FROM maladies;
SELECT 
    s.id AS symptome_id,
    s.libelle AS titre_symptome,
    m.titre AS maladie
FROM maladie m JOIN 
    maladie_symptome ms ON ms.id_maladie = m.id
    JOIN symptome s ON s.id = ms.id_symptome;