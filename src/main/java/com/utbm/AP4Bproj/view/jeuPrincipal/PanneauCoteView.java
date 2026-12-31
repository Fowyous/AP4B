package com.utbm.AP4Bproj.view.jeuPrincipal;

import java.util.ArrayList;
import java.util.List;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class PanneauCoteView {

	private static final int NB_CARTES_VISIBLES = 5;

	private final VBox root = new VBox(15);
	private final CarteView piocheBadges;
	private final CarteView piocheMissions;
	private final Label comptePiocheBadges = new Label();
	private final Label comptePiocheMissions = new Label();
	private final List<CarteView> cartesVisibles = new ArrayList<>();

	public PanneauCoteView() {
		root.setPadding(new Insets(15));
		root.setAlignment(Pos.TOP_CENTER);
		root.setStyle("-fx-border-color: black; -fx-border-width: 1;");

		piocheBadges = new CarteView(root.widthProperty().multiply(0.35), root.heightProperty().multiply(0.18));
		piocheMissions = new CarteView(root.widthProperty().multiply(0.35), root.heightProperty().multiply(0.18));
		piocheBadges.setDosVisible(false);
		piocheMissions.setDosVisible(false);

		HBox piles = new HBox(12,
				creerPile("Pioche badges", piocheBadges, comptePiocheBadges),
				creerPile("Pioche missions", piocheMissions, comptePiocheMissions));
		piles.setAlignment(Pos.CENTER);
		root.getChildren().add(piles);

		for (int i = 0; i < NB_CARTES_VISIBLES; i++) {
			CarteView carte = new CarteView(
					root.widthProperty().multiply(0.8),
					root.heightProperty().multiply(0.19));
			carte.setDosVisible(true);
			cartesVisibles.add(carte);
			root.getChildren().add(carte.getRoot());
		}
	}

	private VBox creerPile(String titre, CarteView carte, Label compte) {
		VBox boite = new VBox(4, new Label(titre), carte.getRoot(), compte);
		boite.setAlignment(Pos.CENTER);
		return boite;
	}

	public VBox getRoot() {
		return root;
	}

	public CarteView getPioche() {
		return piocheBadges;
	}

	public CarteView getPiocheMissions() {
		return piocheMissions;
	}

	public void setCompteurs(int taillePioche, int taillepiocheMissions) {
		comptePiocheBadges.setText(String.valueOf(taillePioche));
		comptePiocheMissions.setText(String.valueOf(taillepiocheMissions));
	}

	public void setCartesVisibles(List<String> cartes) {
		for (int i = 0; i < cartesVisibles.size(); i++) {
			cartesVisibles.get(i).setTexte(i < cartes.size() ? cartes.get(i) : "");
		}
	}

}
