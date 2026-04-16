# 🎨 SmartNexus - Design Improvements v2.0

## ✨ Améliorations du Design Desktop (JavaFX)

### **Nouveau fichier CSS:** `smartnexus-dark-v2.css`

---

## 🎯 Ce qui a été amélioré

### 1. **Variables CSS enrichies**
```css
/* Plus de couleurs d'accent */
-accent-blue-light: #60a5fa
-accent-green-light: #34d399
-accent-orange-light: #fbbf24
-accent-red-light: #f87171
```

### 2. **Effets d'ombre améliorés**
```css
-shadow-sm: petit effet pour éléments légers
-shadow-md: effet moyen pour cartes
-shadow-lg: grand effet pour hover
-shadow-glow-blue: halo bleu pour focus
-shadow-glow-orange: halo orange pour boutons primaires
```

### 3. **Nouveaux styles de boutons**

| Classe | Description | Effet |
|--------|-------------|-------|
| `btn-primary` | Orange gradient | Glow au hover |
| `btn-secondary` | Gris avec bordure | Changement de couleur au hover |
| `btn-ghost` | Transparent | Hover background |
| `btn-icon` | Bouton carré 40x40 | Parfait pour icônes |

### 4. **Badges de statut**
```css
.btn-status-blue    /* Info */
.btn-status-green   /* Success */
.btn-status-orange  /* Warning */
.btn-status-red     /* Danger */
```

### 5. **Champs de formulaire améliorés**
- Focus avec glow bleu
- Hover avec changement de bordure
- ComboBox avec dropdown stylisé
- DatePicker avec calendrier dark

### 6. **Composants de navigation**
```css
.nav-button         /* Bouton sidebar avec indicateur actif */
.nav-badge          /* Badge de notification */
.user-profile       /* Section utilisateur en bas */
```

### 7. **Cartes statistiques**
```css
.stat-card-primary  /* Bordure bleue */
.stat-card-success  /* Bordure verte */
.stat-card-warning  /* Bordure orange */
.stat-card-info     /* Bordure violette */
stat-card-danger    /* Bordure rouge */
```

### 8. **ListView & TableView stylisés**
- Background dark
- Hover sur lignes
- Sélection avec couleur d'accent
- Headers de table stylisés

### 9. **ScrollBars custom**
- Track transparent
- Thumb avec couleur tertiaire
- Hover et pressed states

### 10. **Tooltips modernes**
- Background dark
- Bordure subtile
- Ombre portée

### 11. **Dialog Panes**
- Header avec background différent
- Footer avec bordure
- Border-radius cohérent

### 12. **Composants de formulaire avancés**
```css
/* CheckBox & RadioButton */
.checkbox, .radio-button

/* Slider */
.slider

/* ProgressBar */
.progress-bar

/* Spinner */
.spinner

/* TitledPane */
.titled-pane

/* TabPane */
.tab-pane
```

---

## 🚀 Comment utiliser

### **Lancer l'application avec le nouveau design:**

```bash
mvn javafx:run
```

Le CSS v2 se charge automatiquement!

---

## 📋 Classes CSS disponibles

### **Layout principal**
```css
.main-container     /* Container principal */
.sidebar            /* Barre latérale */
.header             /* En-tête */
.content-area       /* Zone de contenu */
```

### **Typographie**
```css
.label-primary      /* Texte principal */
.label-secondary    /* Texte secondaire */
.label-muted        /* Texte atténué */
.page-title         /* Titre de page grand */
.page-title-gradient /* Titre avec dégradé */
.page-subtitle      /* Sous-titre */
```

### **Cartes**
```css
.card               /* Carte de base */
.card-header        /* En-tête de carte */
.card-title         /* Titre de carte */
.card-body          /* Corps de carte */
.card-footer        /* Pied de carte */
```

### **Statistiques**
```css
.stat-card          /* Carte statistique */
.stat-card-primary  /* Avec bordure bleue */
.stat-card-success  /* Avec bordure verte */
.stat-card-warning  /* Avec bordure orange */
.stat-card-info     /* Avec bordure violette */
.stat-card-danger   /* Avec bordure rouge */
.stat-icon          /* Icône de stat */
.stat-label         /* Label de stat */
.stat-value         /* Valeur de stat (grand nombre) */
.stat-change        /* Changement +/- */
```

