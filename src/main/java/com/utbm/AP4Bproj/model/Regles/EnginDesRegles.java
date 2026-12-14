/**
 * 
 */
package com.utbm.AP4Bproj.model.Regles;
import java.util.ArrayList;


/**
 * L'engin des regles verifie la validité d'un coup. Par example si le joueur n'a
 * pas assez de cartes et essaye de construire un chemin, l'engin des regles ne les validera pas
 */
public class EnginDesRegles {
	ArrayList<Regle> regles;
	EnginDesRegles(){
		regles.add(new RegleCreerRoute());
		regles.add(new ReglePiocherCarteBadge());
		regles.add(new ReglePiocherCartesMission());
	}
	
	
}
