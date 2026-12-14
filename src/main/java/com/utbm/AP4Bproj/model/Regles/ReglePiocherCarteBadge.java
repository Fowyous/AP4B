package com.utbm.AP4Bproj.model.Regles;

import java.util.List;

import com.utbm.AP4Bproj.model.Action;
import com.utbm.AP4Bproj.model.Coup;
import com.utbm.AP4Bproj.model.Jeux;
import com.utbm.AP4Bproj.model.Type;

public class ReglePiocherCarteBadge implements Regle {

	@Override
	public boolean applicable(Jeux jeux, Coup coup) {
		if(coup.getTypeCoup() != Action.TIRERCARTE)
			return false;
		return true;
	}

	@Override
	public boolean valider(Jeux jeux, Coup coup) {
		List<Type> cartesPioches = coup.getCartesBadges();
		if (cartesPioches.size() == 2 && cartesPioches.contains(Type.DIRECTION))
			return false;
		if (cartesPioches.size() < 1 || cartesPioches.size() > 2)
			return false;
		return true;
	}

	@Override
	public void appliquer(Jeux jeux, Coup coup) {
		//TODO: implementer après implementation des autres classes.
	}
}
