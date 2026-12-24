package com.utbm.AP4Bproj.view;


import javafx.beans.binding.Bindings;
import javafx.geometry.Pos;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class MenuPrincipal {
	private final VBox root = new VBox(40);
	private final Text textPrincipal;
	private final Button commencer;
	private final Button reprendre;
	private final Button parametres;
	
	public MenuPrincipal() {
		textPrincipal = new Text(100, 100, "AP4B");
		textPrincipal.setFont(new Font(28));
		textPrincipal.setFill(Color.DARKSLATEBLUE);
		
		commencer = new Button("Commencer");
		reprendre = new Button("Reprendre");
		parametres = new Button("parametres");
		
        for (Button button : new Button[]{commencer, reprendre, parametres}) {
            button.prefWidthProperty().bind(root.widthProperty().multiply(0.20));
            button.prefHeightProperty().bind(root.heightProperty().multiply(0.10));

            button.styleProperty().bind(
                    Bindings.format("-fx-font-size: %.1fpx;",
                            root.heightProperty().multiply(0.035)));
        }
        
		HBox boutonLigne = new HBox(150, commencer, reprendre, parametres);
		boutonLigne.setAlignment(Pos.CENTER);
		
		boutonLigne.spacingProperty().bind(root.widthProperty().multiply(0.10));
		
		root.setAlignment(Pos.CENTER);
		root.spacingProperty().bind(root.heightProperty().multiply(0.07));
        root.getChildren().addAll(textPrincipal, boutonLigne);

        root.heightProperty().addListener((obs, oldH, newH) ->
                textPrincipal.setFont(Font.font(newH.doubleValue() * 0.05)));
	
	}
	
	public Button getBoutonCommencer() {
		return commencer;
	}
	public Button getBoutonReprendre() {
		return reprendre;
	}

	public Button getBoutonParametres() {
		return parametres;
	}
	public VBox getRoot() {
		return root;
	}
}
