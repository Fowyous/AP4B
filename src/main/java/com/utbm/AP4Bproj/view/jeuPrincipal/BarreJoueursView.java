package com.utbm.AP4Bproj.view.jeuPrincipal;

import java.util.ArrayList;
import java.util.List;

import javafx.beans.binding.DoubleBinding;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.HBox;

public class BarreJoueursView {
	private final HBox root = new HBox();
	private final DoubleBinding largeurDisponible;
	private final DoubleBinding hauteurDisponible;
	private final JoueurActifView joueurActif;
	private final List<JoueurAdversaireView> adversaires = new ArrayList<>();

	public BarreJoueursView(DoubleBinding largeurDisponible, DoubleBinding hauteurDisponible) {
		this.largeurDisponible = largeurDisponible;
		this.hauteurDisponible = hauteurDisponible;

		root.setAlignment(Pos.BOTTOM_LEFT);
		root.setPadding(new Insets(15, 0, 0, 0));
		root.setFillHeight(false);
		root.spacingProperty().bind(largeurDisponible.multiply(0.01));

		joueurActif = new JoueurActifView(
				largeurDisponible.multiply(0.35),
				hauteurDisponible.multiply(0.9));
	}

	public HBox getRoot() {
		return root;
	}

	public JoueurActifView getJoueurActif() {
		return joueurActif;
	}

	public List<JoueurAdversaireView> getAdversaires() {
		return adversaires;
	}

	// joueurs.get(0) est le joueur actif, les autres sont affichés à droite
	public void setJoueurs(List<InfoJoueur> joueurs) {
		root.getChildren().clear();
		adversaires.clear();

		joueurActif.update(joueurs.get(0));
		root.getChildren().add(joueurActif.getRoot());

		for (int i = 1; i < joueurs.size(); i++) {
			JoueurAdversaireView adversaire = new JoueurAdversaireView(
					largeurDisponible.multiply(0.18),
					hauteurDisponible.multiply(0.5));
			adversaire.update(joueurs.get(i));
			adversaires.add(adversaire);
			root.getChildren().add(adversaire.getRoot());
		}
	}
}
