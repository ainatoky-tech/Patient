# CRUD Patient — exemple avec le framework MVC

Application web minimale (JSP + JDBC/PostgreSQL) qui utilise le framework MVC
de `../FRAMEWORK` sans le modifier.

## Prérequis

- JDK 21+
- Tomcat 10.1+ (`jakarta.servlet`, pas `javax.servlet`)
- PostgreSQL avec une base `patients_db`

## Base de données

```bash
psql -U postgres -c "CREATE DATABASE patients_db;"
```

La table est créée automatiquement au démarrage :

```sql
CREATE TABLE IF NOT EXISTS patients (
    id             BIGSERIAL PRIMARY KEY,
    nom            VARCHAR(100) NOT NULL,
    prenom         VARCHAR(100) NOT NULL,
    date_naissance DATE NOT NULL,
    telephone      VARCHAR(30),
    email          VARCHAR(150)
);
```

Renseigne les identifiants dans `src/main/webapp/WEB-INF/application.properties` :

```properties
db.url=jdbc:postgresql://localhost:5432/patients_db
db.user=postgres
db.password=postgres

# Clé attendue dans le header X-API-KEY de GET /api/patients
api.key=qrcode-secret-2026
```

## Compilation / déploiement

```bash
./deploy.sh
```

Le script compile en Java 21 avec `-parameters` (indispensable pour le data-binding
du framework), produit `patient-crud.war` et le copie dans Tomcat.

Par défaut il cible `/home/ianjara/Dev/Utils/Tomcat_10`. Pour utiliser une autre installation :

```bash
TOMCAT_HOME=/chemin/vers/tomcat ./deploy.sh
```

Si Tomcat n'est pas trouvé, le WAR est quand même généré.

Ensuite ouvrir : <http://localhost:8080/patient-crud/patients>

## Routes

| Méthode | URL | Rôle |
|---|---|---|
| GET | `/` | redirection vers `/patients` |
| GET | `/patients` | liste des patients |
| GET | `/patients/create` | formulaire de création |
| POST | `/patients/create` | insertion |
| GET | `/patients/edit?id=1` | formulaire de modification |
| POST | `/patients/update` | mise à jour |
| GET | `/patients/delete?id=1` | suppression |
| GET | `/patients/fiche?id=1` | fiche en lecture seule (cible du QR) |
| GET | `/api/patients` | JSON des patients, protégé par `X-API-KEY` |

> Le framework ne gère que `GET` et `POST` et ne supporte pas les variables
> d'URL (`/patients/{id}`) ni le verbe `DELETE` : l'identifiant passe donc en
> query string et la suppression utilise une route GET dédiée.

## Structure

```text
src/main/java/
├── controller/PatientController.java   # routes du CRUD (appelle le service)
├── service/PatientService.java         # validation + logique métier
├── dao/
│   ├── Database.java                   # connexions JDBC + schéma
│   └── PatientDAO.java                 # SELECT/INSERT/UPDATE/DELETE
├── listener/DatabaseInitListener.java  # init JDBC + table au démarrage
└── model/Patient.java                  # entité (binding + JSP)
src/main/webapp/
├── WEB-INF/
│   ├── web.xml                         # listener + FrontControllerServlet
│   ├── application.properties          # config framework + PostgreSQL
│   └── views/                          # patients.jsp, patient-form.jsp, fiche.jsp, error.jsp
└── assets/style.css

qr-generator/                           # programme autonome (Python)
├── generate_qrcodes.py
├── config.ini
├── run.sh
└── vendor/qrcode/                      # librairie QR embarquée
```

`lib/` contient les JARs nécessaires (framework, Jackson, JSTL, driver PostgreSQL).
`compile/` contient l'API Servlet uniquement pour la compilation : elle n'est
**pas** copiée dans `WEB-INF/lib` car Tomcat la fournit.

## Génération des QR codes

Le script Python interroge `GET /api/patients` avec le header `X-API-KEY`
(la valeur doit être identique à `api.key` dans `application.properties`),
puis écrit pour chaque patient :

```text
/srv/cdn/patient/{id}/qrcode/{id}-qrcode.jpg
```

Configuration dans `qr-generator/config.ini` :

```ini
[api]
url = http://localhost:8080/patient-crud/api/patients
key = qrcode-secret-2026

[qr]
base_url = http://localhost:8080/patient-crud/patients/fiche?id={id}
size = 320

[storage]
dir = /srv/cdn/patient
```

Usage :

```bash
cd qr-generator
./run.sh            # ignore les fichiers déjà présents
./run.sh --force    # réécrit tous les QR codes
```

La librairie `qrcode` est fournie dans `vendor/` (Pillow doit être disponible,
ce qui est le cas sur cette machine). Aucun `pip install` n'est nécessaire.

Préparer le dossier de sortie et le cron :

```bash
sudo mkdir -p /srv/cdn
sudo chown -R $USER /srv/cdn
```

```cron
0 * * * * flock -n /tmp/qr-generator.lock /home/ianjara/Dev/L3/S5/Framework/Extra/qr-generator/run.sh >> /var/log/qr-generator.log 2>&1
```
