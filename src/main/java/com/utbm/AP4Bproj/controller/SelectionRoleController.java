package com.utbm.AP4Bproj.controller;

import com.utbm.AP4Bproj.model.Type;
import com.utbm.AP4Bproj.view.MenuPrincipal;
import com.utbm.AP4Bproj.view.SelectionRoleView;

public class SelectionRoleController {
	private final SelectionRoleView view;
	private final NavigateurScene navigateur;
	private final boolean isStart;
	/**
	 * 
	 * @param view
	 * @param navigateur
	 * @param isStart il s'agit de si on a cliquer sur le bouton de commencer une nouvelle partie.
	 */
	public SelectionRoleController(SelectionRoleView view, NavigateurScene navigateur, boolean isStart) {
		this.view = view;
		this.navigateur = navigateur;
		this.isStart = isStart;
		attachListeners();
	}
	
	private void attachListeners() {
		view.getBoutonEtudiant().setOnAction(e -> onChoixRole(Type.ETUDIANT));
		view.getBoutonAgentEntretien().setOnAction(e -> onChoixRole(Type.AGENTENTRETIEN));
		view.getBoutonChercheur().setOnAction(e -> onChoixRole(Type.CHERCHEUR));
		view.getBoutonEntreprise().setOnAction(e -> onChoixRole(Type.ENTREPRISE));
		view.getBoutonProfesseur().setOnAction(e -> onChoixRole(Type.PROF));
		view.getBoutonSecurite().setOnAction(e -> onChoixRole(Type.SECURITE));
		view.getBoutonRetour().setOnAction(e -> onRetour());
	}
	
	private void onChoixRole(Type type) {
		//TODO:implementer
	}

	private void onRetour() {
		MenuPrincipal principalView = new MenuPrincipal();
		new MenuPrincipalController(principalView, navigateur);
		navigateur.afficher(principalView.getRoot());
	}
}
