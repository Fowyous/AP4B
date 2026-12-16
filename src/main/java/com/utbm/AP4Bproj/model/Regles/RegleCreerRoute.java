package com.utbm.AP4Bproj.model.Regles;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.utbm.AP4Bproj.model.Action;
import com.utbm.AP4Bproj.model.Chemin;
import com.utbm.AP4Bproj.model.Coup;
import com.utbm.AP4Bproj.model.Jeux;
import com.utbm.AP4Bproj.model.Joueur;
import com.utbm.AP4Bproj.model.Type;

public class RegleCreerRoute implements Regle {
	private static final long serialVersionUID = 1L;

	@Override
	public boolean applicable(Jeux jeux, Coup coup) {
		return coup.getTypeCoup() == Action.CREERROUTE;
	}

	private boolean estParmiCombinaisonPossible(List<List<Type>> cartesPossibles, List<Type> cartesPropose) {
		if (cartesPossibles == null || cartesPropose == null) {
			return false;
		}
		exterieur: for (List<Type> combinaisonPossible : cartesPossibles) {
			if (combinaisonPossible.size() != cartesPropose.size())
				continue;

			Map<Type, Integer> counts = new HashMap<>();
			for (Type carte : combinaisonPossible) {
				counts.merge(carte, 1, Integer::sum);
			}

			for (Type carte : cartesPropose) {
				Integer count = counts.get(carte);
				if (count == null)
					continue exterieur;
				if (count == 1)
					counts.remove(carte);
				else
					counts.put(carte, count - 1);
			}
			if (counts.isEmpty()) {
				return true;
			}
		}
		return false;
	}

	@Override
	public boolean valider(Jeux jeux, Coup coup) {
		if (!jeux.Acommence() || jeux.getCartesPiocheesCeTour() > 0) {
			return false;
		}
		Joueur joueur = trouverJoueurDansJeux(jeux, coup.getJoueur());
		Chemin chemin = trouverCheminDansPlateau(jeux, coup.getChemin());
		if (joueur == null || !joueur.equals(jeux.getJoueurEnCours()) || chemin == null) {
			return false;
		}
		if (!chemin.estLibre() || joueur.getPionsRestants() < chemin.getNbBadges()) {
			return false;
		}
		if (coup.getCartesBadges() == null || !joueur.possedeCartesBadges(coup.getCartesBadges())) {
			return false;
		}
		List<List<Type>> cartesPossibles = chemin.cartesBadgesPossibles();
		return estParmiCombinaisonPossible(cartesPossibles, coup.getCartesBadges());
	}

	@Override
	public void appliquer(Jeux jeux, Coup coup) {
		Joueur joueur = trouverJoueurDansJeux(jeux, coup.getJoueur());
		Chemin chemin = trouverCheminDansPlateau(jeux, coup.getChemin());

		joueur.retirerCartesBadges(coup.getCartesBadges());
		jeux.defausserBadges(coup.getCartesBadges());
		joueur.retirerPions(chemin.getNbBadges());
		chemin.setProprietaire(joueur);

		int pts = chemin.getPoints();
		if (chemin.getTypeBadge() != null && chemin.getTypeBadge() == joueur.getRole()) {
			pts += 1;
		}
		joueur.ajouterPoints(pts);

		Coup coupEnregistre = new Coup();
		coupEnregistre.creerRoute(joueur, chemin, coup.getCartesBadges());
		jeux.enregistrerCoup(coupEnregistre);

		jeux.verifierDeclenchementFin(joueur);
		jeux.prochainJoueur();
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

	private Chemin trouverCheminDansPlateau(Jeux jeux, Chemin cible) {
		if (cible == null)
			return null;
		for (Chemin c : jeux.getPlateau().getChemins()) {
			if (c.equals(cible))
				return c;
		}
		return null;
	}
}
