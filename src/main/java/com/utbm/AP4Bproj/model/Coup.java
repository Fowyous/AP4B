package com.utbm.AP4Bproj.model;

import java.io.Serializable;
import java.util.ArrayList;

/**
 * Le coup fait par un joueur (Patron Commande).
 */
public class Coup implements Serializable {
	private static final long serialVersionUID = 1L;

	private Joueur joueur;
	private ArrayList<Type> cartesBadges;
	private ArrayList<Mission> cartesMission;
	private Action typeCoup;
	private Chemin chemin;
	private int indexCarteVisible = -1; // -1 = pioche cachee, 0..4 = emplacement visible

	public void tirerCarteBadge(Joueur joueur, ArrayList<Type> cartesBadges) {
		this.joueur = joueur;
		this.cartesBadges = cartesBadges;
		this.indexCarteVisible = -1;
		this.typeCoup = Action.TIRERCARTE;
	}

	public void tirerCarteBadgeVisible(Joueur joueur, int indexVisible) {
		this.joueur = joueur;
		this.cartesBadges = new ArrayList<>();
		this.indexCarteVisible = indexVisible;
		this.typeCoup = Action.TIRERCARTE;
	}

	public void tirerCartesMission(Joueur joueur, ArrayList<Mission> cartesMission) {
		this.joueur = joueur;
		this.cartesMission = cartesMission;
		this.typeCoup = Action.TIRERMISSION;
	}

	public void creerRoute(Joueur joueur, Chemin chemin, ArrayList<Type> cartesbadges) {
		this.joueur = joueur;
		this.chemin = chemin;
		this.cartesBadges = cartesbadges;
		this.typeCoup = Action.CREERROUTE;
	}

	public Action getTypeCoup() {
		return typeCoup;
	}

	public Chemin getChemin() {
		return chemin;
	}

	public ArrayList<Type> getCartesBadges() {
		return cartesBadges;
	}

	public Joueur getJoueur() {
		return joueur;
	}

	public ArrayList<Mission> getCartesMission() {
		return cartesMission;
	}

	public int getIndexCarteVisible() {
		return indexCarteVisible;
	}
}
