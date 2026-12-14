/**
 * 
 */
package com.utbm.AP4Bproj.model;

import java.util.List;

/**
 * 
 */
public class Joueur {
	List<Mission> cartesAChoisir;//c'est pas les cartes missions du joueur mais les cartes que le joueur doit choisir parmi eux pour les ajouter a ces cartes
	int id;
	public int getId() {
		return id;
	}
	protected void mettreCartesAChoisir(List<Mission> cartesAChoisir) {
		this.cartesAChoisir = cartesAChoisir;
	}
	public List<Mission> getCartesAChoisir(){
		return cartesAChoisir;
	}
	public void enleverCartesAchoisir() {
		cartesAChoisir.clear();
	}
	//TODO: implementer tout
	
}
