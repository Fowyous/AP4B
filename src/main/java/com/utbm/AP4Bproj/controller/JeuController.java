package com.utbm.AP4Bproj.controller;

import java.util.List;

import com.utbm.AP4Bproj.model.Type;
import com.utbm.AP4Bproj.view.jeuPrincipal.InfoJoueur;
import com.utbm.AP4Bproj.view.jeuPrincipal.JeuView;

public class JeuController {

	private static final int MIN_JOUEURS = 1;
	private static final int MAX_JOUEURS = 5;

	private final JeuView view;
	private final NavigateurScene navigateur;

	public JeuController(JeuView view, NavigateurScene navigateur) {
		this.view = view;
		this.navigateur = navigateur;
		attachListeners();
		//pour tester:
		List<InfoJoueur> joueurs = List.of(
			    new InfoJoueur("Alice", Type.ETUDIANT.getLibelle() ,0,0,0),
			    new InfoJoueur("Bob",Type.CHERCHEUR.getLibelle(),0,0,0),
			    new InfoJoueur("Charlie",Type.AGENTENTRETIEN.getLibelle(),0,0,0),
			    new InfoJoueur("Diana",Type.ENTREPRISE.getLibelle(),0,0,0),
			    new InfoJoueur("Evan",Type.PROF.getLibelle(),0,0,0)
			);

		afficherJoueurs(joueurs);
	}

	private void attachListeners() {
		view.getPanneauCote().getPioche().getRoot().setOnMouseClicked(e -> onPiocher());
		view.getPanneauCote().getPiocheMissions().getRoot().setOnMouseClicked(e -> onRamasser());
	}

	// joueurs.get(0) doit être le joueur actif (affiché en grand à gauche)
	public void afficherJoueurs(List<InfoJoueur> joueurs) {
		if (joueurs.size() < MIN_JOUEURS || joueurs.size() > MAX_JOUEURS) {
			throw new IllegalArgumentException("Une partie doit compter entre 1 et 5 joueurs");
		}
//		view.getTableauScore().setJoueurs(joueurs);
		view.getBarreJoueurs().setJoueurs(joueurs);
	}

	public void afficherPaquets(int taillePioche, int tailleDefausse) {
		view.getPanneauCote().setCompteurs(taillePioche, tailleDefausse);
	}

	public void afficherCartesVisibles(List<String> cartes) {
		view.getPanneauCote().setCartesVisibles(cartes);
	}
	public void afficherBoutonsJoueurActif(List<String> libelles) {
		view.getBarreJoueurs().getJoueurActif().setBoutonsGauche(libelles);
	}


	private void onPiocher() {
		//TODO: implementer
	}

	private void onRamasser() {
		//TODO: implementer
	}

}
