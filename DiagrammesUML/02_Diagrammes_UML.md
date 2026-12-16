
---

# Diagrammes UML — Les Aventuriers de l'UTBM

> **Astuce VS Code :** Ouvre l'apercu Markdown (`Ctrl + Shift + V` ou icone *Open Preview to the Side* en haut a droite) pour visualiser les 4 diagrammes avec l'extension **Mermaid Preview** et les exporter directement en **PNG / SVG** pour ton rapport PDF.

---

## 1. Diagramme de Cas d'Utilisation

```mermaid
flowchart LR
    J["Joueur"]

    subgraph System ["Les Aventuriers de l'UTBM"]
        UC1(["Choisir un role unique"])
        UC2(["Initialiser sa main : missions de depart"])
        UC3(["Piocher des cartes Badge"])
        UC3a(["Piocher une carte visible"])
        UC3b(["Piocher dans la pioche cachee"])
        UC4(["Construire un chemin"])
        UC5(["Piocher des cartes Mission"])
        UC5a(["Selectionner les missions conservees"])
        UC6(["Consulter le plateau et son score"])
        UC_VAL(["Valider les regles du coup"])
    end

    J --> UC1
    J --> UC2
    J --> UC3
    J --> UC4
    J --> UC5
    J --> UC6

    UC3a -->|"specialise"| UC3
    UC3b -->|"specialise"| UC3

    UC4 -.->|" include "| UC_VAL
    UC3 -.->|" include "| UC_VAL
    UC5 -.->|" include "| UC5a
```

---

## 2. Diagramme de Classes Complet

```mermaid
classDiagram
    class Type {
        <<enumeration>>
        ETUDIANT
        PROF
        ENTREPRISE
        CHERCHEUR
        SECURITE
        AGENTENTRETIEN
        DIRECTION
    }

    class Action {
        <<enumeration>>
        TIRERCARTE
        CREERROUTE
        TIRERMISSION
    }

    class PointAcces {
        -int x
        -int y
        -String code
        -String nom
        +getX() int
        +getY() int
        +getCode() String
        +getNom() String
    }

    class Chemin {
        -List~PointAcces~ points
        -int nbBadges
        -Type typeBadge
        -Joueur proprietaire
        +cartesBadgesPossibles() List~List~Type~~
        +estLibre() boolean
        +getPoints() int
    }

    class Mission {
        -PointAcces depart
        -PointAcces arrivee
        -String description
        -int points
        -boolean completee
        +getDepart() PointAcces
        +getArrivee() PointAcces
        +getDescription() String
        +getPoints() int
    }

    class Joueur {
        -int id
        -String nom
        -Type role
        -boolean estAdmin
        -int pionsRestants
        -int score
        -List~Type~ cartesBadges
        -List~Mission~ cartesMissions
        -List~Mission~ cartesAChoisir
        +getId() int
        +isEstAdmin() boolean
        +mettreCartesAChoisir(cartes: List~Mission~) void
        +getCartesAChoisir() List~Mission~
        +enleverCartesAchoisir() void
        +ajouterCarteMission(m: Mission) void
    }

    class Plateau {
        -List~PointAcces~ pointsAcces
        -List~Chemin~ chemins
        +initialiserCampusBelfort() void
        +sontRelies(j: Joueur, pa1: PointAcces, pa2: PointAcces) boolean
    }

    class Jeux {
        -String codePartie
        -ArrayList~Joueur~ joueurs
        -int indexJoueur
        -Set~Joueur~ joueursSansMission
        -Deque~Type~ cartesBadges
        -Deque~Mission~ cartesMissions
        -List~Type~ badgesVisibles
        -boolean jeuxACommence
        -Plateau plateau
        +obtenirCartesAChoisir(j: Joueur) ArrayList~Mission~
        +prochainJoueur() void
        +getJoueurEnCours() Joueur
        +aChoisitMission(j: Joueur) boolean
        +choisitMissionAvantDebut(j: Joueur) void
        +Acommence() boolean
        +retournerMissionAPile(aRemettre: List~Mission~) void
        +calculerScoresFinaux() void
    }

    class Coup {
        -Joueur joueur
        -ArrayList~Type~ cartesBadges
        -ArrayList~Mission~ cartesMission
        -Action typeCoup
        -Chemin chemin
        +tirerCarteBadge(j: Joueur, cartes: ArrayList~Type~) void
        +tirerCartesMission(j: Joueur, missions: ArrayList~Mission~) void
        +creerRoute(j: Joueur, c: Chemin, cartes: ArrayList~Type~) void
        +getTypeCoup() Action
        +getChemin() Chemin
        +getCartesBadges() ArrayList~Type~
        +getJoueur() Joueur
        +getCartesMission() ArrayList~Mission~
    }

    class EnginDesRegles {
        -ArrayList~Regle~ regles
        +traiterCoup(jeux: Jeux, coup: Coup) boolean
    }

    class Regle {
        <<interface>>
        +applicable(jeux: Jeux, coup: Coup) boolean
        +valider(jeux: Jeux, coup: Coup) boolean
        +appliquer(jeux: Jeux, coup: Coup) void
    }

    class RegleCreerRoute {
        +applicable(jeux: Jeux, coup: Coup) boolean
        +valider(jeux: Jeux, coup: Coup) boolean
        +appliquer(jeux: Jeux, coup: Coup) void
    }

    class ReglePiocherCarteBadge {
        +applicable(jeux: Jeux, coup: Coup) boolean
        +valider(jeux: Jeux, coup: Coup) boolean
        +appliquer(jeux: Jeux, coup: Coup) void
    }

    class ReglePiocherCartesMission {
        +applicable(jeux: Jeux, coup: Coup) boolean
        +valider(jeux: Jeux, coup: Coup) boolean
        +appliquer(jeux: Jeux, coup: Coup) void
    }

    class Serveur {
        -int port
        -Jeux jeux
        -List~Socket~ clients
        +envoyerEtat(jeux: Jeux) void
        -recevoirEtat(jeux: Jeux) void
        -ecouterClient(joueur: Joueur) void
    }

    class GestionnaireSauvegarde {
        -Path dossierSauvegarde
        +definirDossier(chemin: Path) void
        +sauvegarderJeux(jeux: Jeux, nomFichier: String) void
        +listerPartiesSauvegardees() List~String~
        +chargerJeux(nomFichier: String) Jeux
    }

    Jeux "1" *-- "1" Plateau
    Jeux "1" *-- "2..6" Joueur
    Jeux "1" o-- "*" Mission : cartesMissions
    Jeux "1" o-- "*" Type : cartesBadges

    Plateau "1" *-- "*" PointAcces
    Plateau "1" *-- "*" Chemin
    Chemin "1" *-- "2" PointAcces : points
    Chemin "0..*" --> "0..1" Joueur : proprietaire
    Chemin --> "0..1" Type : typeBadge

    Joueur --> "1" Type : role
    Joueur "1" o-- "*" Type : cartesBadges
    Joueur "1" o-- "*" Mission : cartesMissions

    Coup --> "1" Joueur
    Coup --> "1" Action : typeCoup
    Coup --> "0..1" Chemin

    EnginDesRegles "1" o-- "*" Regle
    Regle <|.. RegleCreerRoute
    Regle <|.. ReglePiocherCarteBadge
    Regle <|.. ReglePiocherCartesMission
    EnginDesRegles ..> Jeux
    EnginDesRegles ..> Coup

    Serveur "1" --> "1" Jeux
    Serveur "1" --> "1" EnginDesRegles
    GestionnaireSauvegarde ..> Jeux
```

