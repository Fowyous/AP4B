package com.utbm.AP4Bproj.controller;

import java.io.IOException;

import com.utbm.AP4Bproj.model.Joueur;
import com.utbm.AP4Bproj.model.Type;
import com.utbm.AP4Bproj.reseau.Serveur;
import com.utbm.AP4Bproj.view.LobbyView;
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
		if (isStart) {
			String nomUtilisateur = view.getChampNomUtilisateur().getText().trim();
			if (nomUtilisateur.isEmpty()) {
				return;
			}
			Joueur admin = new Joueur(nomUtilisateur,type, true);
			
			try {
				Serveur serveur = new Serveur(admin);
				LobbyView view = new LobbyView(serveur.getCodePartie());
				new LobbyController(view, navigateur);
				navigateur.afficher(view.getRoot());
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		//TODO:faire le else. Le menu pour quelqu'un quand il joigne. Il aura des boutons grisé car il y aura des roles déja prise.
	}

	private void onRetour() {
		MenuPrincipal principalView = new MenuPrincipal();
		new MenuPrincipalController(principalView, navigateur);
		navigateur.afficher(principalView.getRoot());
	}
}
