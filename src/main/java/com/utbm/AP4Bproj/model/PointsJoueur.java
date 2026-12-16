package com.utbm.AP4Bproj.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Calcule le score detaille d'un joueur en fin de partie (chemins, bonus role, missions, plus grande route).
 */
public class PointsJoueur implements Serializable {
	private static final long serialVersionUID = 1L;

	private Joueur joueur;
	private int scoreFinal;
	private List<Mission> MissionAccomplis;
	private List<Mission> MissionNonAccomplis;
	private boolean aPlusGrandeRoute;
	private int cheminMax;

	public PointsJoueur(Joueur joueur, List<Coup> historiqueCoups) {
		this.joueur = joueur;
		this.scoreFinal = 0;
		this.MissionAccomplis = new ArrayList<>();
		this.MissionNonAccomplis = new ArrayList<>();
		this.aPlusGrandeRoute = false;
		this.cheminMax = 0;

		List<Chemin> cheminsDuJoueur = new ArrayList<>();
		if (historiqueCoups != null) {
			for (Coup coup : historiqueCoups) {
				if (coup.getTypeCoup() == Action.CREERROUTE
						&& coup.getJoueur() != null
						&& coup.getJoueur().equals(joueur)
						&& coup.getChemin() != null) {
					Chemin c = coup.getChemin();
					cheminsDuJoueur.add(c);
					scoreFinal += c.getPoints();
					if (c.getTypeBadge() != null && c.getTypeBadge() == joueur.getRole()) {
						scoreFinal += 1;
					}
				}
			}
		}

		this.cheminMax = Plateau.calculerPlusLongTrajet(cheminsDuJoueur);

		for (Mission m : joueur.getCartesMissions()) {
			if (Plateau.sontReliesViaChemins(cheminsDuJoueur, m.getDepart(), m.getArrivee())) {
				m.setCompletee(true);
				MissionAccomplis.add(m);
				scoreFinal += m.getPoints();
			} else {
				m.setCompletee(false);
				MissionNonAccomplis.add(m);
				scoreFinal -= m.getPoints();
			}
		}

		joueur.setScore(scoreFinal);
	}

	public Joueur getJoueur() {
		return joueur;
	}

	public int getScoreFinal() {
		return scoreFinal;
	}

	public List<Mission> getMissionAccomplis() {
		return MissionAccomplis;
	}

	public List<Mission> getMissionNonAccomplis() {
		return MissionNonAccomplis;
	}

	public boolean isaPlusGrandeRoute() {
		return aPlusGrandeRoute;
	}

	public int getCheminMax() {
		return cheminMax;
	}

	public void createurPlusGrandeRoute() {
		if (!aPlusGrandeRoute) {
			aPlusGrandeRoute = true;
			scoreFinal += 10;
			if (joueur != null) {
				joueur.setScore(scoreFinal);
			}
		}
	}
}