---

## 3. Diagramme de Sequence (Construction d'un Chemin)

```mermaid
sequenceDiagram
    actor J as "Joueur Actif"
    participant V as "Vue (UI / Console)"
    participant P as "partie : Partie"
    participant MR as "moteur : MoteurRegles"
    participant C as "coup : CoupConstruireChemin"
    participant CH as "chemin : Chemin"

    J->>V: Selectionne un chemin et ses cartes Badge
    V->>C: « create » new CoupConstruireChemin(joueur, chemin, cartes)
    V->>P: jouerCoup(coup)
    activate P

    P->>MR: validerCoup(coup, this)
    activate MR
    MR->>MR: Verifie chemin libre, pions suffisants,<br/>nombre et type des badges (+ joker DIRECTEUR)
    MR-->>P: true / false
    deactivate MR

    alt Coup valide (true)
        P->>C: executer(this)
        activate C
        C->>J: retirerBadges(cartes)
        C->>P: defausserBadges(cartes)
        C->>CH: setProprietaire(joueur)
        C->>J: retirerPions(chemin.getNbBadge())
        C->>J: ajouterPoints(chemin.getPoints() + bonusRole)
        deactivate C

        P->>P: verifierConditionFinTour()
        P->>P: passerAuJoueurSuivant()
        P-->>V: true (coup valide)
        V-->>J: Met a jour le plateau et le score
    else Coup invalide (false)
        P-->>V: false (coup refuse)
        V-->>J: Affiche dernierMessageErreur
    end
    deactivate P
```

---
## 4 . Diagramme de Sequence (Traitement d'un coup par l'engin des règles)