### **Canaux**
```css
.channel-card       /* Carte de canal */
.channel-card-vocal /* Style vocal (bordure violette) */
.channel-icon-blue  /* Icône message */
.channel-icon-purple/* Icône vocal */
.channel-status-active /* Badge actif */
.channel-title      /* Titre du canal */
.channel-desc       /* Description */
```

### **Meetings**
```css
.meeting-card       /* Carte de meeting */
.meeting-status-planned    /* Statut planifié */
.meeting-status-inprogress /* Statut en cours */
.meeting-icon       /* Icône meeting */
.meeting-title      /* Titre meeting */
.meeting-meta       /* Métadonnées */
.meeting-duration   /* Badge durée */
.meeting-link       /* Lien Meet */
```

---

## 🎭 Exemple d'utilisation dans FXML

```xml
<!-- Carte statistique -->
<VBox styleClass="stat-card stat-card-primary">
    <Label text="📊 Total" styleClass="stat-label"/>
    <Label text="107" styleClass="stat-value"/>
    <Label text="+12%" styleClass="stat-change stat-change-positive"/>
</VBox>

<!-- Bouton primaire -->
<Button text="Nouveau Meeting" styleClass="btn-primary"/>

<!-- Champ de texte -->
<TextField promptText="Rechercher..." styleClass="text-field"/>

<!-- Carte de canal -->
<VBox styleClass="card channel-card">
    <HBox styleClass="card-header">
        <Label text="💬" styleClass="channel-icon-blue"/>
        <Label text="Général" styleClass="channel-title"/>
        <Label text="ACTIF" styleClass="channel-status-active"/>
    </HBox>
    <Label text="Canal principal" styleClass="channel-desc"/>
</VBox>
```

---

## 🎨 Palette de couleurs

### **Backgrounds**
```
-bg-primary:   #0f172a  (Navy foncé)
-bg-secondary: #1e293b  (Cards)
-bg-tertiary:  #334155  (Hover)
-bg-card:      #1e293b  (Same as secondary)
-bg-hover:     #252f47  (Hover plus clair)
-bg-input:     #0f172a  (Champs de saisie)
```

### **Accents**
```
-accent-blue:    #3b82f6  (Primary)
-accent-blue-light: #60a5fa
-accent-cyan:    #06b6d4  (Info)
-accent-purple:  #8b5cf6  (Vocal)
-accent-pink:    #ec4899  (Badges)
-accent-orange:  #f97316  (CTA)
-accent-orange-light: #fbbf24
-accent-green:   #10b981  (Success)
-accent-green-light: #34d399
-accent-yellow:  #f59e0b  (Active)
-accent-red:     #ef4444  (Danger)
-accent-red-light: #f87171
```

### **Textes**
```
-text-primary:   #f8fafc  (Blanc cassé)
-text-secondary: #94a3b8  (Gris clair)
-text-muted:     #64748b  (Gris moyen)
-text-dark:      #0f172a  (Pour fonds clairs)
```

---

## 🔧 Personnalisation

### **Changer la couleur primaire:**
```css
.root {
    -accent-blue: #votrecouleur;
}
```

### **Modifier les ombres:**
```css
.root {
    -shadow-lg: dropshadow(gaussian, rgba(0,0,0,0.6), 30, 0, 0, 10);
}
```

---

## 📱 Responsive

Le CSS est optimisé pour:
- ✅ Écrans larges (1920px+)
- ✅ Écrans standards (1366px)
- ✅ Laptops (1280px)

---

## 🎉 Résultat visuel

Avec ce CSS v2, vous obtenez:
- 🌙 **Dark theme cohérent** partout
- ✨ **Effets hover** sur toutes les cartes
- 🔥 **Glow effects** sur les boutons primaires
- 💎 **Typographie moderne** (Segoe UI/Inter)
- 🎨 **Couleurs d'accent vives** pour les badges
- 📊 **Stat cards** avec bordures colorées
- 📝 **Formulaires** avec focus glow
- 🗂️ **Listes** avec hover et sélection

---

## 🚀 Prochaines étapes

Pour utiliser ce design:

1. **Relancer l'application:**
   ```bash
   mvn javafx:run
   ```

2. **Admirez le nouveau look! 🎉**

**Note:** Le CSS se charge automatiquement depuis `SmartNexusApp.java`

---

**Made with 💙 and lots of CSS!**
