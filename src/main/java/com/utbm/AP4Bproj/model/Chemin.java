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
}
