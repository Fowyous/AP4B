package com.utbm.AP4Bproj.model.Regles;

import java.util.ArrayList;
import java.util.List;

import com.utbm.AP4Bproj.model.Action;
import com.utbm.AP4Bproj.model.Coup;
import com.utbm.AP4Bproj.model.Jeux;
import com.utbm.AP4Bproj.model.Joueur;
import com.utbm.AP4Bproj.model.Mission;

public class ReglePiocherCartesMission implements Regle {
	private static final long serialVersionUID = 1L;

	@Override
	public boolean applicable(Jeux jeux, Coup coup) {
		return coup.getTypeCoup() == Action.TIRERMISSION;
	}

	@Override
	public boolean valider(Jeux jeux, Coup coup) {
		Joueur joueur = trouverJoueurDansJeux(jeux, coup.getJoueur());
		if (joueur == null) {
			return false;
		}
		if (jeux.Acommence() && !joueur.equals(jeux.getJoueurEnCours())) {
			return false;
		}
		if (jeux.getCartesPiocheesCeTour() > 0) {
			return false;
		}

		List<Mission> cartesChoisi = coup.getCartesMission();
		List<Mission> cartesAChoisir = joueur.getCartesAChoisir();

		if (cartesChoisi == null) {
			return jeux.Acommence() && (cartesAChoisir == null || cartesAChoisir.isEmpty()) && jeux.getNbMissionsPioche() > 0;
		}

		if (cartesAChoisir == null || cartesAChoisir.isEmpty()) {
			return false;
		}
		if (cartesChoisi.size() < 1 || cartesChoisi.size() > cartesAChoisir.size()) {
			return false;
		}
		if (!jeux.Acommence() && jeux.aChoisitMission(joueur)) {
			return false;
		}
		return cartesAChoisir.containsAll(cartesChoisi);
	}

	@Override
	public void appliquer(Jeux jeux, Coup coup) {
		Joueur joueur = trouverJoueurDansJeux(jeux, coup.getJoueur());
		List<Mission> cartesChoisi = coup.getCartesMission();

		if (cartesChoisi == null) {
			jeux.obtenirCartesAChoisir(joueur);
			return;
		}

		List<Mission> cartesAChoisir = new ArrayList<>(joueur.getCartesAChoisir());
		for (Mission carteMission : cartesChoisi) {
			joueur.ajouterCarteMission(carteMission);
		}
		cartesAChoisir.removeAll(cartesChoisi);
		jeux.retournerMissionAPile(cartesAChoisir);
		joueur.enleverCartesAchoisir();

		Coup coupEnregistre = new Coup();
		coupEnregistre.tirerCartesMission(joueur, new ArrayList<>(cartesChoisi));
		jeux.enregistrerCoup(coupEnregistre);

		if (jeux.Acommence()) {
			jeux.prochainJoueur();
		} else {
			jeux.choisitMissionAvantDebut(joueur);
		}
	}

	private Joueur trouverJoueurDansJeux(Jeux jeux, Joueur cible) {
		if (cible == null)
			return null;
		for (Joueur j : jeux.getJoueurs()) {
			if (j.equals(cible))
				return j;
		}
		return null;
	}
}
