package com.utbm.AP4Bproj.model;

import java.io.Serializable;
import java.util.Objects;

/**
 * Carte objectif reliant deux PointAcces du campus de l'UTBM.
 */
public class Mission implements Serializable {
	private static final long serialVersionUID = 1L;

	private PointAcces depart;
	private PointAcces arrivee;
	private String description;
	private int points;
	private boolean completee;

	public Mission() {
		this.completee = false;
	}

	public Mission(PointAcces depart, PointAcces arrivee, String description, int points) {
		this.depart = depart;
		this.arrivee = arrivee;
		this.description = description;
		this.points = points;
		this.completee = false;
	}

	public PointAcces getDepart() {
		return depart;
	}

	public PointAcces getArrivee() {
		return arrivee;
	}

	public String getDescription() {
		return description;
	}

	public int getPoints() {
		return points;
	}

	public boolean isCompletee() {
		return completee;
	}

	public void setCompletee(boolean completee) {
		this.completee = completee;
	}

	public String getTitreCourt() {
		if (depart == null || arrivee == null) {
			return "Mission";
		}
		return depart.getCode() + " -> " + arrivee.getCode() + " (" + points + " pts)";
	}

	@Override
	public String toString() {
		return getTitreCourt() + " : " + description;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (!(o instanceof Mission))
			return false;
		Mission mission = (Mission) o;
		return points == mission.points
				&& Objects.equals(depart, mission.depart)
				&& Objects.equals(arrivee, mission.arrivee)
				&& Objects.equals(description, mission.description);
	}

	@Override
	public int hashCode() {
		return Objects.hash(depart, arrivee, description, points);
	}
}
