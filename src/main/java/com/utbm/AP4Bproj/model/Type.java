package com.utbm.AP4Bproj.model;

import java.awt.Color;

/**
 * Roles des joueurs et types de cartes Badge (DIRECTION = joker multicolore).
 */
public enum Type {
	ETUDIANT("Etudiant", "Sac d'ecole", new Color(52, 152, 219)),
	PROF("Professeur", "Livre", new Color(231, 76, 60)),
	ENTREPRISE("Entreprise", "Mallette", new Color(46, 204, 113)),
	CHERCHEUR("Chercheur", "Fiole", new Color(155, 89, 182)),
	SECURITE("Securite", "Talkie-walkie", new Color(243, 156, 18)),
	AGENTENTRETIEN("Agent d'entretien", "Balai", new Color(26, 188, 156)),
	DIRECTION("Direction (Joker)", "Badge Direction", new Color(241, 196, 15));

	private final String libelle;
	private final String nomPion;
	private final Color couleur;

	Type(String libelle, String nomPion, Color couleur) {
		this.libelle = libelle;
		this.nomPion = nomPion;
		this.couleur = couleur;
	}

	public String getLibelle() {
		return libelle;
	}

	public String getNomPion() {
		return nomPion;
	}

	public Color getCouleur() {
		return couleur;
	}

	public boolean estRoleJoueur() {
		return this != DIRECTION;
	}

	public static Type[] getRolesJouables() {
		return new Type[] { ETUDIANT, PROF, ENTREPRISE, CHERCHEUR, SECURITE, AGENTENTRETIEN };
	}
}
