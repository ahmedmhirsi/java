# 🚀 Lancer SmartNexus - Desktop & Web

## 📋 Deux modes disponibles

### 1️⃣ **Mode Desktop (JavaFX)** - Interface Riche
```bash
# Lancer l'application JavaFX
mvn javafx:run
```
**Ou depuis IntelliJ:**
- Clic droit sur `SmartNexusApp.java` → Run

**Fonctionnalités:**
- ✅ Interface native Windows/Mac/Linux
- ✅ Performance optimale
- ✅ Notifications système
- ✅ Raccourcis clavier
- 🎨 **Theme Dark/Meme activé!**

---

### 2️⃣ **Mode Web (Spring Boot + Thymeleaf)**
```bash
# Lancer le serveur web
mvn spring-boot:run
```

**Accéder dans navigateur:**
- http://localhost:8085
- http://localhost:8085/dashboard
- http://localhost:8085/calendar
- http://localhost:8085/channels
- http://localhost:8085/meetings
- http://localhost:8085/polls

**Fonctionnalités:**
- ✅ Accessible depuis n'importe quel appareil
- ✅ Responsive (mobile/tablet)
- ✅ Pas d'installation requise
- 🎨 **Theme Dark/Meme identique!**

---

## 🎨 Design Dark Theme - Meme Style

Les deux versions utilisent le **même design**:

| Élément | Desktop (JavaFX) | Web (Thymeleaf) |
|---------|-----------------|-----------------|
| Background | `#0f172a` (navy) | `#0f172a` (navy) |
| Cards | `#1e293b` + border | `#1e293b` + border |
| Accent Blue | `#3b82f6` | `#3b82f6` |
| Accent Orange | `#f97316` | `#f97316` |
| Gradient Text | ✅ | ✅ |
| Hover Glow | ✅ | ✅ |

---

## 🔧 Compilation et Tests

### Compiler tout le projet
```bash
mvn clean compile
```

### Compiler + tests
```bash
mvn clean test
```

### Créer le JAR exécutable
```bash
mvn clean package
```

**JAR Desktop:**
```bash
java -jar target/smartnexus-app-1.0.0.jar
```

**JAR Web:**
```bash
java -jar target/smartnexus-app-1.0.0.jar --server.port=8085
```

---

## 🐛 Résolution de problèmes

### Erreur: "JavaFX runtime components are missing"
```bash
# Windows
mvn javafx:run

# Si ça ne marche pas, ajouter dans pom.xml:
# <javafx.platform>win</javafx.platform>
```

### Erreur: "Port 8085 already in use"
```bash
# Changer le port dans application.properties:
server.port=8086
```

### Erreur: "Cannot load CSS"
```bash
# Vérifier que le fichier existe:
ls src/main/resources/styles/smartnexus-dark.css
```

---

## 📁 Structure des fichiers importants

```
src/main/
├── java/
│   ├── com/smartnexus/ui/SmartNexusApp.java       # 🖥️ Desktop Main
│   └── com/smartnexus/web/                        # 🌐 Web Controllers
│       ├── SmartNexusWebApplication.java
│       └── controller/
├── resources/
│   ├── styles/
│   │   └── smartnexus-dark.css                   # 🎨 Theme Dark (Desktop)
│   ├── templates/                                # 🌐 Web Pages
│   │   ├── dashboard.html
│   │   ├── calendar.html
│   │   ├── channels.html
│   │   ├── meetings.html
│   │   └── polls.html
│   └── static/css/
│       └── smartnexus-theme.css                  # 🎨 Theme Dark (Web)
└── resources/views/                               # 🖥️ Desktop FXML
    ├── MainView.fxml
    ├── MeetingDialog.fxml
    └── ChannelDialog.fxml
```

---

## 🎯 Comparaison visuelle

### Desktop (JavaFX)
- Application native dans une fenêtre
- Menu bar en haut
- Sidebar à gauche
- Style CSS JavaFX

### Web (Thymeleaf)
- Navigateur web (Chrome, Firefox, Edge)
- Header sticky en haut
- Sidebar fixe à gauche
- Style CSS standard + Bootstrap

**Les deux ont le même look dark + couleurs vives!** 🎨

---

## 💡 Conseil d'utilisation

**Développement local:** Utilisez le **Mode Desktop** (plus rapide)

**Démonstration/Partage:** Utilisez le **Mode Web** (accessible partout)

**Production:** Déployez le **Mode Web** sur un serveur

---

**Made with 💙 by SmartNexus Team**
🔥 *"Same design, two platforms!"*
