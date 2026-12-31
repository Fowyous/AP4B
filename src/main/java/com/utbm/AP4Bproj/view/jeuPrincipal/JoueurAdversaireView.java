package com.utbm.AP4Bproj.view.jeuPrincipal;


import javafx.beans.binding.Bindings;
import javafx.beans.binding.DoubleBinding;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;

import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class JoueurAdversaireView {
	private final VBox root = new VBox(6);
	private final Label role = new Label();
	private final Label nom = new Label();
	private final Label nbPions = new Label();
	private final Label nbCartesBadges = new Label();
	private final Label nbCartesMissions = new Label();

	public JoueurAdversaireView(DoubleBinding largeur, DoubleBinding hauteur) {
		root.prefWidthProperty().bind(largeur);
		root.prefHeightProperty().bind(hauteur);
		root.setPadding(new Insets(8));
		root.setAlignment(Pos.TOP_CENTER);

		root.styleProperty().bind(
				Bindings.format(
						"-fx-background-color: white; -fx-border-color: black; -fx-border-width: 1; -fx-border-radius: 10; -fx-background-radius: 10; -fx-font-size: %.1fpx;",
						root.heightProperty().multiply(0.1)));

		HBox entete = new HBox(10, role, nom);
		entete.setAlignment(Pos.CENTER);

		root.getChildren().addAll(entete, nbPions, nbCartesBadges, nbCartesMissions);
	}

	public VBox getRoot() {
		return root;
	}

	public void update(InfoJoueur joueur) {		
		role.setText(joueur.role());
		nom.setText(joueur.nom());
		nbPions.setText("NbPions : " + joueur.nbPions());
		nbCartesBadges.setText("cartes badges : " + joueur.nbCartesBadges());
		nbCartesMissions.setText("cartes missions : " + joueur.nbCartesMissions());
	}
}