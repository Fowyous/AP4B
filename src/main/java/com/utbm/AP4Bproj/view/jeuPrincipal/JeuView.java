package com.utbm.AP4Bproj.view.jeuPrincipal;

import javafx.beans.binding.Bindings;
import javafx.beans.binding.DoubleBinding;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Text;

public class JeuView {

	private final BorderPane root = new BorderPane();
	//private final TableauScoreView tableauScore;
	private final BarreJoueursView barreJoueurs;
	private final PanneauCoteView panneauCote;

	public JeuView() {
		//tableauScore = new TableauScoreView(root.widthProperty().multiply(0.7));
		barreJoueurs = new BarreJoueursView(
				root.widthProperty().multiply(0.7),
				root.heightProperty().multiply(0.45));
		panneauCote = new PanneauCoteView();

		panneauCote.getRoot().prefWidthProperty().bind(root.widthProperty().multiply(0.25));
		panneauCote.getRoot().prefHeightProperty().bind(root.heightProperty());

		BorderPane centre = new BorderPane();
		centre.setBottom(barreJoueurs.getRoot());
		centre.setPadding(new Insets(15));

		root.setCenter(centre);
		root.setRight(panneauCote.getRoot());
	}

	public BorderPane getRoot() {
		return root;
	}

	public BarreJoueursView getBarreJoueurs() {
		return barreJoueurs;
	}

	public PanneauCoteView getPanneauCote() {
		return panneauCote;
	}
}
