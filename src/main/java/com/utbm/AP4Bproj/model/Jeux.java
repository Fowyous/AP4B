package com.utbm.AP4Bproj.model;

import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Etat central et serialisable d'une partie des Aventuriers de l'UTBM.
 */
public class Jeux implements Serializable {
	private static final long serialVersionUID = 1L;

	private String codePartie;
	private ArrayList<Joueur> joueurs;
	private int indexJoueur;
	private Set<Joueur> joueursSansMission;
	private Deque<Type> cartesBadges;
	private List<Type> defausseBadges;
	private List<Type> badgesVisibles;
	private Deque<Mission> cartesMissions;
	private boolean jeuxACommence;
	private boolean partieTerminee;
	private Plateau plateau;
	private List<Coup> historiqueJeux;

	private int cartesPiocheesCeTour;
	private Joueur joueurDeclencheurFin;
	private int toursRestantsApresDeclenchement;

	public Jeux() {
		this("000-000");
	}

	public Jeux(String codePartie) {
		this.codePartie = codePartie;
		this.joueurs = new ArrayList<>();
		this.indexJoueur = 0;
		this.joueursSansMission = new HashSet<>();
		this.cartesBadges = new ArrayDeque<>();
		this.defausseBadges = new ArrayList<>();
		this.badgesVisibles = new ArrayList<>();
		this.cartesMissions = new ArrayDeque<>();
		this.jeuxACommence = false;
		this.partieTerminee = false;
		this.plateau = new Plateau();
		this.historiqueJeux = new ArrayList<>();
		this.cartesPiocheesCeTour = 0;
		this.joueurDeclencheurFin = null;
		this.toursRestantsApresDeclenchement = -1;

		List<Mission> listeMissions = plateau.genererMissionsCampus();
		Collections.shuffle(listeMissions);
		for (Mission m : listeMissions) {
			cartesMissions.addLast(m);
		}

		List<Type> pileTemp = new ArrayList<>();
		for (int i = 0; i < 14; i++) {
			pileTemp.add(Type.DIRECTION);
		}
		for (Type typeBadge : Type.values()) {
			if (typeBadge != Type.DIRECTION) {
				for (int k = 0; k < 12; k++) {
					pileTemp.add(typeBadge);
				}
			}
		}
		Collections.shuffle(pileTemp);
		for (Type t : pileTemp) {
			cartesBadges.addLast(t);
		}

		remplirBadgesVisibles();
	}

	public synchronized void ajouterJoueur(Joueur joueur) {
		if (joueurs.contains(joueur)) {
			return;
		}
		joueurs.add(joueur);
		joueursSansMission.add(joueur);
		for (int i = 0; i < 4; i++) {
			Type b = piocherCarteBadgePioche();
			if (b != null) {
				joueur.ajouterCarteBadge(b);
			}
		}
		obtenirCartesAChoisir(joueur);
	}

	public Type piocherCarteBadgePioche() {
		if (cartesBadges.isEmpty()) {
			recyclerDefausseBadges();
		}
		return cartesBadges.isEmpty() ? null : cartesBadges.pop();
	}

	public void defausserBadges(List<Type> cartes) {
		if (cartes != null) {
			defausseBadges.addAll(cartes);
		}
	}

	private void recyclerDefausseBadges() {
		if (defausseBadges.isEmpty()) {
			return;
		}
		Collections.shuffle(defausseBadges);
		for (Type t : defausseBadges) {
			cartesBadges.addLast(t);
		}
		defausseBadges.clear();
	}

	public void remplirBadgesVisibles() {
		while (badgesVisibles.size() < 5) {
			Type t = piocherCarteBadgePioche();
			if (t == null) {
				break;
			}
			badgesVisibles.add(t);
		}
		verifierTropDeDirectionVisibles(0);
	}

	private void verifierTropDeDirectionVisibles(int tentatives) {
		if (tentatives >= 3) {
			return;
		}
		int nbDirection = 0;
		for (Type t : badgesVisibles) {
			if (t == Type.DIRECTION) {
				nbDirection++;
			}
		}
		if (nbDirection >= 3 && (cartesBadges.size() + defausseBadges.size()) > 0) {
			defausseBadges.addAll(badgesVisibles);
			badgesVisibles.clear();
			while (badgesVisibles.size() < 5) {
				Type t = piocherCarteBadgePioche();
				if (t == null) {
					break;
				}
				badgesVisibles.add(t);
			}
			verifierTropDeDirectionVisibles(tentatives + 1);
		}
	}

