# Configuration de l'environnement :  
- création de maven-multiversion pour le projet
- copie de vscode-server dans le maven-multiversion
- créer les volumes pour chaque conteneur java , php , http(jsais pas pour le stockage de qrcode je crois ou des images )
```bash

# a refaire pour une mise à jour de vscode-server après update vscode


docker run --rm --entrypoint sh -v maven-multiversion:/data javasimple:1.0 -c "
mkdir -p /data/testFramework/java21/vscode-server && 
mkdir -p /data/testFramework/php/vscode-server/extensions &&  
mkdir -p /data/testFramework/http/cdn/patientPhoto && 
mkdir -p /data/testFramework/http/cdn/patientQrc && 
mkdir -p /data/testFramework/python/vscode-server/extensions
"


docker run --rm -it -v volume-web:/source -v maven-multiversion:/target alpine sh -c "
cp -a /source/vscode-server/. /target/testFramework/python/vscode-server/
"
```

## concept créer un crud complet pour la liste des patients et la gestion des rôles 
Ici on ne demande pas de login donc à inclure directement dans le CRUD complet :  
- une liste de tout les patients (avec le code patient)
- une liste pour gérer les rôles 
- un CRUD pour insérer de nouveau patient

## Userflow
- Un login 
    - password_hash + login
**si Medecin:**  
- liste simple de tout les patients avec des codes patient qu'il gère
    - on click , il montre l'identité du patient avec un qrcode qui redirige vers la fiche du patient en php une fois scanner
    - un bouton voir plus pour voir en directe la fiche du patient en java 
    - un bouton voir les consultations et affiche les consultations effecuter par le patient
- un formulaire qui permet de faire une consultation pour n'importe quel patient   
**NB :** il implique aussi de voir les médecins collègue qu'il traite comme patient(les autres médecin aussi le voit s'il est aussi un de leurs patients)

**si Patient**  
- il voit une liste de toute ces consultations 
- on click sur une de ces consultations il verra les détails de cette consultation 
    - NB : les consultations lui concernant seront par ordre du récent au plus ancien

**si administrateur**  
- une liste de tout les médecins
    - une suppression en deux phases : mise en corbeille , suppression définitive(une fois dans la corbeille)
    - une réhabilitation : un bouton restore pour remettre un personnel médicale en activité 
- un formulaire qui enregistre un nouveau membre du personnel médicale 

**si anonyme :** rien 