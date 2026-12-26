package com.utbm.AP4Bproj.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Represente un joueur de la partie (client ou admin/serveur).
 */
public class Joueur implements Serializable {
	private static final long serialVersionUID = 1L;

	public static final int PIONS_INITIAUX = 20;

	private int id;
	private static int nextId = 0;//l'index d'ID. Utilisé pour s'assurer que chaque joueur a un ID different
	private String nom;
	private Type role;
	private boolean estAdmin;
	private int pionsRestants;
	private int score;
	private List<Type> cartesBadges;
	private List<Mission> cartesMissions;
	private List<Mission> cartesAChoisir;

	public Joueur(String nom, boolean estAdmin) {
		this(nom, null, estAdmin);
	}

	public Joueur(String nom, Type role, boolean estAdmin) {
		this.id = nextId++;
		this.nom = nom;
		this.role = role;
		this.estAdmin = estAdmin;
		this.pionsRestants = PIONS_INITIAUX;
		this.score = 0;
		this.cartesBadges = new ArrayList<>();
		this.cartesMissions = new ArrayList<>();
		this.cartesAChoisir = new ArrayList<>();
	}

	public int getId() {
		return id;
	}

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public Type getRole() {
		return role;
	}

	public void setRole(Type role) {
		this.role = role;
	}

	public boolean isEstAdmin() {
		return estAdmin;
	}

	public void setEstAdmin(boolean estAdmin) {
		this.estAdmin = estAdmin;
	}

	public int getPionsRestants() {
		return pionsRestants;
	}

	public void retirerPions(int nb) {
		this.pionsRestants = Math.max(0, this.pionsRestants - nb);
	}

	public int getScore() {
		return score;
	}

	public void ajouterPoints(int pts) {
		this.score += pts;
	}

	public void setScore(int score) {
		this.score = score;
	}

	public List<Type> getCartesBadges() {
		return cartesBadges;
	}

	public void ajouterCarteBadge(Type badge) {
		if (badge != null) {
			cartesBadges.add(badge);
		}
	}

	public boolean possedeCartesBadges(List<Type> requises) {
		List<Type> copieMain = new ArrayList<>(cartesBadges);
		for (Type t : requises) {
			if (!copieMain.remove(t)) {
				return false;
			}
		}
		return true;
	}

	public void retirerCartesBadges(List<Type> aRetirer) {
		for (Type t : aRetirer) {
			cartesBadges.remove(t);
		}
	}

	public int compterBadges(Type type) {
		int c = 0;
		for (Type t : cartesBadges) {
			if (t == type) {
				c++;
			}
		}
		return c;
	}

	public List<Mission> getCartesMissions() {
		return cartesMissions;
	}

	public void ajouterCarteMission(Mission m) {
		if (m != null && !cartesMissions.contains(m)) {
			cartesMissions.add(m);
		}
	}

	protected void mettreCartesAChoisir(List<Mission> cartesAChoisir) {
		this.cartesAChoisir = new ArrayList<>(cartesAChoisir);
	}

	public List<Mission> getCartesAChoisir() {
		return cartesAChoisir;
	}

	public void enleverCartesAchoisir() {
		if (cartesAChoisir != null) {
			cartesAChoisir.clear();
		}
	}

	@Override
	public String toString() {
		return nom + (role != null ? " [" + role.getLibelle() + "]" : "");
	}

	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (!(o instanceof Joueur))
			return false;
		Joueur joueur = (Joueur) o;
		return id == joueur.id;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}
}
