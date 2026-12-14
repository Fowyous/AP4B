package com.utbm.AP4Bproj.model.Regles;

import com.utbm.AP4Bproj.model.Coup;
import com.utbm.AP4Bproj.model.Jeux;

/**
 * Une regle du jeux 
 */
public interface Regle {
	/**
	 * verifie si la regle est concerné par le coup. Par example Si on veut verifier 
	 * la validité d'avoir tirer 2 cartes de la pioche. La regle de la creation d'une route
	 * n'est pas applicable
	 * @Coup Le coup qu'on veut verifier l'applicabilité
	 * 
	 * @return True si la regle est applicable
	 */
	public boolean applicable(Jeux jeux, Coup coup);
	/**
	 * Valide une regle. A appelé que après avoir appelé la methode applicable()
	 * 
	 * @return True si le coup est valide
	 */
	public boolean valider(Jeux jeux, Coup coup);
	
	/**
	 * applique un coup sur un jeux
	 * @param jeux 
	 * @param coup le coup qu'on veut appliquer
	 */
	public void appliquer(Jeux jeux, Coup coup);
}
