package com.utbm.AP4Bproj.model.Regles;

import com.utbm.AP4Bproj.model.Action;
import com.utbm.AP4Bproj.model.Coup;
import com.utbm.AP4Bproj.model.Jeux;

public class ReglePiocherCartesMission implements Regle {

	@Override
	public boolean applicable(Jeux jeux, Coup coup) {
		if(coup.getTypeCoup() != Action.TIRERMISSION)
			return false;
		return false;
	}

	@Override
	/**
	 * 
	 */
	public boolean valider(Jeux jeux, Coup coup) {
		if(jeux.Acommence() && coup.getJoueur() != jeux.getJoueurEnCours())
			return false;
		//TODO: completer verification si les cartes dans le coup sont les memes que dans les cartes dans Joueur::cartesAChoisir et avancer un tour(a completer aussi dans les autres regle)
		return true;
	}

}
