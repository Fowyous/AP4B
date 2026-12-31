package com.utbm.AP4Bproj.view.jeuPrincipal;


import java.util.ArrayList;
import java.util.List;

import javafx.beans.binding.Bindings;
import javafx.beans.binding.DoubleBinding;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.control.Button;

public class JoueurActifView {


	private static final int NB_BOUTONS_DROITE = 7;
	private static final int COLONNES_GRILLE = 4;

	private final VBox root = new VBox(10);
	private final Label role = new Label();
	private final Label nom = new Label();
	private final Label nbPions = new Label();
	private final VBox boutonsGaucheBox = new VBox(6);
	private final GridPane grilleDroite = new GridPane();
	private final List<Button> boutonsGauche = new ArrayList<>();
	private final List<Button> boutonsDroite = new ArrayList<>();
	private final StringProperty couleurBordure = new SimpleStringProperty("black");

	public JoueurActifView(DoubleBinding largeur, DoubleBinding hauteur) {
		root.prefWidthProperty().bind(largeur);
		root.prefHeightProperty().bind(hauteur);
		root.setPadding(new Insets(10));

		root.styleProperty().bind(
				Bindings.format(
						"-fx-background-color: white; -fx-border-color: %s; -fx-border-width: 3; -fx-border-radius: 12; -fx-background-radius: 12; -fx-font-size: %.1fpx;",
						couleurBordure,
						root.heightProperty().multiply(0.04)));

		HBox entete = new HBox(20, role, nom);
		entete.setAlignment(Pos.CENTER);

		VBox colonneGauche = new VBox(8, nbPions, boutonsGaucheBox);
		colonneGauche.setAlignment(Pos.TOP_LEFT);
		colonneGauche.prefWidthProperty().bind(root.widthProperty().multiply(0.3));

		grilleDroite.setHgap(8);
		grilleDroite.setVgap(8);
		grilleDroite.setAlignment(Pos.CENTER);
		grilleDroite.prefWidthProperty().bind(root.widthProperty().multiply(0.6));
		creerBoutonsDroite();

		HBox corps = new HBox(15, colonneGauche, grilleDroite);
		corps.setAlignment(Pos.CENTER);
		VBox.setVgrow(corps, Priority.ALWAYS);

		root.getChildren().addAll(entete, corps);
	}

	private void creerBoutonsDroite() {
		for (int i = 0; i < NB_BOUTONS_DROITE; i++) {
			Button bouton = new Button();
			bouton.prefWidthProperty().bind(root.widthProperty().multiply(0.13));
			bouton.prefHeightProperty().bind(root.heightProperty().multiply(0.12));

			int ligne = i / COLONNES_GRILLE;
			int colonne = i % COLONNES_GRILLE;
			grilleDroite.add(bouton, colonne, ligne);
			boutonsDroite.add(bouton);
		}
	}

	public VBox getRoot() {
		return root;
	}

	public List<Button> getBoutonsGauche() {
		return boutonsGauche;
	}

	public List<Button> getBoutonsDroite() {
		return boutonsDroite;
	}

	public void update(InfoJoueur joueur) {
		role.setText(joueur.role());
		nom.setText(joueur.nom());
		nbPions.setText("Nb Pions : " + joueur.nbPions());
		couleurBordure.set("dodgerblue");
	}

	public void setBoutonsGauche(List<String> libelles) {
		boutonsGaucheBox.getChildren().clear();
		boutonsGauche.clear();

		for (String libelle : libelles) {
			Button bouton = new Button(libelle);
			bouton.prefWidthProperty().bind(root.widthProperty().multiply(0.25));
			bouton.prefHeightProperty().bind(root.heightProperty().multiply(0.06));
			boutonsGauche.add(bouton);
			boutonsGaucheBox.getChildren().add(bouton);
		}
	}
}
