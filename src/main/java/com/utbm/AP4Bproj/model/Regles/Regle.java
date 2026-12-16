package com.utbm.AP4Bproj.model.Regles;

import java.io.Serializable;

import com.utbm.AP4Bproj.model.Coup;
import com.utbm.AP4Bproj.model.Jeux;

public interface Regle extends Serializable {
	public boolean applicable(Jeux jeux, Coup coup);

	public boolean valider(Jeux jeux, Coup coup);

	public void appliquer(Jeux jeux, Coup coup);
}
