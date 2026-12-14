package com.utbm.AP4Bproj.model.Regles;

import java.util.List;

import com.utbm.AP4Bproj.model.Action;
import com.utbm.AP4Bproj.model.Coup;
import com.utbm.AP4Bproj.model.Jeux;
import com.utbm.AP4Bproj.model.Mission;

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
		List<Mission> cartesChoisi = coup.getCartesMission();
		List<Mission> cartesAChoisir = coup.getJoueur().getCartesAChoisir();
		if (cartesChoisi.size() > 2 || cartesChoisi.size() < 1 || jeux.aChoisitMission(coup.getJoueur()))
			return false;
		return cartesAChoisir.containsAll(cartesChoisi);
		
	}

	@Override
	public void appliquer(Jeux jeux, Coup coup) {
		List<Mission> cartesAChoisir = coup.getJoueur().getCartesAChoisir();
		List<Mission> cartesChoisi = coup.getCartesMission();
		for (Mission carteMission : cartesChoisi) {
			//TODO:decommenter après implementation
			//Joueur.ajouterCarteMission(carteMission);
		}
		cartesAChoisir.removeAll(cartesChoisi);
		jeux.retournerMissionAPile(cartesAChoisir);
		
		if(jeux.Acommence())
			jeux.prochainJoueur();
		else {
			jeux.choisitMissionAvantDebut(coup.getJoueur());
		}
	}
}
