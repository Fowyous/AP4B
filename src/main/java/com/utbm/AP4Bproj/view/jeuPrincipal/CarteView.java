package com.utbm.AP4Bproj.view.jeuPrincipal;

import javafx.beans.binding.Bindings;
import javafx.beans.binding.DoubleBinding;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.geometry.Pos;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Text;

public class CarteView {

	private final StackPane root = new StackPane();
	private final Text texte = new Text();
	private final StringProperty fond = new SimpleStringProperty("white");

	public CarteView(DoubleBinding largeur, DoubleBinding hauteur) {
		root.prefWidthProperty().bind(largeur);
		root.prefHeightProperty().bind(hauteur);
		root.setAlignment(Pos.CENTER);

		root.styleProperty().bind(
				Bindings.format(
						"-fx-background-color: %s; -fx-border-color: black; -fx-border-radius: 8; -fx-background-radius: 8; -fx-font-size: %.1fpx;",
						fond,
						root.heightProperty().multiply(0.3)));

		root.getChildren().add(texte);
	}

	public StackPane getRoot() {
		return root;
	}

	public void setTexte(String valeur) {
		texte.setText(valeur);
	}

	public void setDosVisible(boolean dos) {
		fond.set(dos ? "darkslategray" : "white");
	};

}