```mermaid
sequenceDiagram
    actor J as "Joueur Actif"
    participant V as "Vue Swing"
    participant C as "coup : Coup"
    participant EDR as "engin : EnginDesRegles"
    participant R as "regle : Regle"
    participant JX as "jeux : Jeux"

    J->>V: Choisit une action (ex. créer une route)
    V->>C: new Coup()
    V->>C: creerRoute(joueur, chemin, cartesBadges)
    V->>EDR: traiterCoup(jeux, coup)
    activate EDR

    loop Pour chaque regle dans regles
        EDR->>R: applicable(jeux, coup)
        activate R
        R-->>EDR: true / false
        deactivate R

        opt Si applicable == true
            EDR->>R: valider(jeux, coup)
            activate R
            R-->>EDR: estValide (true / false)
            deactivate R
        end
    end

    alt Coup valide (estValide == true)
        EDR->>R: appliquer(jeux, coup)
        activate R
        R->>J: retire cartesBadges et pions, ajoute points
        R->>JX: met à jour le Chemin et appelle prochainJoueur()
        deactivate R
        EDR-->>V: true (coup appliqué)
    else Coup invalide (estValide == false)
        EDR-->>V: false (coup refusé)
    end
    deactivate EDR
```
---
## 5 . Diagramme de Sequence (Synchronisation réseau)

```mermaid
sequenceDiagram
    actor JC as "Joueur Client"
    participant VC as "Vue Client"
    participant TH as "Thread : ecouterClient(joueur)"
    participant SRV as "serveur : Serveur"
    participant EDR as "engin : EnginDesRegles"
    participant VA as "Vue Admin (Serveur)"

    JC->>VC: Effectue une action sur le plateau
    VC->>TH: Envoie l'objet Coup via Socket
    activate TH
    TH->>SRV: recevoirEtat / transmet le Coup du client
    activate SRV
    SRV->>EDR: traiterCoup(jeux, coup)
    activate EDR
    EDR-->>SRV: true (état de Jeux mis à jour)
    deactivate EDR

    par Diffusion à tous les joueurs
        SRV->>VC: envoyerEtat(jeux)
        VC-->>JC: Met à jour le plateau et le HUD
    and Mise à jour côté hôte
        SRV->>VA: envoyerEtat(jeux)
        VA-->>VA: Met à jour le plateau et le HUD
    end
    deactivate SRV
    deactivate TH
```
---

## 6 . Diagramme d'état-transition (Navigation écrans et Cycle de Vie de la partie)
```mermaid
stateDiagram-v2
    [*] --> MenuAccueilAP4B

    state MenuAccueilAP4B {
        [*] --> ChoixMenuPrincipal
    }

    MenuAccueilAP4B --> Parametres : Clic "Paramètres"
    state Parametres {
        [*] --> ConfigDossierSauvegarde : Choisir emplacement dossier sauvegarde
    }
    Parametres --> MenuAccueilAP4B : Valider / Retour

    MenuAccueilAP4B --> JeuxAReprendre : Clic "Reprendre"
    state JeuxAReprendre {
        [*] --> ListePartiesSauvegardees : Sélectionner jeux 1 / jeux 2
        ListePartiesSauvegardees --> SalonReprise : Code Partie 000-000 (joueurs joignés)
    }
    JeuxAReprendre --> EcranDeJeu : Admin clique "Commencer"

    MenuAccueilAP4B --> ChoixModePartie : Clic "Commencer"
    ChoixModePartie --> SaisieCodePartie : Client clique "Rejoindre Partie"
    SaisieCodePartie --> SelectionRoleClient : Code 000-000 valide
    SelectionRoleClient --> AttenteActionAdmin : Rôle choisi
    AttenteActionAdmin --> EcranDeJeu : Signal "Commencer" du serveur

    ChoixModePartie --> SelectionRoleServeur : Serveur clique "Commencer Partie"
    SelectionRoleServeur --> SalonAttenteServeur : Code Partie 000-000 généré
    SalonAttenteServeur --> EcranDeJeu : Admin clique "Commencer"

    state EcranDeJeu {
        [*] --> TourDeJeu
        TourDeJeu --> ConsultationMission : Clic sur mission P1 -> P2
        ConsultationMission --> TourDeJeu : Clic fermer (X)

        TourDeJeu --> MenuPause : Touche Echap / Menu
        state MenuPause {
            [*] --> VerificationAdmin
            VerificationAdmin --> MenuAdmin : admin? == oui (Sauvegarder jeux / Quitter / Son)
            VerificationAdmin --> MenuClient : admin? == non (Quitter / Son)
        }
        MenuPause --> TourDeJeu : Reprendre
    }

    EcranDeJeu --> FinDePartie : Dernier tour terminé (pions <= 2)
    FinDePartie --> [*] : Calcul scores BFS & classement
```
---

