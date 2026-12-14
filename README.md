# ISEPCash — TP Java JDBC avec Maven

Projet préparé selon les consignes communiquées : Java 21+, Maven 3.9+, MySQL 8, base `isepcash`, utilisateur `isep`, mot de passe `isep`, et **Statement uniquement**.

## Classes obligatoires
- `ConnexionBD` : connexion à MySQL.
- `GestionComptes` : création de table et opérations SQL.
- `Compte` : classe modèle.
- `Main` : menu console.

## 1. Préparer MySQL

Avec un compte administrateur MySQL, exécuter :

```sql
CREATE DATABASE IF NOT EXISTS isepcash;
CREATE USER IF NOT EXISTS 'isep'@'localhost' IDENTIFIED BY 'isep';
GRANT ALL PRIVILEGES ON isepcash.* TO 'isep'@'localhost';
FLUSH PRIVILEGES;
```

Importer ensuite le schéma depuis la racine du projet :

```bash
mysql -u isep -p isepcash < database/schema.sql
```

Mot de passe : `isep`.

Pour charger les exemples :

```bash
mysql -u isep -p isepcash < database/data.sql
```

Le script `database/alter_table.sql` illustre l'exercice ALTER TABLE.

## 2. Lancer le projet

Dans le terminal, à la racine (dossier contenant `pom.xml`) :

```bash
java -version
mvn -version
mvn clean compile
mvn exec:java
```

Le menu console permet d'effectuer INSERT, SELECT, UPDATE, DELETE et ALTER TABLE.

## 3. Arborescence

```text
ISEPCash/
├── pom.xml
├── README.md
├── REPONSES.md
├── .gitignore
├── database/
│   ├── schema.sql
│   ├── data.sql
│   └── alter_table.sql
└── src/main/
    ├── java/sn/isepcash/
    │   ├── ConnexionBD.java
    │   ├── GestionComptes.java
    │   ├── Compte.java
    │   └── Main.java
    └── resources/db.properties
```

## 4. Important : Statement

Le code emploie `Statement` comme demandé et ne contient pas de `PreparedStatement`. Pour un vrai logiciel, `PreparedStatement` serait préférable pour se protéger contre les injections SQL ; ici, la contrainte du TP est prioritaire.

## 5. Dépôt GitHub privé

Créer un dépôt privé nommé `tp-jdbc-` (si le nom est disponible), puis exécuter en remplaçant `VOTRE-COMPTE` par votre identifiant GitHub :

```bash
git init
git add .
git commit -m "Initialisation du TP ISEPCash"
git branch -M main
git remote add origin https://github.com/VOTRE-COMPTE/tp-jdbc-.git
git push -u origin main
```

Sur GitHub : **Settings → Collaborators → Add people**, rechercher `pape1283` et envoyer l'invitation. Garder le dépôt en mode **Private**.