	public Type prendreBadgeVisible(int index) {
		if (index < 0 || index >= badgesVisibles.size()) {
			return null;
		}
		Type choisi = badgesVisibles.remove(index);
		Type remplacement = piocherCarteBadgePioche();
		if (remplacement != null) {
			badgesVisibles.add(index, remplacement);
		}
		verifierTropDeDirectionVisibles(0);
		return choisi;
	}

	public ArrayList<Mission> obtenirCartesAChoisir(Joueur joueur) {
		ArrayList<Mission> toReturn = new ArrayList<>();
		for (int i = 0; i < 3 && !cartesMissions.isEmpty(); i++) {
			toReturn.add(cartesMissions.pop());
		}
		joueur.mettreCartesAChoisir(toReturn);
		return toReturn;
	}

	public void prochainJoueur() {
		cartesPiocheesCeTour = 0;
		if (joueurs.isEmpty()) {
			return;
		}
		if (joueurDeclencheurFin != null) {
			toursRestantsApresDeclenchement--;
			if (toursRestantsApresDeclenchement <= 0) {
				partieTerminee = true;
				return;
			}
		}
		indexJoueur = (indexJoueur + 1) % joueurs.size();
	}

	public void verifierDeclenchementFin(Joueur joueur) {
		if (joueurDeclencheurFin == null && joueur.getPionsRestants() <= 2) {
			joueurDeclencheurFin = joueur;
			toursRestantsApresDeclenchement = joueurs.size();
		}
	}

	public Joueur getJoueurEnCours() {
		if (joueurs.isEmpty()) {
			return null;
		}
		return joueurs.get(indexJoueur);
	}

	public boolean aChoisitMission(Joueur joueur) {
		return !joueursSansMission.contains(joueur);
	}

	public void choisitMissionAvantDebut(Joueur joueur) {
		joueursSansMission.remove(joueur);
		if (joueursSansMission.isEmpty() && !joueurs.isEmpty()) {
			jeuxACommence = true;
		}
	}

	public boolean Acommence() {
		return jeuxACommence;
	}

	public void setJeuxACommence(boolean jeuxACommence) {
		this.jeuxACommence = jeuxACommence;
	}

	public void retournerMissionAPile(List<Mission> aRemettre) {
		if (aRemettre == null) {
			return;
		}
		for (Mission carte : aRemettre) {
			cartesMissions.addLast(carte);
		}
	}

	public void enregistrerCoup(Coup coup) {
		historiqueJeux.add(coup);
	}

	public List<PointsJoueur> calculerPoints() {
		List<PointsJoueur> toReturn = new ArrayList<>();
		for (Joueur joueur : joueurs) {
			toReturn.add(new PointsJoueur(joueur, historiqueJeux));
		}
		chercherCreateurPlusGrandeRoute(toReturn);
		return toReturn;
	}

	public void chercherCreateurPlusGrandeRoute(List<PointsJoueur> points) {
		int cheminMax = 0;
		for (PointsJoueur point : points) {
			if (point.getCheminMax() > cheminMax) {
				cheminMax = point.getCheminMax();
			}
		}
		if (cheminMax > 0) {
			for (PointsJoueur point : points) {
				if (point.getCheminMax() == cheminMax) {
					point.createurPlusGrandeRoute();
				}
			}
		}
	}

	public String getCodePartie() {
		return codePartie;
	}

	public void setCodePartie(String codePartie) {
		this.codePartie = codePartie;
	}

	public ArrayList<Joueur> getJoueurs() {
		return joueurs;
	}

	public Plateau getPlateau() {
		return plateau;
	}

	public List<Type> getBadgesVisibles() {
		return badgesVisibles;
	}

	public int getNbBadgesPioche() {
		return cartesBadges.size();
	}

	public int getNbMissionsPioche() {
		return cartesMissions.size();
	}

	public int getCartesPiocheesCeTour() {
		return cartesPiocheesCeTour;
	}

	public void incrementerCartesPiocheesCeTour() {
		this.cartesPiocheesCeTour++;
	}

	public boolean isPartieTerminee() {
		return partieTerminee;
	}

	public List<Coup> getHistoriqueJeux() {
		return historiqueJeux;
	}
	public void ajoutJoueur(Joueur joueur) {
		this.joueurs.add(joueur);
	}
}
