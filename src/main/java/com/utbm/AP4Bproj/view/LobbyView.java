package com.utbm.AP4Bproj.view;


import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.utbm.AP4Bproj.model.Type;

import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

public class LobbyView {
	private static final String ATTENTE = "Attente joueur";
	
	private final VBox root = new VBox(30);
	private final Text titre = new Text("Code Partie");
	private final TextField champCode = new TextField();
	private final VBox listeRoles = new VBox(12);
	private final Map<String, Label> labelsJoueurs = new LinkedHashMap<>();
	private final Button commencer = new Button("Commencer");
	
	public LobbyView(String code) {
		List<String> roles = new ArrayList<>();
		for (Type role : Type.getRolesJouables()) {
			roles.add(role.getLibelle());
		}
		this(code, roles);
	}
	
	public LobbyView(String code, List<String> roles) {
		titre.setFont(new Font(28));
		titre.setFill(Color.DARKSLATEBLUE);
		champCode.setEditable(false);
        champCode.setAlignment(Pos.CENTER);
        champCode.setMaxWidth(300);
        champCode.setFont(Font.font(24));
        champCode.setStyle(
                "-fx-background-color: white;" +
                "-fx-border-color: darkslateblue;" +
                "-fx-border-width: 2;" +
                "-fx-border-radius: 8;" +
                "-fx-background-radius: 8;");
        setCode(code);
        
        listeRoles.setMaxWidth(500);
        for (String role : roles) {
            listeRoles.getChildren().add(creerLigneRole(role));
        }
        
        commencer.setPrefSize(200, 50);
        commencer.setStyle("-fx-font-size: 18px;");
        root.setAlignment(Pos.TOP_CENTER);
        root.setPadding(new Insets(40));
        Region espace = new Region();
        VBox.setVgrow(espace, Priority.ALWAYS);
        root.getChildren().addAll(titre, champCode, listeRoles, espace, commencer);
   
	}
	
	private HBox creerLigneRole(String role) {
        Label nomRole = new Label(role);
        nomRole.setFont(Font.font(18));
        nomRole.setStyle("-fx-font-weight: bold;");
        nomRole.setMinWidth(180);
        Label joueur = new Label();
        joueur.setFont(Font.font(16));
        joueur.setMinWidth(200);
        labelsJoueurs.put(role, joueur);
        setJoueur(role, null);
        HBox ligne = new HBox(20, nomRole, joueur);
        ligne.setAlignment(Pos.CENTER_LEFT);
        ligne.setPadding(new Insets(10, 15, 10, 15));
        ligne.setStyle("-fx-background-color: #f2f2f8; -fx-background-radius: 6;");
        return ligne;
	}
	
	public void setJoueur(String role, String nomJoueur) {
		Label label = labelsJoueurs.get(role);
		if (label == null) {
			throw new IllegalArgumentException("Rôle inconnu : " + role);
		}
		
		boolean libre = nomJoueur == null || nomJoueur.isBlank();
		label.setText(libre ? ATTENTE : nomJoueur);
        label.setStyle(libre
                ? "-fx-text-fill: gray; -fx-font-style: italic;"
                : "-fx-text-fill: darkslateblue; -fx-font-weight: bold;");
	}
	
	public Button getBoutonCommencer() {
		return commencer;
	}
	
	public VBox getRoot() {
		return root;
	}
	
	private void setCode(String code) {
		champCode.setText(code);
	}
	
	
}
