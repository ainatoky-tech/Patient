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

### Sprint 1
- Table patient (c'est le systeme qui met un identifiant unique).
- CRUD patient
- Gestion des roles (medecin, patient, anonyme)
- Fabriquer un modele de classification pour deduire la maladie a partir des symptomes et parametres (tension, temperature, genre homme/femme, age).
- lors de l'insertion de patient il enverra un message contenant l'id du client nouvellement créer dans le message brocker , il sera insérer dans la queue pour générer le qrcode

## Technologies
- Notre framework fait maison
- Micro services (Ex:vente, produit, stock), qui se communiquent par API, et ils peuvent avoir leurs propres basees et languages.

## Sprint 2 :

c'est une introduction au CDN l'appli web et les assets sont des service tiers (en gros permette un caching et utilisation des serveurs: genre si tel perso fait une action et le serveur ci fait )

le qrl sera pris par php et utilisera api en Endpoint  

récapitulatif
- faire un prog autonome en python

- main se connecte fait un select * from patient et génère le qrcode jpeg en fonction de l'url et on mettra le truc dans le virtualhost je crois  

le cdn dans le apache en virtualhost pour trouver le chemin pour chercher le truc (trouvez un moyen avec docker pour le faire franchement ) 
> compréhension perso : utilise le principe de mettre des fichiers photo dans un repertoire dans apache et lorsque tu taperas une url , mais cette fois adapte le avec docker

**petit plan :**   
on a un backend patient controlleur -> CRUD complet -> utilise le api du framework (retournant du json ) pour les méthodes de get   
le qrcode doit être sur la fiche du patient stocké dans un virtual host lorsqu'on veux voir le patient en scannant le qrcode générer 
(le chemin sera /usr/local/cdn/patient/[id]/qrcode/[id]-qrcode.jpg : prévoire un autre sous répertoire exament ou autre du genre /usr/local/cdn/patient/[id]/examen/[id]-qrcode.jpg )  
Le qrcode scanner servira de moyen de redirection vers une page en php accessible par (http://localhost:80(port au choix)/patient/[id])

NB: utilisé le même principe pour la photo du patient ainsi que son dossier  


## Sprint 3 :
couplé génération de qrcode , son enregistrement dans le cdn et la  sauvegarde de patient 
créer un programme qui génère un qrcode  
il y a une question de message brocker(interface à faire aussi)   
il y a 2 programmes qui discute avec lui producer et consumer (le producer est le programme autonome qui génère le qrcode et le consumer est le programme java qui va chercher le qrcode pour l'afficher sur la fiche du patient)  
La question de queue est de savoir comment le producer va envoyer le qrcode au consumer (le consumer va chercher le qrcode dans le cdn et l'affiche sur la fiche du patient)  
Le consumer demande la queue au producer et le producer lui envoie le qrcode (le producer va générer le qrcode et l'enregistrer dans le cdn et le consumer va chercher le qrcode dans le cdn et l'affiche sur la fiche du patient)   

**Consumer:** un programme en standalone , si un message arrive dans la queue, il va chercher le qrcode dans le cdn et l'affiche sur la fiche du patient et génère le qrcode et l'enregistre dans le cdn.  

faire un standalone qui consume le message brocker

le consumer doit toujours demander s'il y a un nouvel arrivage de message dans la queue 

## Sprint 4 : consultation médecin (pas d'analyse mais paramêtre et ordonnance seulement)
il faut montre la page résultant du qrcode , il faut montre les paramêtres du patient à tel date , et l'ordonnance qu'il y a à tel date  
il faut montrer: la température , le poids , le pouls , la tension artérielle pour les paramêtres  , il faut aussi montrer le médecin qui a effectuer l'ordonnance

table d'association consultation : médecin , patient , date et heure , etablissement médical 
1 consulation -> 1 paramêtre -> 1 ordonnance
donc pas de préscription médicale pour l'instant mais c'est la consultation 
mais pour l'instant il faut ajouté dans les consultations il faut les médicament ,leur nom seulement pour l'instant et mettre la posologie dans l'ordonnance, avec le nombre de jours que durera la prise de medoc  
une ordonnance -> plusieur medicament   
----

Rappel le lien url qui appelle une page php dans qrcode appelle une api(attention l'api est en java) et dans cette api permettre de consulter les listes de consultation par patient 
l'affichage du qrcode metter le dans le fiche patient .java et le qrcode on lui donne le qrcode pour permettre de consulter la page php dans le tel  
le api en java renvoie un json sur l'id concerné du patient  



## Deadline
Jusqu'a fin S6