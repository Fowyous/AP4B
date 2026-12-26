package com.utbm.AP4Bproj.controller;

import com.utbm.AP4Bproj.view.LobbyView;

public class LobbyController {
	private final LobbyView view;
	private final NavigateurScene navigateur;
	
	public LobbyController(LobbyView view, NavigateurScene navigateur) {
		this.view = view;
		this.navigateur = navigateur;
		attachListeners();
	}
	
	private void attachListeners() {
		view.getBoutonCommencer().setOnAction(e -> onCommencer());
	}
	
	private void onCommencer() {
		//a implementer
	}
}
