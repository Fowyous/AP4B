package com.utbm.AP4Bproj.model;

import java.util.List;

public class PointsJoueur {
	Joueur joueur;
	int scoreFinal;
	List<Mission> MissionAccomplis;
	List<Mission> MissionNonAccomplis;
	boolean aPlusGrandeRoute;//vrai si le joueur a la route la plus longue et obtient +10 dans le scoreFinal
	int cheminMax; //Le trajet continu le plus grand crée par le joueur
	/**
	 * calcule les points d'un joueur a partir de l'historique des coups
	 * ca calcule le score final(sans les 10 points ajouté pour le plus grand trajet)
	 * construit une liste des Missions Accomplies par le joueurs et non accomplies
	 * 
	 * @param joueur Le joueur duquel on veut calculer ses points
	 * @param historiqueCoups l'historique des coups qui sont reussis.
	 */
	PointsJoueur(Joueur joueur, List<Coup> historiqueCoups){
		aPlusGrandeRoute = false;
		cheminMax = 0;
		/*for (Coup coup : historiqueCoups) {
			if (coup.getChemin().)
		}*/
		//TODO:implementer après implementation des autres methodes (ex: Chemin).
		
	}
	public int getCheminMax() {
		return cheminMax;
	}
	public void createurPlusGrandeRoute() {
		aPlusGrandeRoute = true;
		scoreFinal += 10;
	}

}
