package com.utbm.AP4Bproj.model;

import java.io.Serializable;
import java.util.Objects;

/**
 * Represente un batiment / point d'acces du campus UTBM de Belfort.
 */
public class PointAcces implements Serializable {
	private static final long serialVersionUID = 1L;

	private int x;
	private int y;
	private String code;
	private String nom;

	public PointAcces(int x, int y) {
		this("", "", x, y);
	}

	public PointAcces(String code, String nom, int x, int y) {
		this.code = code;
		this.nom = nom;
		this.x = x;
		this.y = y;
	}

	public int getX() {
		return x;
	}

	public int getY() {
		return y;
	}

	public String getCode() {
		return code;
	}

	public String getNom() {
		return nom;
	}

	@Override
	public String toString() {
		return (code != null && !code.isEmpty()) ? code + " (" + nom + ")" : "(" + x + "," + y + ")";
	}

	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (!(o instanceof PointAcces))
			return false;
		PointAcces that = (PointAcces) o;
		if (code != null && !code.isEmpty() && that.code != null && !that.code.isEmpty()) {
			return Objects.equals(code, that.code);
		}
		return x == that.x && y == that.y;
	}

	@Override
	public int hashCode() {
		if (code != null && !code.isEmpty()) {
			return Objects.hash(code);
		}
		return Objects.hash(x, y);
	}
}
