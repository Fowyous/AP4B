package com.utbm.AP4Bproj.controller;

import com.utbm.AP4Bproj.reseau.Serveur;

import javafx.scene.Parent;
import javafx.scene.Scene;

public class NavigateurScene {
	private final Scene scene;
	public NavigateurScene(Scene scene) {
		this.scene = scene;
	}
	
	public void afficher(Parent root) {
		scene.setRoot(root);
	}
	
}
