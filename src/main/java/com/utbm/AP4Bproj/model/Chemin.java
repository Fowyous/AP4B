package com.utbm.AP4Bproj.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Liaison entre deux PointAcces du campus necessitant nbBadges cartes.
 */
public class Chemin implements Serializable {
	private static final long serialVersionUID = 1L;

	private List<PointAcces> points;
	private int nbBadges;
	private Type typeBadge; // null si chemin neutre (n'importe quelle couleur unie acceptee)
	private Joueur proprietaire;

	public Chemin(int nbBadges, PointAcces point1, PointAcces point2) {
		this(nbBadges, null, point1, point2);
	}

	public Chemin(int nbBadges, Type typeBadge, PointAcces point1, PointAcces point2) {
		this.points = new ArrayList<>();
		this.points.add(point1);
		this.points.add(point2);
		this.nbBadges = nbBadges;
		this.typeBadge = typeBadge;
		this.proprietaire = null;
	}

	/**
	 * Renvoie la liste des combinaisons de cartes utilisables pour construire ce chemin.
	 */
	public List<List<Type>> cartesBadgesPossibles() {
		List<List<Type>> resultats = new ArrayList<>();
		if (typeBadge != null && typeBadge != Type.DIRECTION) {
			ajouterCombinaisonsPourType(resultats, typeBadge, true);
		} else {
			Type[] roles = Type.getRolesJouables();
			for (int i = 0; i < roles.length; i++) {
				ajouterCombinaisonsPourType(resultats, roles[i], i == 0);
			}
		}
		return resultats;
	}

	private void ajouterCombinaisonsPourType(List<List<Type>> resultats, Type typeCible, boolean inclureToutJoker) {
		int minNormales = inclureToutJoker ? 0 : 1;
		for (int nbNormales = nbBadges; nbNormales >= minNormales; nbNormales--) {
			List<Type> combinaison = new ArrayList<>();
			for (int i = 0; i < nbNormales; i++) {
				combinaison.add(typeCible);
			}
			for (int j = nbNormales; j < nbBadges; j++) {
				combinaison.add(Type.DIRECTION);
			}
			resultats.add(combinaison);
		}
	}

	public boolean estLibre() {
		return proprietaire == null;
	}

	public int getPoints() {
		switch (nbBadges) {
		case 1:
			return 1;
		case 2:
			return 2;
		case 3:
			return 4;
		case 4:
			return 7;
		case 5:
			return 10;
		case 6:
			return 15;
		default:
			return nbBadges;
		}
	}

	public List<PointAcces> getPointsAcces() {
		return points;
	}

	public PointAcces getPoint1() {
		return points.get(0);
	}

	public PointAcces getPoint2() {
		return points.get(1);
	}

	public int getNbBadges() {
		return nbBadges;
	}

	public Type getTypeBadge() {
		return typeBadge;
	}

	public Joueur getProprietaire() {
		return proprietaire;
	}

	public void setProprietaire(Joueur proprietaire) {
		this.proprietaire = proprietaire;
	}

	@Override
	public String toString() {
		String typeStr = (typeBadge == null) ? "Neutre" : typeBadge.getLibelle();
		return getPoint1().getCode() + " <-> " + getPoint2().getCode() + " [" + nbBadges + "x " + typeStr + "]";
	}

	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (!(o instanceof Chemin))
			return false;
		Chemin chemin = (Chemin) o;
		return nbBadges == chemin.nbBadges
				&& Objects.equals(typeBadge, chemin.typeBadge)
				&& ((Objects.equals(getPoint1(), chemin.getPoint1()) && Objects.equals(getPoint2(), chemin.getPoint2()))
						|| (Objects.equals(getPoint1(), chemin.getPoint2()) && Objects.equals(getPoint2(), chemin.getPoint1())));
	}

	@Override
	public int hashCode() {
		return Objects.hash(nbBadges, typeBadge, getPoint1().hashCode() + getPoint2().hashCode());
	}
}
