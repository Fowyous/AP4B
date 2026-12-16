package com.utbm.AP4Bproj.model;

import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

/**
 * Graphe du campus UTBM de Belfort (batiments PointAcces et liaisons Chemin).
 */
public class Plateau implements Serializable {
	private static final long serialVersionUID = 1L;

	private List<PointAcces> pointsAcces;
	private List<Chemin> chemins;

	public Plateau() {
		this.pointsAcces = new ArrayList<>();
		this.chemins = new ArrayList<>();
		initialiserCampusBelfort();
	}

	public void initialiserCampusBelfort() {
		pointsAcces.clear();
		chemins.clear();

		PointAcces me = new PointAcces("ME", "Maison des Etudiants", 445, 115);
		PointAcces f = new PointAcces("F", "Batiment F - Administration", 145, 290);
		PointAcces b = new PointAcces("B", "Batiment B - Amphitheatres", 315, 455);
		PointAcces e = new PointAcces("E", "Batiment E - Vie Etudiante", 465, 285);
		PointAcces i = new PointAcces("I", "Batiment I - Info / Reseaux", 525, 325);
		PointAcces c = new PointAcces("C", "Batiment C - Laboratoires", 620, 215);
		PointAcces a = new PointAcces("A", "Batiment A - Enseignement", 625, 295);
		PointAcces h = new PointAcces("H", "Batiment H - Mecanique", 615, 375);
		PointAcces d = new PointAcces("D", "Batiment D - Gymnase / RU", 755, 360);
		PointAcces g = new PointAcces("G", "Batiment G - Recherche", 895, 440);

		pointsAcces.add(me);
		pointsAcces.add(f);
		pointsAcces.add(b);
		pointsAcces.add(e);
		pointsAcces.add(i);
		pointsAcces.add(c);
		pointsAcces.add(a);
		pointsAcces.add(h);
		pointsAcces.add(d);
		pointsAcces.add(g);

		chemins.add(new Chemin(2, Type.ETUDIANT, f, me));
		chemins.add(new Chemin(2, Type.SECURITE, f, b));
		chemins.add(new Chemin(3, null, f, e));
		chemins.add(new Chemin(2, Type.ETUDIANT, b, e));
		chemins.add(new Chemin(2, Type.PROF, b, i));
		chemins.add(new Chemin(3, Type.AGENTENTRETIEN, b, h));
		chemins.add(new Chemin(2, Type.ETUDIANT, me, e));
		chemins.add(new Chemin(2, Type.CHERCHEUR, me, c));
		chemins.add(new Chemin(1, null, e, i));
		chemins.add(new Chemin(2, Type.PROF, e, c));
		chemins.add(new Chemin(1, Type.PROF, i, a));
		chemins.add(new Chemin(1, Type.ENTREPRISE, i, h));
		chemins.add(new Chemin(1, Type.CHERCHEUR, c, a));
		chemins.add(new Chemin(2, Type.ENTREPRISE, c, d));
		chemins.add(new Chemin(1, null, a, h));
		chemins.add(new Chemin(2, Type.ETUDIANT, a, d));
		chemins.add(new Chemin(2, Type.AGENTENTRETIEN, h, d));
		chemins.add(new Chemin(2, Type.CHERCHEUR, d, g));
		chemins.add(new Chemin(3, Type.ENTREPRISE, h, g));
		chemins.add(new Chemin(4, Type.SECURITE, b, g));
	}

	public PointAcces getPointParCode(String code) {
		for (PointAcces pa : pointsAcces) {
			if (pa.getCode().equalsIgnoreCase(code)) {
				return pa;
			}
		}
		return null;
	}

	public List<PointAcces> getPointsAcces() {
		return pointsAcces;
	}

	public List<Chemin> getChemins() {
		return chemins;
	}

	/**
	 * Parcours en largeur (BFS) verifiant si deux batiments sont relies par les chemins d'un joueur.
	 */
	public boolean sontRelies(Joueur joueur, PointAcces depart, PointAcces arrivee) {
		if (joueur == null || depart == null || arrivee == null) {
			return false;
		}
		if (depart.equals(arrivee)) {
			return true;
		}
		List<Chemin> cheminsJoueur = new ArrayList<>();
		for (Chemin c : chemins) {
			if (joueur.equals(c.getProprietaire())) {
				cheminsJoueur.add(c);
			}
		}
		return sontReliesViaChemins(cheminsJoueur, depart, arrivee);
	}

	public static boolean sontReliesViaChemins(List<Chemin> cheminsJoueur, PointAcces depart, PointAcces arrivee) {
		if (depart == null || arrivee == null) {
			return false;
		}
		if (depart.equals(arrivee)) {
			return true;
		}
		Set<PointAcces> visites = new HashSet<>();
		Queue<PointAcces> file = new ArrayDeque<>();
		file.add(depart);
		visites.add(depart);

		while (!file.isEmpty()) {
			PointAcces courant = file.poll();
			for (Chemin c : cheminsJoueur) {
				PointAcces voisin = null;
				if (c.getPoint1().equals(courant)) {
					voisin = c.getPoint2();
				} else if (c.getPoint2().equals(courant)) {
					voisin = c.getPoint1();
				}
				if (voisin != null && !visites.contains(voisin)) {
					if (voisin.equals(arrivee)) {
						return true;
					}
					visites.add(voisin);
					file.add(voisin);
				}
			}
		}
		return false;
	}

