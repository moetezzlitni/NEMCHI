# NEMCHI (نمشي) — Projet Java + Spring Boot + HTML/CSS

NEMCHI (نمشي) est une application web tunisienne de gestion et de location de véhicules électriques. Le projet réunit le backend Java et l'interface HTML/CSS dans une seule application Spring Boot.

## 1. Technologies
- Java 17
- Spring Boot 3.4.4
- Spring MVC (contrôleurs HTTP)
- Thymeleaf (liaison Java / HTML)
- HTML5 et CSS3
- Maven

Aucune base de données n'est utilisée. Les véhicules et les réservations sont stockés dans des `ArrayList` en mémoire. Les données sont réinitialisées au redémarrage de l'application.

## 2. Lancer le projet dans IntelliJ IDEA
1. Décompressez `NEMCHI.zip`.
2. Ouvrez le dossier `NEMCHI` dans IntelliJ IDEA.
3. Vérifiez que le JDK 17 est installé et sélectionné dans **File > Project Structure > Project SDK**.
4. Attendez que Maven télécharge les dépendances.
5. Ouvrez `src/main/java/com/greenmove/GreenmoveApplication.java`.
6. Cliquez sur le triangle vert à côté de `main`, puis **Run**.
7. Ouvrez `http://localhost:8080` dans votre navigateur.

Vous pouvez aussi lancer depuis un terminal placé à la racine du projet :
```bash
mvn spring-boot:run
```

## 3. Pages
- `/` : page d'accueil publique
- `/vehicles` : liste, filtre et gestion des véhicules
- `/vehicles/add` : ajout d'un véhicule
- `/rentals` : suivi des locations, retours et annulations
- `/rentals/add` : création d'une location
- `/dashboard` : statistiques de gestion

## 4. Fonctionnalités
- Ajouter, modifier, filtrer et supprimer les véhicules.
- Trois catégories : vélo, scooter et voiture électrique.
- Créer une réservation avec les informations du client.
- Calculer le prix selon le type de véhicule et le nombre de jours.
- Bloquer un véhicule pendant une location active.
- Retourner ou annuler une location et rendre le véhicule disponible.
- Empêcher la suppression d'un véhicule qui est actuellement loué.
- Afficher les statistiques du parc et des locations.

## 5. Concepts Java à présenter
- **Encapsulation** : attributs privés et accesseurs.
- **Héritage** : `VeloElectrique`, `ScooterElectrique` et `VoitureElectrique` héritent de `Vehicule`.
- **Classe abstraite** : `Vehicule` définit un contrat commun.
- **Redéfinition** : chaque sous-classe redéfinit `calculerPrixLocation()`, `getType()` et `getIcone()`.
- **Polymorphisme** : les services manipulent une collection de `Vehicule`, contenant différents types concrets.
- **Enum** : `StatutReservation` et `TypeVehicule`.
- **ArrayList / Generics** : stockage temporaire des véhicules et réservations.
- **Stream / Comparator** : filtrage et tri des collections.
- **Exceptions** : validation des règles métier.
- **Injection de dépendances** : Spring fournit les services aux contrôleurs via leurs constructeurs.

## 6. Devise et règles de calcul du prix
Tous les prix de l’application sont affichés en **dinars tunisiens (DT)**. Les tarifs de départ sont des exemples de démonstration : vélo 25–35 DT/jour, scooter 45–55 DT/jour et voiture 120 DT/jour. Ils peuvent être modifiés depuis la gestion des véhicules.
- Vélo : prix journalier × nombre de jours.
- Scooter : prix journalier × nombre de jours + 3 DT de frais de service.
- Voiture : prix journalier × nombre de jours + 10 DT de frais de nettoyage.

Ces montants sont des règles de démonstration choisies pour le projet, pas des tarifs commerciaux réels.

## 7. Structure
```text
src/main/java/com/greenmove/
  GreenmoveApplication.java (nom de classe conservé pour éviter de casser le lancement IntelliJ)
  model/
    Vehicule.java
    VeloElectrique.java
    ScooterElectrique.java
    VoitureElectrique.java
    Client.java
    Reservation.java
    TypeVehicule.java
    StatutReservation.java
  service/
    VehiculeService.java
    ReservationService.java
  controller/
    HomeController.java
    DashboardController.java
    VehiculeController.java
    ReservationController.java

src/main/resources/
  templates/
    fragments.html
    index.html
    dashboard.html
    vehicles.html
    vehicle-form.html
    vehicle-edit.html
    rentals.html
    rental-form.html
  static/css/style.css
```

## 8. Limites connues
- Les données disparaissent quand l'application s'arrête (choix volontaire du projet, sans base de données).
- L'application est un prototype universitaire et ne comprend pas d'authentification ni de gestion de paiement.
- Tous les tarifs sont affichés en dinars tunisiens (DT, code devise TND). Les tarifs initiaux sont des exemples de démonstration adaptés au contexte tunisien, et non des prix commerciaux garantis.


## Validation des formulaires (exigence du mini-projet)

Les formulaires utilisent les contraintes HTML (`required`, `type="email"`, `min`, `max`, `maxlength`) et le script `static/js/form-validation.js`. Avant l'envoi, le script vérifie chaque champ avec `checkValidity()`, ajoute les classes Bootstrap `is-invalid` / `is-valid` et bloque l'envoi si un champ est incorrect. Le navigateur contrôle aussi les contraintes HTML. Les contrôleurs Java conservent des vérifications côté serveur : la validation côté navigateur ne remplace jamais le contrôle côté serveur.

## Bootstrap

Bootstrap 5.3.3 est chargé par CDN dans les pages HTML. Les champs utilisent `form-control` et `form-select`, et le bundle JavaScript Bootstrap est chargé en bas de page. Une connexion Internet est nécessaire pour charger Bootstrap depuis le CDN.

## Démonstration conseillée au professeur

1. Ouvrir **Véhicules > Ajouter** et essayer d'envoyer le formulaire vide : le navigateur bloque l'envoi.
2. Saisir un prix négatif ou une autonomie égale à zéro : la contrainte HTML bloque l'envoi.
3. Ouvrir **Locations > Nouvelle location** et saisir une adresse e-mail invalide : l'envoi est bloqué.
4. Créer une location valide, puis montrer que le véhicule devient indisponible.
5. Expliquer que les données sont conservées en mémoire et sont réinitialisées au redémarrage.

## Fixes in this revision
- Fixed duplicate `class` attributes in rental, vehicle-create, and vehicle-edit forms (the Thymeleaf parsing error).
- Removed duplicate Bootstrap/validation script inclusion from the shared footer fragment; each page loads its scripts once.
- Kept the existing NEMCHI styling, routes, Java package names, and in-memory data design.
