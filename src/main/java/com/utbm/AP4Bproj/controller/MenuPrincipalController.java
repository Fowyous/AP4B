package com.utbm.AP4Bproj.controller;

import com.utbm.AP4Bproj.view.MenuPrincipal;

public class MenuPrincipalController {
	private final MenuPrincipal view;
	
	public MenuPrincipalController(MenuPrincipal view) {
		this.view = view;
		attachListeners();
	}
	
	private void attachListeners() {
		view.getBoutonCommencer().setOnAction(e -> onCommencer());
		view.getBoutonReprendre().setOnAction(e -> onReprendre());
	}
	
	private void onCommencer() {
		//TODO:implementer
	}
	private void onReprendre() {
		//TODO:implementer
	}
}
