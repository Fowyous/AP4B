package com.utbm.AP4Bproj.model;
import java.util.ArrayList;
import java.util.List;

public class Chemin {
	List<PointAcces> points;
	int nbBadges;
	
	Chemin(int nbBadges, PointAcces point1, PointAcces point2){
		this.points = new ArrayList<>();
		this.points.add(point1);
		this.points.add(point2);
		this.nbBadges = nbBadges;
	}
	/**
	 * renvois la liste des cartes qu'on peut utiliser. Pour construire un chemin.
	 * Par example : un chemin avec le type de badge etudiant et necessitant 2 badges
	 * peut etre creer par un des 3 listes de cartes 
	 * etudiant - etudiant
	 * etudiant - direction
	 * direction - direction
	 * alors on obtient une liste de 3 elements dont chaqune est une liste de 2 elements
	 * @return
	 */
	public List<List<Type>> cartesBadgesPossibles(){
		return null;
		//a implementer
		
	}
	//TODO:implementer tout
}
