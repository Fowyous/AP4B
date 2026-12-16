/**
 * 
 */
package com.utbm.AP4Bproj.model;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Set;
/**
 * 
 */
public class Jeux {
	ArrayList<Joueur> joueurs;
	int indexJoueur;//L'index du joueur qui est en train de jouer.
	Set<Joueur> joueursSansMission;// Un set contenant tout les joueurs qui n'ont pas encore choisit leurs mission avant le depart du jeux.
	Deque<Type>   cartesBadges;
	Deque<Mission> cartesMissions;
	boolean jeuxACommence;
	Plateau plateau;
	List<Coup>historiqueJeux;//la liste des coups appliqué. A utiliser pour calculer les points
	Jeux(){
		joueurs = new ArrayList<>();
		indexJoueur = 0;
		jeuxACommence = false;
		for (int i = 0; i < 30; i++) {
			cartesMissions.add(new Mission());//construction d'une carte mission a voir après la définition de son constructeur.
		}
		for (int i = 0; i< 14; i++) {
			cartesBadges.push(Type.DIRECTION);
		}
		for (Type typeBadge : Type.values()) {
			if (typeBadge != Type.DIRECTION) {
				cartesBadges.push(typeBadge);
			}
		}
	}
	/**
	 * Obtenir 3 cartes missions pour donner au joueur le choix parmi eux.
	 * On peut utiliser ces cartes(sans les copier) pour faire un coup
	 * piocherCarteMission.
	 * @return
	 */
	ArrayList<Mission> obtenirCartesAChoisir(Joueur joueur){
		ArrayList<Mission> toReturn = new ArrayList<>();
		for (int i = 0; i < 3; i++) {
			toReturn.add(cartesMissions.pop());
		}
		joueur.mettreCartesAChoisir(toReturn);
		return toReturn;
	}
	public void prochainJoueur() {
		indexJoueur = (indexJoueur + 1) % joueurs.size();
	}
	public Joueur getJoueurEnCours() {
		return joueurs.get(indexJoueur);
	}
	
	/**
	 * On verifie si un joueur a choisi sa mission avant le depart du jeux. Le jeux commence après que tout le monde ont choisit leurs missions.
	 * @param joueur
	 * @return true si le joueur a choisi sa liste de mission.
	 */
	public boolean aChoisitMission(Joueur joueur) {
		return !joueursSansMission.contains(joueur);
	}
	/**
	 * Enlever le joueur du joueurs sans mission si le jeux n'a pas commencé. Si il n'y a plus de joueurs sans mission le jeux commence. 
	 * @param joueur
	 */
	public void choisitMissionAvantDebut(Joueur joueur) {
		joueursSansMission.remove(joueur);
		if (joueursSansMission.isEmpty()) {
			jeuxACommence = true;
		}
	}
	/**
	 * verifie si le jeux a commencé ou on est encore en choix de cartes missions,
	 * distribution de cartes badges ou choix role
	 * @return
	 */
	public boolean Acommence() {
		return jeuxACommence;
	}
	
	/**
	 * remettre des cartes missions au dos d'une pile après qu'un joueur a choisi ses cartes
	 * 
	 * @param aRemettre
	 */
	public void retournerMissionAPile(List<Mission> aRemettre) {
		for(Mission carte : aRemettre) {
			cartesMissions.addLast(carte);

		}
	}
	public List<PointsJoueur> calculerPoints() {
		List<PointsJoueur> toReturn = new ArrayList<>();
		for (Joueur joueur : joueurs) {
			toReturn.add(new PointsJoueur(joueur, historiqueJeux));
		}
		
		return toReturn;
	}
	/**
	 * cherche le joueur qui a fait la plus grande route et l'assigne l'etiquette createur plus grande route continue
	 * si plusieurs ont la plus grande route continue ils recoivent tous cette etiquette.
	 * @param points les points a modifier pour donner au joueur ayant la plus grande route 10 points
	 * 
	 */
	public void chercherCreateurPlusGrandeRoute(List<PointsJoueur> points) {
		int cheminMax = 0;//le plus grand trajet
		for (PointsJoueur point : points) {
			if (point.getCheminMax() > cheminMax) {
				cheminMax = point.getCheminMax();
			}
		}
		for (PointsJoueur point : points) {
			if (point.getCheminMax() == cheminMax) {
				point.createurPlusGrandeRoute();
			}
		}
	}
}
