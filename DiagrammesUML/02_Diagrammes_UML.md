[ Precedent : Rapport de Conception](01_Rapport_Conception.md) | [Sommaire](../README.md) | [Suivant : Checklist & Ameliorations ](03_Points_A_Discuter.md)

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
    class Role {
        <<enumeration>>
        ETUDIANT
        CHERCHEUR
        SECURITE
        NETTOYAGE
        PROFESSEUR
        ENTREPRISE
        -String formePion
        -String couleurHex
        +getFormePion() String
        +getCouleurHex() String
    }

    class TypeBadge {
        <<enumeration>>
        ETUDIANT
        CHERCHEUR
        SECURITE
        NETTOYAGE
        PROFESSEUR
        ENTREPRISE
        DIRECTEUR
        NEUTRE
        +depuisRole(role: Role) TypeBadge
    }

    class EtatPartie {
        <<enumeration>>
        INITIALISATION
        ATTENTE_ACTION
        PIOCHE_SECOND_BADGE
        DERNIER_TOUR
        TERMINE
    }

    class CarteBadge {
        -TypeBadge type
        +getType() TypeBadge
        +estJoker() boolean
    }

    class PointAcces {
        -String code
        -String nom
        -int x
        -int y
    }

    class Chemin {
        -int id
        -int nbBadge
        -TypeBadge typeRequis
        -Joueur proprietaire
        +estLibre() boolean
        +getPoints() int
    }

    class Mission {
        -PointAcces depart
        -PointAcces arrivee
        -int points
        -boolean completee
    }

    class Pioche~T~ {
        -Deque~T~ paquet
        -List~T~ defausse
        +piocher() T
        +defausser(element: T) void
        +remettreSousPaquet(element: T) void
        +melanger() void
    }

    class Joueur {
        -String nom
        -Role role
        -int pionsRestants
        -int score
        -List~CarteBadge~ mainBadges
        -List~Mission~ missions
        +ajouterBadge(c: CarteBadge) void
        +retirerBadges(cartes: List~CarteBadge~) void
        +retirerPions(nb: int) void
        +ajouterPoints(pts: int) void
    }

    class Plateau {
        -Map~String, PointAcces~ pointsAcces
        -List~Chemin~ chemins
        +sontRelies(j: Joueur, pa1: PointAcces, pa2: PointAcces) boolean
        +initialiserCampusBelfort() void
    }

    class Partie {
        -List~Joueur~ joueurs
        -int indexJoueurActif
        -EtatPartie etat
        -List~CarteBadge~ badgesVisibles
        -int piochesBadgesCeTour
        -Joueur joueurDeclencheurFin
        +jouerCoup(coup: Coup) boolean
        +passerAuJoueurSuivant() void
        +calculerScoresFinaux() void
    }

    class Coup {
        <<abstract>>
        #Joueur joueur
        +executer(partie: Partie)* void
    }

    class CoupConstruireChemin {
        -Chemin chemin
        -List~CarteBadge~ cartesUtilisees
        +executer(partie: Partie) void
    }

    class CoupPiocherBadge {
        -boolean depuisVisible
        -int indexVisible
        +executer(partie: Partie) void
    }

    class CoupPiocherMission {
        -List~Mission~ missionsTirees
        -List~Mission~ missionsGardees
        +executer(partie: Partie) void
    }

    class Regle {
        <<interface>>
        +valider(coup: Coup, partie: Partie) boolean
        +getMessageErreur() String
    }

    class MoteurRegles {
        -List~Regle~ regles
        -String dernierMessageErreur
        +validerCoup(coup: Coup, partie: Partie) boolean
    }

    Partie "1" *-- "1" Plateau
    Partie "1" *-- "2..6" Joueur
    Partie "1" *-- "1" MoteurRegles
    Partie "1" *-- "1" Pioche : piocheBadges
    Partie "1" *-- "1" Pioche : piocheMissions
    Partie --> "1" EtatPartie

    Plateau "1" *-- "*" PointAcces
    Plateau "1" *-- "*" Chemin
    Chemin "*" --> "1" PointAcces : pa1
    Chemin "*" --> "1" PointAcces : pa2
    Chemin "0..*" --> "0..1" Joueur : proprietaire

    Joueur --> "1" Role
    Joueur "1" o-- "*" CarteBadge
    Joueur "1" o-- "*" Mission
    CarteBadge --> "1" TypeBadge
    Chemin --> "1" TypeBadge

    MoteurRegles "1" o-- "*" Regle
    Regle <|.. RegleConstruireChemin
    Regle <|.. ReglePiocherBadge
    Regle <|.. ReglePiocherMission

    Coup <|-- CoupConstruireChemin
    Coup <|-- CoupPiocherBadge
    Coup <|-- CoupPiocherMission
    Coup --> "1" Joueur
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

## 4. Diagramme d'etats-Transitions (Cycle de vie d'une Partie)

```mermaid
stateDiagram-v2
    [*] --> Initialisation

    state Initialisation {
        [*] --> ChoixRoles
        ChoixRoles --> DistributionInitiale : Tous les joueurs ont un role unique
        DistributionInitiale --> ChoixMissionsInitiales : 4 badges + 3 missions par joueur
        ChoixMissionsInitiales --> [*] : Au moins 2 missions conservees
    }

    Initialisation --> AttenteAction : Demarrer partie

    state AttenteAction {
        [*] --> ChoixActionTour

        ChoixActionTour --> PiocheBadge1 : Action = Piocher Badge
        PiocheBadge1 --> PiocheSecondBadge : Carte != DIRECTEUR visible
        PiocheBadge1 --> FinDuTour : Carte == DIRECTEUR visible
        PiocheSecondBadge --> FinDuTour : 2e carte piochee

        ChoixActionTour --> ConstructionChemin : Action = Construire Chemin
        ConstructionChemin --> FinDuTour : Coup valide par MoteurRegles

        ChoixActionTour --> SelectionMissions : Action = Piocher Mission
        SelectionMissions --> FinDuTour : Au moins 1 mission gardee
    }

    FinDuTour --> VerificationPions
    VerificationPions --> AttenteAction : Pions > 2 et !dernierTour
    VerificationPions --> DernierTour : Pions <= 2 (declenchement)
    DernierTour --> DernierTour : Joueur suivant != declencheur
    DernierTour --> CalculScoresFinaux : Le declencheur a rejoue son ultime tour

    CalculScoresFinaux --> [*] : Affichage du classement final
```

---

[Precedent : Rapport de Conception](01_Rapport_Conception.md) | [Sommaire](../README.md) | [Suivant : Checklist & Ameliorations](03_Points_A_Discuter.md)
