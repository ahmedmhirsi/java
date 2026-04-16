# Configuration de la base de données SmartNexus

## Étapes pour lier l'application à votre base de données MySQL

### 1. Vérifier votre configuration MySQL

Votre base de données est accessible via:
- **URL**: http://localhost:8081/phpmyadmin
- **Base de données**: smartnexus
- **Port MySQL**: 3306 (standard)

### 2. Configuration actuelle de l'application

Le fichier `src/main/resources/database.properties` est configuré pour:

```properties
db.url=jdbc:mysql://localhost:3306/smartnexus?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
db.username=root
db.password=
db.driver=com.mysql.cj.jdbc.Driver
```

### 3. Étapes de configuration

#### Étape 1: Vérifier que MySQL fonctionne
```bash
# Ouvrir un terminal et vérifier MySQL
mysql -u root -p
```

#### Étape 2: Importer le schéma de la base de données
1. Allez sur http://localhost:8081/phpmyadmin
2. Sélectionnez la base de données `smartnexus`
3. Cliquez sur "Importer"
4. Choisissez le fichier `smartnexus (1).sql`
5. Cliquez sur "Exécuter"

#### Étape 3: Mettre à jour les identifiants si nécessaire
Si votre MySQL utilise un mot de passe, modifiez `src/main/resources/database.properties`:

```properties
db.url=jdbc:mysql://localhost:3306/smartnexus?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
db.username=root
db.password=votre_mot_de_passe_mysql
db.driver=com.mysql.cj.jdbc.Driver
```

### 4. Vérification manuelle

#### Vérifier les tables dans phpMyAdmin
Dans phpMyAdmin, vérifiez que les tables suivantes existent:
- `meeting` (11 enregistrements)
- `message` (25+ enregistrements) 
- `channel` (13 enregistrements)

#### Structure des tables principales:

**Table `meeting`:**
- id_meeting (INT, Primary Key)
- titre (VARCHAR(150))
- date_debut (DATETIME)
- duree (INT)
- agenda (LONGTEXT)
- statut (VARCHAR(20))
- google_meet_link (VARCHAR(255))
- id_channel_vocal (INT)
- id_channel_message (INT)

**Table `message`:**
- id_message (INT, Primary Key)
- contenu (LONGTEXT)
- date_envoi (DATETIME)
- statut (VARCHAR(20))
- visibility (VARCHAR(20))
- attachment (VARCHAR(255))
- attachment_type (VARCHAR(50))
- id_channel (INT)
- deleted_at (DATETIME)
- is_moderated (TINYINT)
- author_name (VARCHAR(100))
- type (VARCHAR(20))

**Table `channel`:**
- id_channel (INT, Primary Key)
- nom (VARCHAR(100))
- type (VARCHAR(20))
- description (LONGTEXT)
- statut (VARCHAR(20))
- max_participants (INT)
- is_locked (TINYINT)

### 5. Tester la connexion

#### Option A: Avec Maven (recommandé)
```bash
mvn compile exec:java -Dexec.mainClass="com.smartnexus.util.DatabaseConnectionTest"
```

#### Option B: Avec l'application JavaFX
```bash
mvn javafx:run
```

L'application affichera le statut de connexion dans la barre d'état en bas.

### 6. Dépannage

#### Problèmes courants:

**"Access denied for user 'root'@'localhost'"**
- Ajoutez votre mot de passe MySQL dans `database.properties`

**"Communications link failure"**
- Vérifiez que MySQL est en cours d'exécution
- Vérifiez que le port 3306 est bien utilisé

**"Unknown database 'smartnexus'"**
- Créez la base de données `smartnexus` dans phpMyAdmin
- Importez le fichier SQL

**"Table doesn't exist"**
- Importez le schéma complet depuis `smartnexus (1).sql`

### 7. Configuration avancée

Si votre MySQL utilise un port différent ou une configuration spécifique:

```properties
# Pour un port différent
db.url=jdbc:mysql://localhost:8080/smartnexus?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true

# Pour un utilisateur différent
db.username=autre_utilisateur
db.password=son_mot_de_passe
```

### 8. Validation finale

Une fois configuré, vous devriez voir:
- \u2705 Connexion réussie dans les logs
- Les tables avec leurs données dans l'application
- "Connected" dans la barre d'état de l'interface JavaFX

### 9. Prochaine étape

Après avoir confirmé que la connexion fonctionne:
1. Lancez l'interface JavaFX: `mvn javafx:run`
2. Testez les opérations CRUD sur meetings, messages et channels
3. Vérifiez que les données apparaissent correctement dans phpMyAdmin

---

**Note importante**: Assurez-vous que votre serveur MySQL (probablement XAMPP, WAMP, ou similaire) est bien démarré et que le port 3306 n'est pas bloqué par un firewall.
