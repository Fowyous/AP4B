package com.utbm.AP4Bproj.view;

import javafx.beans.binding.Bindings;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

public class CommencerMenuView {
	private final VBox root = new VBox(40);
	private final Button commencer;
	private final Button rejoindre;
	private final Button retour;
	public CommencerMenuView() {
		
		commencer = new Button("Commencer Partie");
		rejoindre = new Button("Rejoindre Partie");
		retour    = new Button("Retour");
		
		HBox retourLigne = new HBox(retour);
		retourLigne.setAlignment(Pos.TOP_LEFT);
		retourLigne.setPadding(new Insets(15));
		
		retour.prefWidthProperty().bind(root.widthProperty().multiply(0.12));
		retour.prefHeightProperty().bind(root.heightProperty().multiply(0.07));
		retour.styleProperty().bind(
				Bindings.format("-fx-font-size: %.1fpx;",
                        root.heightProperty().multiply(0.025))
				);
		
		HBox boutonLigne = new HBox(150, commencer, rejoindre);
		boutonLigne.setAlignment(Pos.CENTER);
		boutonLigne.spacingProperty().bind(root.widthProperty().multiply(0.10));

        for (Button button : new Button[]{commencer, rejoindre}) {
            button.prefWidthProperty().bind(root.widthProperty().multiply(0.20));
            button.prefHeightProperty().bind(root.heightProperty().multiply(0.10));

            button.styleProperty().bind(
                    Bindings.format("-fx-font-size: %.1fpx;",
                            root.heightProperty().multiply(0.035)));
            

        }
        StackPane centre = new StackPane(boutonLigne);
        VBox.setVgrow(centre, Priority.ALWAYS);
        root.getChildren().addAll(retourLigne, centre);
	
	}
	
	public Button getBoutonCommencer() {
		return commencer;
	}
	public Button getBoutonRejoindre() {
		return rejoindre;
	}

	public Button getBoutonRetour() {
		return retour;
	}
	public VBox getRoot() {
		return root;
	}
}
