# AP4B

```markdown
# Les Aventuriers de l'UTBM (AP4B)

Adaptation numérique et multijoueur du jeu de société *Les Aventuriers du Rail*, transposée sur le campus de l'**UTBM (Belfort)** et développée en **Java** dans le cadre de l'UV **AP4B**.
Projet développé par Mohamed Youssef KOUBAA et Guinchard Mathis

> **État actuel du dépôt :** Ce dépôt contient l'intégralité du cœur applicatif (modèle du jeu, moteur de règles, architecture réseau multijoueur, système de sauvegarde/reprise) ainsi que la modélisation UML. La **Partie 5** (interface graphique **Java Swing** et branchement du point d'entrée dans `Main.java`) n'est pas encore intégrée.

---

## Fonctionnalités implémentées

* **Modélisation du campus UTBM (`Plateau`, `PointAcces`, `Chemin`)** : graphe représentant 10 bâtiments du campus de Belfort (`ME`, `F`, `B`, `E`, `I`, `C`, `A`, `H`, `D`, `G`) reliés par des chemins colorés ou neutres, avec recherche de connectivité (BFS) et calcul du plus long trajet.
* **Gestion de partie et des joueurs (`Jeux`, `Joueur`, `Type`, `Mission`)** :
  * 6 rôles jouables uniques (`ETUDIANT`, `PROF`, `ENTREPRISE`, `CHERCHEUR`, `SECURITE`, `AGENTENTRETIEN`) et cartes joker `DIRECTION`.
  * Gestion des 20 pions par joueur, des pioches de cartes *Badge* (dont 5 visibles) et *Mission*, de la défausse, des tours et du déclenchement de fin de partie.
* **Moteur de règles extensible (`EnginDesRegles`, `Regle`)** :
  * Encapsulation des actions (`Action` : `TIRERCARTE`, `CREERROUTE`, `TIRERMISSION`) via le patron **Commande** (`Coup`).
  * Validation et exécution des coups via le patron **Stratégie** (`RegleCreerRoute`, `ReglePiocherCarteBadge`, `ReglePiocherCartesMission`).
* **Calcul avancé des scores (`PointsJoueur`)** : décompte des points de routes, bonus de spécialité de rôle (`+1 pt`), validation ou pénalité des missions accomplies, et bonus de la plus grande route (`+10 pts`).
* **Architecture Multijoueur Client / Serveur (`Serveur`, `ClientJeu`)** : communication réseau par sockets TCP multithreadées, connexion par **Code Partie** (`000-000` converti dynamiquement en port réseau) et diffusion de l'état sérialisé `Jeux`.
* **Sauvegarde et reprise de partie (`GestionnaireSauvegarde`)** : persistance des parties au format `.sav` par sérialisation Java, avec répertoire de sauvegarde configurable (`~/.ap4b_utbm.properties`, par défaut `~/AP4B_Sauvegardes`).

---

## Structure du dépôt

Le projet est configuré avec **Apache Maven** (`pom.xml`) et prêt pour **Eclipse** (`.project`, `.classpath`, `.settings/`) :

```text
AP4B/
├── DiagrammesUML/
│   └── 02_Diagrammes_UML.md                # Diagrammes UML au format Mermaid
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── utbm/
│                   └── AP4Bproj/
│                       ├── Main.java       # Point d'entrée (en attente de l'UI Swing)
│                       └── model/
│                           ├── Action.java
│                           ├── Chemin.java
│                           ├── ClientJeu.java                !! à mettre dans un dossier "reseau" !!
│                           ├── Coup.java
│                           ├── GestionnaireSauvegarde.java   !! à mettre dans un dossier "reseau" !!
│                           ├── Jeux.java
│                           ├── Joueur.java
│                           ├── Mission.java
│                           ├── Plateau.java
│                           ├── PointAcces.java
│                           ├── PointsJoueur.java
│                           ├── Serveur.java                  !! à mettre dans un dossier "reseau" !!
│                           ├── Type.java
│                           └── Regles/
│                               ├── EnginDesRegles.java
│                               ├── Regle.java
│                               ├── RegleCreerRoute.java
│                               ├── ReglePiocherCarteBadge.java
│                               └── ReglePiocherCartesMission.java
├── pom.xml                                 # Configuration Maven (AP4B:AP4B:0.0.1-SNAPSHOT)
└── README.md
