package com.utbm.AP4Bproj.model;
import java.util.ArrayList;

/**
 * Le coup fait par un joueur. N'est pas forcément un bon coup. a verifier et a aplliquer avec
 * l'engin des regles.
 * Par example : construire un chemin alors qu'on a pas les cartes necessaires est un coup qu'on peut avoir malgrais qu'il n'est pas valide.
 * 
 */
public class Coup {
	Joueur joueur;
	ArrayList<Type> cartesBadges;
	ArrayList<Mission> cartesMission;
	Action typeCoup;
	Chemin chemin;
	public void tirerCarteBadge(Joueur joueur, ArrayList<Type> cartesBadges){
		this.joueur = joueur;
		this.cartesBadges = cartesBadges;
		typeCoup = Action.TIRERCARTE;
	}
	public void tirerCartesMission(Joueur joueur, ArrayList<Mission> cartesMission){
		this.joueur = joueur;
		this.cartesMission = cartesMission;
		typeCoup = Action.TIRERMISSION;
	}
	public void creerRoute(Joueur joueur, Chemin chemin, ArrayList<Type> cartesbadges) {
		this.joueur = joueur;
		this.chemin = chemin;
		this.cartesBadges = cartesbadges;
		typeCoup = Action.CREERROUTE;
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
	public ArrayList<Mission> getCartesMission(){
		return cartesMission;
	}
}
