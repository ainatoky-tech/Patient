**NB :** un seul dépot dans github même pour le programme autonome  
# Antecedant medical


## Objectif
Gerer les patients

---
## Patient
- possede un identifiant unique avec un QR code (url) associe
- la personne entre ses symptomes
---
## comment
- On va dans un url (php) qui appelle un webservice (en java) qui demande l'information de la personne
- Quand la personne entre dans la plateforme (java) et tape l'url, il pourra voir toutes les informations.
---
## A faire

### Sprint 0
- Table patient (c'est le systeme qui met un identifiant unique).
- CRUD patient
- Gestion des roles (medecin, patient, anonyme)
- Fabriquer un modele de classification pour deduire la maladie a partir des symptomes et parametres (tension, temperature, genre homme/femme, age).
----
## Deadline
Jusqu'a fin S6

## Technologies
- Notre framework fait maison
- Micro services (Ex:vente, produit, stock), qui se communiquent par API, et ils peuvent avoir leurs propres basees et languages.

## Sprint 2 :

c'est une introduction au CDN l'appli web et les assets sont des service tiers (en gros permette un caching et utilisation des serveurs: genre si tel perso fait une action et le serveur ci fait )

le qrl sera pris par php et utilisera api en Endpoint  

récapitulatif
- faire un prog autonome (main) en C++ 

- main se connecte fait un select * from patient et génère le qrcode jpeg en fonction de l'url et on mettra le truc dans le virtualhost je crois  

le cdn dans le apache en virtualhost pour trouver le chemin pour chercher le truc (trouvez un moyen avec docker pour le faire franchement ) 
> compréhension perso : utilise le principe de mettre des fichiers photo dans un repertoire dans apache et lorsque tu taperas une url , mais cette fois adapte le avec docker

**petit plan :**   
on a un backend patient controlleur -> CRUD complet -> utilise le api du framework (retournant du json ) pour les méthodes de get   
le qrcode doit être sur la fiche du patient stocké dans un virtual host lorsqu'on veux voir le patient en scannant le qrcode générer 
(le chemin sera /usr/local/cdn/patient/[id]/qrcode/[id]-qrcode.jpg : prévoire un autre sous répertoire exament ou autre du genre /usr/local/cdn/patient/[id]/examen/[id]-qrcode.jpg )  
Le qrcode scanner servira de moyen de redirection vers une page en php accessible par (http://localhost:80(port au choix)/patient/[id])

NB: utilisé le même principe pour la photo du patient ainsi que son dossier  
