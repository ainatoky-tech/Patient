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

