package com.utbm.AP4Bproj.model.Regles;

import java.util.ArrayList;
import java.util.List;

import com.utbm.AP4Bproj.model.Action;
import com.utbm.AP4Bproj.model.Coup;
import com.utbm.AP4Bproj.model.Jeux;
import com.utbm.AP4Bproj.model.Joueur;
import com.utbm.AP4Bproj.model.Type;

public class ReglePiocherCarteBadge implements Regle {
	private static final long serialVersionUID = 1L;

	@Override
	public boolean applicable(Jeux jeux, Coup coup) {
		return coup.getTypeCoup() == Action.TIRERCARTE;
	}

	@Override
	public boolean valider(Jeux jeux, Coup coup) {
		if (!jeux.Acommence() || jeux.getCartesPiocheesCeTour() >= 2) {
			return false;
		}
		Joueur joueur = trouverJoueurDansJeux(jeux, coup.getJoueur());
		if (joueur == null || !joueur.equals(jeux.getJoueurEnCours())) {
			return false;
		}

		int idxVisible = coup.getIndexCarteVisible();
		if (idxVisible >= 0) {
			if (idxVisible >= jeux.getBadgesVisibles().size()) {
				return false;
			}
			Type carteVisible = jeux.getBadgesVisibles().get(idxVisible);
			if (carteVisible == Type.DIRECTION && jeux.getCartesPiocheesCeTour() == 1) {
				return false;
			}
			return true;
		} else {
			List<Type> cartesPioches = coup.getCartesBadges();
			if (cartesPioches != null && !cartesPioches.isEmpty()) {
				if (cartesPioches.size() == 2 && cartesPioches.contains(Type.DIRECTION))
					return false;
				if (cartesPioches.size() < 1 || cartesPioches.size() > 2)
					return false;
				return true;
			}
			return jeux.getNbBadgesPioche() > 0;
		}
	}

	@Override
	public void appliquer(Jeux jeux, Coup coup) {
		Joueur joueur = trouverJoueurDansJeux(jeux, coup.getJoueur());
		int idxVisible = coup.getIndexCarteVisible();
		boolean finDeTourImmediat = false;
		ArrayList<Type> piochees = new ArrayList<>();

		if (idxVisible >= 0) {
			Type carte = jeux.prendreBadgeVisible(idxVisible);
			if (carte != null) {
				joueur.ajouterCarteBadge(carte);
				piochees.add(carte);
				jeux.incrementerCartesPiocheesCeTour();
				if (carte == Type.DIRECTION) {
					finDeTourImmediat = true;
				}
			}
		} else if (coup.getCartesBadges() != null && !coup.getCartesBadges().isEmpty()) {
			for (Type t : coup.getCartesBadges()) {
				joueur.ajouterCarteBadge(t);
				piochees.add(t);
				jeux.incrementerCartesPiocheesCeTour();
			}
		} else {
			Type carte = jeux.piocherCarteBadgePioche();
			if (carte != null) {
				joueur.ajouterCarteBadge(carte);
				piochees.add(carte);
				jeux.incrementerCartesPiocheesCeTour();
			}
		}

		Coup coupEnregistre = new Coup();
		coupEnregistre.tirerCarteBadge(joueur, piochees);
		jeux.enregistrerCoup(coupEnregistre);

		if (finDeTourImmediat || jeux.getCartesPiocheesCeTour() >= 2) {
			jeux.prochainJoueur();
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
