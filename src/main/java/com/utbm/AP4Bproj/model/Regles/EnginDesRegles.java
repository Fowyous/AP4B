package com.utbm.AP4Bproj.model.Regles;

import java.io.Serializable;
import java.util.ArrayList;

import com.utbm.AP4Bproj.model.Coup;
import com.utbm.AP4Bproj.model.Jeux;

/**
 * L'engin des regles verifie la validite d'un coup et l'applique sur l'etat du jeu.
 */
public class EnginDesRegles implements Serializable {
	private static final long serialVersionUID = 1L;

	private ArrayList<Regle> regles;

	public EnginDesRegles() {
		this.regles = new ArrayList<>();
		this.regles.add(new RegleCreerRoute());
		this.regles.add(new ReglePiocherCarteBadge());
		this.regles.add(new ReglePiocherCartesMission());
	}

	public synchronized boolean traiterCoup(Jeux jeux, Coup coup) {
		if (jeux == null || coup == null || jeux.isPartieTerminee()) {
			return false;
		}
		for (Regle regle : regles) {
			if (regle.applicable(jeux, coup)) {
				if (regle.valider(jeux, coup)) {
					regle.appliquer(jeux, coup);
					return true;
				}
				return false;
			}
		}
		return false;
	}
}
