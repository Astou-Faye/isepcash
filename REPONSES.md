# REPONSES — TP Java JDBC avec Maven : ISEPCash

## 1. Définition de JDBC
JDBC (*Java Database Connectivity*) est une API Java qui permet à un programme Java de communiquer avec une base de données relationnelle : ouvrir une connexion, exécuter des requêtes SQL et lire les résultats.

Les principaux objets utilisés :
- `Connection` : connexion à la base ;
- `Statement` : exécution d'une instruction SQL ;
- `ResultSet` : lecture des lignes retournées par SELECT.

## 2. Connexion à MySQL
Paramètres du TP :
- Base : `isepcash`
- URL : `jdbc:mysql://localhost:3306/isepcash`
- Utilisateur : `isep`
- Mot de passe : `isep`

La classe `ConnexionBD` lit le fichier `db.properties` puis utilise `DriverManager.getConnection(url, user, password)`.

## 3. CREATE TABLE
```sql
CREATE TABLE compte (
    numero INT AUTO_INCREMENT PRIMARY KEY,
    titulaire VARCHAR(100) NOT NULL,
    type VARCHAR(40) NOT NULL,
    solde DECIMAL(15,2) NOT NULL DEFAULT 0.00
);
```
`numero` est la clé primaire et s'incrémente automatiquement. `titulaire` contient le nom du client, `type` le type de compte et `solde` le montant du compte.

## 4. INSERT
```sql
INSERT INTO compte (titulaire, type, solde)
VALUES ('Aminata Ndiaye', 'EPARGNE', 150000.00);
```
Cette requête ajoute un compte. Dans le programme, elle est exécutée avec `Statement.executeUpdate()`.

## 5. SELECT
```sql
SELECT numero, titulaire, type, solde
FROM compte
ORDER BY numero;
```
Cette requête affiche les comptes. Le programme lit le résultat avec un `ResultSet` et crée un objet `Compte` pour chaque ligne.

## 6. UPDATE
```sql
UPDATE compte
SET solde = 175000.00
WHERE numero = 1;
```
Cette requête modifie le solde du compte numéro 1. La condition WHERE évite de modifier tous les comptes.

## 7. DELETE
```sql
DELETE FROM compte
WHERE numero = 1;
```
Cette requête supprime le compte numéro 1. Il faut préciser WHERE pour ne pas supprimer toutes les lignes.

## 8. ALTER TABLE
```sql
ALTER TABLE compte
ADD COLUMN date_creation TIMESTAMP DEFAULT CURRENT_TIMESTAMP;
```
Cette instruction ajoute une colonne `date_creation` à la table existante. Elle est disponible dans le menu du programme.

## 9. Rôle des quatre classes obligatoires

| Classe | Rôle |
|---|---|
| `ConnexionBD` | Établir la connexion JDBC avec MySQL |
| `Compte` | Représenter un compte et ses quatre champs |
| `GestionComptes` | Regrouper les opérations SQL sur la table compte |
| `Main` | Démarrer l'application et afficher le menu |

## 10. Pourquoi fermer les ressources ?
Les connexions, objets Statement et ResultSet doivent être fermés après utilisation afin de libérer les ressources. Le projet utilise `try-with-resources` pour assurer cette fermeture, même en cas d'erreur.

## 11. Commandes Maven
```bash
mvn clean
mvn compile
mvn exec:java
```
`clean` nettoie les anciens fichiers compilés, `compile` compile les sources et `exec:java` lance la classe principale configurée dans `pom.xml`.

## 12. Conclusion
Le TP permet de pratiquer la connexion Java-MySQL avec JDBC et Maven, puis les principales opérations SQL : CREATE TABLE, INSERT, SELECT, UPDATE, DELETE et ALTER TABLE. Les requêtes du projet sont exécutées avec `Statement`, conformément à la consigne.
