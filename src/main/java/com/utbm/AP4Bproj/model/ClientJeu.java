package com.utbm.AP4Bproj.reseau;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.function.Consumer;

import com.utbm.AP4Bproj.model.Coup;
import com.utbm.AP4Bproj.model.Jeux;
import com.utbm.AP4Bproj.model.Joueur;
import com.utbm.AP4Bproj.model.Type;

/**
 * Client reseau se connectant au Serveur via le Code Partie (000-000).
 */
public class ClientJeu {
	private Socket socket;
	private ObjectOutputStream out;
	private ObjectInputStream in;
	private Joueur joueurLocal;
	private Jeux dernierEtatJeux;
	private Consumer<Jeux> onEtatMisAJour;
	private volatile boolean connecte;

	public ClientJeu(String hote, String codePartie, String nomJoueur, Type role) throws Exception {
		int port = Serveur.codeVersPort(codePartie);
		this.socket = new Socket(hote, port);
		this.out = new ObjectOutputStream(socket.getOutputStream());
		this.out.flush();
		this.in = new ObjectInputStream(socket.getInputStream());

		out.writeObject(codePartie);
		out.writeObject(nomJoueur);
		out.writeObject(role);
		out.flush();

		String statut = (String) in.readObject();
		if (!"OK".equals(statut)) {
			socket.close();
			throw new IOException("Code partie invalide !");
		}
		this.joueurLocal = (Joueur) in.readObject();
		this.connecte = true;

		Thread threadEcoute = new Thread(new Runnable() {
			@Override
			public void run() {
				ecouterServeur();
			}
		}, "Client-Ecoute-" + nomJoueur);
		threadEcoute.setDaemon(true);
		threadEcoute.start();
	}

	private void ecouterServeur() {
		try {
			while (connecte) {
				Object obj = in.readObject();
				if (obj instanceof Jeux) {
					dernierEtatJeux = (Jeux) obj;
					for (Joueur j : dernierEtatJeux.getJoueurs()) {
						if (j.equals(joueurLocal)) {
							joueurLocal = j;
							break;
						}
					}
					if (onEtatMisAJour != null) {
						onEtatMisAJour.accept(dernierEtatJeux);
					}
				}
			}
		} catch (Exception e) {
			connecte = false;
		}
	}

	public synchronized void envoyerCoup(Coup coup) throws IOException {
		if (connecte && out != null) {
			out.reset();
			out.writeObject(coup);
			out.flush();
		}
	}

	public void deconnecter() {
		connecte = false;
		try {
			if (socket != null && !socket.isClosed()) {
				socket.close();
			}
		} catch (IOException ignored) {
		}
	}

	public Joueur getJoueurLocal() {
		return joueurLocal;
	}

	public Jeux getDernierEtatJeux() {
		return dernierEtatJeux;
	}

	public void setOnEtatMisAJour(Consumer<Jeux> onEtatMisAJour) {
		this.onEtatMisAJour = onEtatMisAJour;
	}
}
