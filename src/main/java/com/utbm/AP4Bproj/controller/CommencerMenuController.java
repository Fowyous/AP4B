package com.utbm.AP4Bproj.controller;

import com.utbm.AP4Bproj.view.CommencerMenuView;
import com.utbm.AP4Bproj.view.MenuPrincipal;
import com.utbm.AP4Bproj.view.SelectionRoleView;
import com.utbm.AP4Bproj.view.jeuPrincipal.JeuView;

public class CommencerMenuController {
	private final CommencerMenuView view;
	private final NavigateurScene navigateur;
	
	public CommencerMenuController(CommencerMenuView view, NavigateurScene navigateur) {
		this.view = view;
		this.navigateur = navigateur;
		attachListeners();
	}
	
	private void attachListeners() {
		view.getBoutonCommencer().setOnAction(e -> onCommencer());
		view.getBoutonRejoindre().setOnAction(e -> onRejoindre());
		view.getBoutonRetour().setOnAction(e -> onRetour());
	}
	
	private void onCommencer() {
		SelectionRoleView roleView = new SelectionRoleView();
		new SelectionRoleController(roleView, navigateur, true);
		navigateur.afficher(roleView.getRoot());


	}
	private void onRejoindre() {
		//TODO:implementer
	}
	private void onRetour() {
		MenuPrincipal principalView = new MenuPrincipal();
		new MenuPrincipalController(principalView, navigateur);
		navigateur.afficher(principalView.getRoot());
	}
}
