package com.utbm.AP4Bproj.model.Regles;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.utbm.AP4Bproj.model.Action;
import com.utbm.AP4Bproj.model.Chemin;
import com.utbm.AP4Bproj.model.Coup;
import com.utbm.AP4Bproj.model.Jeux;
import com.utbm.AP4Bproj.model.Type;

public class RegleCreerRoute implements Regle{
	@Override
	public boolean applicable(Jeux jeux, Coup coup) {
		if (coup.getTypeCoup() != Action.CREERROUTE) {
			return false;
		}
		return true;
	}
	private boolean estParmiCombinaisonPossible(List<List<Type>> cartesPossibles, List<Type> cartesPropose) {
		exterieur:
		for (List<Type> combinaisonPossible : cartesPossibles) {
			if(combinaisonPossible.size() != cartesPropose.size()) continue;
			
			Map<Type, Integer> counts = new HashMap<>();
			for (Type carte : combinaisonPossible) {
				counts.merge(carte, 1, Integer::sum);
			}
			
			for (Type carte : cartesPropose) {
				Integer count = counts.get(carte);
				if (count == null) continue exterieur;
				if (count == 1) counts.remove(carte);
				else counts.put(carte, count - 1);
			}
			if (counts.isEmpty()) {
				return true;
			}
		}
		return false;
		
	}
	@Override
	public boolean valider(Jeux jeux, Coup coup) {
		Chemin chemin = coup.getChemin();
		List<List<Type>> cartesPossibles = chemin.cartesBadgesPossibles();
		if (estParmiCombinaisonPossible(cartesPossibles, coup.getCartesBadges()))
			return true;
		return false;
	}
	
	@Override
	public void appliquer(Jeux jeux, Coup coup) {
		//TODO: implementer après implementation des autres classes.
	}
}
