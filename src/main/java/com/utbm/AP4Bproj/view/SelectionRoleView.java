package com.utbm.AP4Bproj.view;

import javafx.beans.binding.Bindings;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.image.Image;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

public class SelectionRoleView {
	private final VBox root = new VBox(40);
	private final Button etudiant;
	private final Button chercheur;
	private final Button professeur;
	private final Button entreprise;
	private final Button securite;
	private final Button agentEntretien;
	private final Button retour;
	private final Text textPrincipal;
	private final TextField champNomUtilisateur;
	
	public SelectionRoleView() {
		textPrincipal = new Text(100, 100, "Choix Role");
		textPrincipal.setFont(new Font(28));
		textPrincipal.setFill(Color.DARKSLATEBLUE);

		champNomUtilisateur = new TextField();
		champNomUtilisateur.setPromptText("Choisir votre nom d'utilisateur");
		
		etudiant  = creerBouton("/icons/backpack.png");
		chercheur = creerBouton("/icons/flask.png");
		professeur= creerBouton("/icons/book.png");
		entreprise= creerBouton("/icons/cash.png");
		securite  = creerBouton("/icons/torch.png");
		agentEntretien = creerBouton("/icons/broom.png");

		retour    = new Button("Retour");
		
		HBox retourLigne = new HBox(retour);
		retourLigne.setAlignment(Pos.TOP_LEFT);
		retourLigne.setPadding(new Insets(15));
		HBox titreLigne = new HBox(textPrincipal);
		titreLigne.setAlignment(Pos.CENTER);
		HBox nomLigne = new HBox(champNomUtilisateur);
		nomLigne.setAlignment(Pos.CENTER);
		
		retour.prefWidthProperty().bind(root.widthProperty().multiply(0.12));
		retour.prefHeightProperty().bind(root.heightProperty().multiply(0.07));
		retour.styleProperty().bind(
				Bindings.format("-fx-font-size: %.1fpx;",
                        root.heightProperty().multiply(0.025))
				);
		champNomUtilisateur.prefWidthProperty().bind(root.widthProperty().multiply(0.30));
		champNomUtilisateur.styleProperty().bind(Bindings.format("-fx-font-size : %.1fpx", root.heightProperty().multiply(0.025)));
		
		HBox boutonLigne = new HBox(150, etudiant, professeur, chercheur, entreprise, securite, agentEntretien);
		boutonLigne.setAlignment(Pos.CENTER);
		boutonLigne.spacingProperty().bind(root.widthProperty().multiply(0.10));

        for (Button button : new Button[]{etudiant, professeur, chercheur, entreprise, securite, agentEntretien}) {
            button.prefWidthProperty().bind(root.widthProperty().multiply(0.20));
            button.prefHeightProperty().bind(root.heightProperty().multiply(0.10));

            button.styleProperty().bind(
                    Bindings.format("-fx-font-family: 'Segoe UI Emoji'; -fx-font-size: %.1fpx;",
                            root.heightProperty().multiply(0.035)));
            

        }
        StackPane centre = new StackPane(boutonLigne);
        VBox.setVgrow(centre, Priority.ALWAYS);
        root.getChildren().addAll(retourLigne, titreLigne, nomLigne, centre);
        
        root.heightProperty().addListener((obs, oldH, newH) ->
        textPrincipal.setFont(Font.font(newH.doubleValue() * 0.05)));
	}
	
	private Button creerBouton(String cheminImage) {
	    ImageView icone = new ImageView(
	            new Image(getClass().getResourceAsStream(cheminImage)));
	    icone.setPreserveRatio(true);
	    icone.fitHeightProperty().bind(root.heightProperty().multiply(0.06));

	    Button b = new Button();
	    b.setGraphic(icone);
	    b.setContentDisplay(ContentDisplay.CENTER);
	    return b;
	}
	
	public TextField getChampNomUtilisateur() {
		return champNomUtilisateur;
	}
	public Button getBoutonEtudiant() {
		return etudiant;
	}
	public Button getBoutonChercheur() {
		return chercheur;
	}
	public Button getBoutonEntreprise() {
		return entreprise;
	}
	public Button getBoutonProfesseur() {
		return professeur;
	}
	public Button getBoutonSecurite() {
		return securite;
	}
	public Button getBoutonAgentEntretien() {
		return agentEntretien;
	}

	public Button getBoutonRetour() {
		return retour;
	}
	public VBox getRoot() {
		return root;
	}
}
