# 🎵 Ecole de Musique - Projet JakartaEE

Mini-projet Spring Boot 3 pour la gestion d'une école de musique.
Projet de validation - Module Développement JakartaEE - Cycle ingénieur.

## 📚 Stack technique

- **Java 17+**
- **Spring Boot 3.3**
- **Spring Data JPA** / Hibernate
- **Thymeleaf**
- **H2** (base de données en mémoire)
- **Lombok**
- **Jakarta Bean Validation**

## 🏛️ Architecture (MVC)

```
src/main/java/com/ensa/ecolemusique/
├── entity/          # Entités JPA : Instrument, Prof, Cours
├── repository/      # Spring Data JPA repositories
├── service/         # Logique métier
├── controller/      # Contrôleurs Spring MVC
├── config/          # Converters, configuration MVC
├── DataLoader.java  # Pré-remplissage de la base
└── EcoleMusiqueApplication.java
```

## 🎯 Fonctionnalités

### CRUD complet
- **Instruments** : nom, famille, disponibilité
- **Professeurs** : nom, spécialité
- **Cours** : jour, heure, durée, niveau, professeur (ManyToOne)

### Filtrage (Spring Data JPA)
- Cours par **niveau** ET **jour**
- Instruments par **famille** ET **disponibilité**

### Dashboard (statistiques)
- Nombre de cours par semaine
- Nombre de cours par jour
- Popularité des instruments par famille
- Compteurs globaux

## 🎨 Interface (Thymeleaf + CSS)

- Fragments réutilisables : `navbar`, `footer`, `alert`
- Style **cute / whimsical / maximaliste** : couleurs pastel vibrantes, bords arrondis, ombres style neo-brutalism, typographie Caveat + Fredoka + Quicksand

## 🚀 Lancement

### Pré-requis
- JDK 17 ou plus
- Maven 3.6+

### Commandes
```bash
mvn spring-boot:run
```

L'application démarre sur **http://localhost:8080**

### URLs utiles
| URL | Description |
|---|---|
| `/` | Dashboard |
| `/cours` | Liste / filtrage des cours |
| `/cours/new` | Planifier un cours |
| `/profs` | Professeurs |
| `/instruments` | Instruments |
| `/h2-console` | Console H2 |

### Console H2
- JDBC URL : `jdbc:h2:mem:ecolemusiquedb`
- User : `sa`
- Password : *(vide)*

## 📦 Données de démo

Au premier démarrage, `DataLoader` insère :
- 12 instruments (4 familles)
- 5 professeurs
- 12 cours répartis sur la semaine

## 👩‍🎓 Auteur

Projet réalisé dans le cadre du module **Développement JakartaEE**
Cycle ingénieur - ENSA El Jadida.
