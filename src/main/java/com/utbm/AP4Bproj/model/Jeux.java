/**
 * 
 */
package com.utbm.AP4Bproj.model;
import java.util.ArrayList;
/**
 * 
 */
public class Jeux {
	ArrayList<Joueur> joueurs;
	ArrayList<Type>   cartesBadges;
	ArrayList<Mission> cartesMissions;
	Plateau plateau;
	Jeux(){
		joueurs = new ArrayList<>();
		for (int i = 0; i < 30; i++) {
			cartesMissions.add(new Mission());//construction d'une carte mission a voir après la définition de son constructeur.
		}
		for (int i = 0; i< 14; i++) {
			cartesBadges.add(Type.DIRECTION);
		}
		for (Type typeBadge : Type.values()) {
			if (typeBadge != Type.DIRECTION) {
				cartesBadges.add(typeBadge);
			}
		}
	}
}
