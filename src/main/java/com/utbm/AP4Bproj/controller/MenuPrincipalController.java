package com.utbm.AP4Bproj.controller;

import com.utbm.AP4Bproj.view.CommencerMenuView;
import com.utbm.AP4Bproj.view.MenuPrincipal;

import javafx.scene.Scene;

public class MenuPrincipalController {
	private final MenuPrincipal view;
	private final NavigateurScene navigateur;
	
	public MenuPrincipalController(MenuPrincipal view, NavigateurScene navigateur) {
		this.view = view;
		this.navigateur = navigateur;
		attachListeners();
	}
	
	private void attachListeners() {
		view.getBoutonCommencer().setOnAction(e -> onCommencer());
		view.getBoutonReprendre().setOnAction(e -> onReprendre());
		view.getBoutonParametres().setOnAction(e -> onParametres());
	}
	
	private void onCommencer() {
		CommencerMenuView commencerView = new CommencerMenuView();
		new CommencerMenuController(commencerView, navigateur);
		navigateur.afficher(commencerView.getRoot());
	}
	private void onReprendre() {
		//TODO:implementer
	}
	private void onParametres() {
		//TODO:implementer
	}
}
