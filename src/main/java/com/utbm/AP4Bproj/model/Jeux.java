/**
 * 
 */
package com.utbm.AP4Bproj.model;
import java.util.ArrayList;
import java.util.Deque;
/**
 * 
 */
public class Jeux {
	ArrayList<Joueur> joueurs;
	int indexJoueur;//L'index du joueur qui est en train de jouer.
	Deque<Type>   cartesBadges;
	Deque<Mission> cartesMissions;
	boolean jeuxACommence;
	Plateau plateau;
	Jeux(){
		joueurs = new ArrayList<>();
		indexJoueur = 0;
		jeuxACommence = false;
		for (int i = 0; i < 30; i++) {
			cartesMissions.add(new Mission());//construction d'une carte mission a voir après la définition de son constructeur.
		}
		for (int i = 0; i< 14; i++) {
			cartesBadges.push(Type.DIRECTION);
		}
		for (Type typeBadge : Type.values()) {
			if (typeBadge != Type.DIRECTION) {
				cartesBadges.push(typeBadge);
			}
		}
	}
	/**
	 * Obtenir 3 cartes missions pour donner au joueur le choix parmi eux.
	 * On peut utiliser ces cartes(sans les copier) pour faire un coup
	 * piocherCarteMission.
	 * @return
	 */
	ArrayList<Mission> obtenirCartesAChoisir(Joueur joueur){
		ArrayList<Mission> toReturn = new ArrayList<>();
		for (int i = 0; i < 3; i++) {
			toReturn.add(cartesMissions.pop());
		}
		joueur.mettreCartesAChoisir(toReturn);
		return toReturn;
	}
	void prochainJoueur() {
		indexJoueur = (indexJoueur + 1) % joueurs.size();
	}
	public Joueur getJoueurEnCours() {
		return joueurs.get(indexJoueur);
	}
	/**
	 * verifie si le jeux a commencé ou on est encore en choix de cartes missions,
	 * distribution de cartes badges ou choix role
	 * @return
	 */
	public boolean Acommence() {
		return jeuxACommence;
	}
}