	/**
	 * Calcule la longueur du plus long trajet continu d'un joueur (DFS backtracking).
	 */
	public static int calculerPlusLongTrajet(List<Chemin> cheminsJoueur) {
		if (cheminsJoueur == null || cheminsJoueur.isEmpty()) {
			return 0;
		}
		Map<PointAcces, List<Chemin>> adjacence = new HashMap<>();
		for (Chemin c : cheminsJoueur) {
			adjacence.computeIfAbsent(c.getPoint1(), k -> new ArrayList<>()).add(c);
			adjacence.computeIfAbsent(c.getPoint2(), k -> new ArrayList<>()).add(c);
		}
		int max = 0;
		Set<Chemin> utilises = new HashSet<>();
		for (PointAcces depart : adjacence.keySet()) {
			int longueur = dfsPlusLong(depart, adjacence, utilises);
			if (longueur > max) {
				max = longueur;
			}
		}
		return max;
	}

	private static int dfsPlusLong(PointAcces courant, Map<PointAcces, List<Chemin>> adjacence, Set<Chemin> utilises) {
		int meilleur = 0;
		List<Chemin> voisins = adjacence.get(courant);
		if (voisins == null) {
			return 0;
		}
		for (Chemin c : voisins) {
			if (!utilises.contains(c)) {
				utilises.add(c);
				PointAcces suivant = c.getPoint1().equals(courant) ? c.getPoint2() : c.getPoint1();
				int candidat = c.getNbBadges() + dfsPlusLong(suivant, adjacence, utilises);
				if (candidat > meilleur) {
					meilleur = candidat;
				}
				utilises.remove(c);
			}
		}
		return meilleur;
	}

	public List<Mission> genererMissionsCampus() {
		List<Mission> missions = new ArrayList<>();
		PointAcces me = getPointParCode("ME");
		PointAcces f = getPointParCode("F");
		PointAcces b = getPointParCode("B");
		PointAcces e = getPointParCode("E");
		PointAcces i = getPointParCode("I");
		PointAcces c = getPointParCode("C");
		PointAcces a = getPointParCode("A");
		PointAcces h = getPointParCode("H");
		PointAcces d = getPointParCode("D");
		PointAcces g = getPointParCode("G");

		missions.add(new Mission(me, d, "Quitter la Maison des Etudiants pour dejeuner au RU du batiment D.", 6));
		missions.add(new Mission(b, g, "Traverser tout le campus de l'amphi B jusqu'aux labos du batiment G.", 9));
		missions.add(new Mission(f, c, "Faire valider une convention de stage entre l'administration F et le labo C.", 7));
		missions.add(new Mission(f, g, "Relier les bureaux administratifs F au pole recherche G.", 11));
		missions.add(new Mission(me, h, "Rejoindre l'atelier mecanique H depuis la Maison des Etudiants.", 6));
		missions.add(new Mission(b, c, "Passer du cours magistral en B au laboratoire C.", 6));
		missions.add(new Mission(f, d, "Aller deposer un dossier en F puis courir au gymnase D.", 8));
		missions.add(new Mission(e, g, "Organiser un evenement etudiant de E jusqu'au batiment G.", 8));
		missions.add(new Mission(me, g, "Liaison directe entre la vie associative ME et la recherche G.", 9));
		missions.add(new Mission(b, d, "Sortir de l'amphi B pour rejoindre la pause cafe en D.", 6));
		missions.add(new Mission(f, i, "Recuperer son badge d'acces en F et rejoindre les salles TP reseau en I.", 5));
		missions.add(new Mission(me, a, "Rejoindre une soutenance de projet en A depuis la ME.", 5));
		missions.add(new Mission(b, a, "Enchainer un cours en amphi B avec un TD en salle A.", 4));
		missions.add(new Mission(f, h, "Inspection securite et maintenance entre F et H.", 6));
		missions.add(new Mission(c, g, "Transferer du materiel scientifique entre les poles C et G.", 5));
		missions.add(new Mission(e, d, "Preparer le tournoi sportif entre le foyer E et le gymnase D.", 5));
		missions.add(new Mission(i, g, "Deconnecter un serveur en I pour le reinstaller en G.", 6));
		missions.add(new Mission(me, b, "Rallier l'amphi B avant la fermeture des portes depuis la ME.", 4));
		missions.add(new Mission(f, a, "Convocation pedagogique reliant le batiment F au batiment A.", 6));
		missions.add(new Mission(e, h, "Intervention technique entre la vie etudiante E et l'atelier H.", 4));
		missions.add(new Mission(c, h, "Collaboration inter-departements entre C et H.", 4));
		missions.add(new Mission(a, g, "Accompagner un intervenant entreprise de A vers G.", 5));
		missions.add(new Mission(i, d, "Pause de midi rapide entre les salles info I et le RU D.", 4));
		missions.add(new Mission(me, i, "Reunion projet AP4B entre la ME et les salles informatiques I.", 4));
		missions.add(new Mission(b, f, "Ronde de surveillance entre l'amphi B et l'accueil F.", 4));
		missions.add(new Mission(e, c, "Passer du bureau des associations E au laboratoire C.", 4));
		missions.add(new Mission(h, d, "Nettoyage et logistique entre les batiments H et D.", 4));
		missions.add(new Mission(a, c, "Liaison courte entre les salles de cours A et le pole C.", 3));
		missions.add(new Mission(i, c, "Verifier le reseau entre les salles I et le batiment C.", 4));
		missions.add(new Mission(me, f, "Deposer les statuts d'une association de la ME vers F.", 4));

		return missions;
	}
}
