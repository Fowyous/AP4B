package com.utbm.AP4Bproj.reseau;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.function.Consumer;

import com.utbm.AP4Bproj.model.Coup;
import com.utbm.AP4Bproj.model.Jeux;
import com.utbm.AP4Bproj.model.Joueur;
import com.utbm.AP4Bproj.model.Type;
import com.utbm.AP4Bproj.model.Regles.EnginDesRegles;

/**
 * Serveur multijoueur heberge par le joueur Admin.
 * Gere les connexions par Code Partie (000-000), un Thread par client et la synchronisation de Jeux.
 */
public class Serveur {
	private int port;
	private String codePartie;
	private Jeux jeux;
	private EnginDesRegles enginDesRegles;
	private ServerSocket serverSocket;
	private List<ObjectOutputStream> fluxSortants;
	private volatile boolean actif;
	private Consumer<Jeux> onEtatMisAJour;

	public Serveur(Joueur admin) throws IOException {
		this.codePartie = genererCodePartie();
		this.port = codeVersPort(this.codePartie);
		this.jeux = new Jeux(this.codePartie);
		this.jeux.ajouterJoueur(admin);
		this.enginDesRegles = new EnginDesRegles();
		this.fluxSortants = new ArrayList<>();
		demarrerReseau();
	}

	public Serveur(Jeux partieReprise) throws IOException {
		this.codePartie = genererCodePartie();
		this.port = codeVersPort(this.codePartie);
		this.jeux = partieReprise;
		this.jeux.setCodePartie(this.codePartie);
		this.enginDesRegles = new EnginDesRegles();
		this.fluxSortants = new ArrayList<>();
		demarrerReseau();
	}

	public static String genererCodePartie() {
		Random r = new Random();
		int p1 = 100 + r.nextInt(900);
		int p2 = 100 + r.nextInt(900);
		return p1 + "-" + p2;
	}

	public static int codeVersPort(String code) {
		String chiffres = code.replaceAll("[^0-9]", "");
		int val = 0;
		try {
			val = Integer.parseInt(chiffres);
		} catch (NumberFormatException ignored) {
		}
		return 10000 + (val % 50000);
	}

	private void demarrerReseau() throws IOException {
		this.serverSocket = new ServerSocket(port);
		this.actif = true;
		Thread threadAccept = new Thread(new Runnable() {
			@Override
			public void run() {
				while (actif) {
					try {
						Socket socket = serverSocket.accept();
						gererNouvelleConnexion(socket);
					} catch (IOException e) {
						if (actif) {
							e.printStackTrace();
						}
					}
				}
			}
		}, "Serveur-Accept-" + codePartie);
		threadAccept.setDaemon(true);
		threadAccept.start();
	}

	private void gererNouvelleConnexion(final Socket socket) {
		try {
			final ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
			out.flush();
			final ObjectInputStream in = new ObjectInputStream(socket.getInputStream());

			String codeRecu = (String) in.readObject();
			String nomClient = (String) in.readObject();
			Type roleClient = (Type) in.readObject();

			if (!this.codePartie.equals(codeRecu)) {
				out.writeObject("CODE_INVALIDE");
				out.flush();
				socket.close();
				return;
			}

			Joueur joueurClient;
			synchronized (jeux) {
				Joueur existant = null;
				for (Joueur j : jeux.getJoueurs()) {
					if (j.getRole() == roleClient && !j.isEstAdmin()) {
						existant = j;
						break;
					}
				}
				if (existant != null) {
					existant.setNom(nomClient);
					joueurClient = existant;
				} else {
					int nouvelId = jeux.getJoueurs().size() + 1;
					joueurClient = new Joueur(nouvelId, nomClient, roleClient, false);
					jeux.ajouterJoueur(joueurClient);
				}
			}

			synchronized (fluxSortants) {
				fluxSortants.add(out);
			}

			out.writeObject("OK");
			out.writeObject(joueurClient);
			out.flush();

			envoyerEtat(jeux);

			final Joueur joueurFinal = joueurClient;
			Thread threadClient = new Thread(new Runnable() {
				@Override
				public void run() {
					ecouterClient(joueurFinal, in, out, socket);
				}
			}, "Serveur-Client-" + joueurClient.getNom());
			threadClient.setDaemon(true);
			threadClient.start();

		} catch (Exception e) {
			try {
				socket.close();
			} catch (IOException ignored) {
			}
		}
	}

	private void ecouterClient(Joueur joueur, ObjectInputStream in, ObjectOutputStream out, Socket socket) {
		try {
			while (actif) {
				Object msg = in.readObject();
				if (msg instanceof Coup) {
					recevoirEtat((Coup) msg);
				} else if (msg instanceof Type) {
					synchronized (jeux) {
						joueur.setRole((Type) msg);
					}
					envoyerEtat(jeux);
				}
			}
		} catch (Exception e) {
			synchronized (fluxSortants) {
				fluxSortants.remove(out);
			}
			try {
				socket.close();
			} catch (IOException ignored) {
			}
		}
	}

	public synchronized boolean recevoirEtat(Coup coup) {
		boolean valide = enginDesRegles.traiterCoup(jeux, coup);
		if (valide) {
			envoyerEtat(jeux);
		}
		return valide;
	}

	public void envoyerEtat(Jeux jeuxCourant) {
		synchronized (fluxSortants) {
			List<ObjectOutputStream> morts = new ArrayList<>();
			for (ObjectOutputStream out : fluxSortants) {
				try {
					out.reset();
					out.writeObject(jeuxCourant);
					out.flush();
				} catch (IOException e) {
					morts.add(out);
				}
			}
			fluxSortants.removeAll(morts);
		}
		if (onEtatMisAJour != null) {
			onEtatMisAJour.accept(jeuxCourant);
		}
	}

	public void lancerLaPartieDepuisLobby() {
		envoyerEtat(jeux);
	}

	public void arreter() {
		actif = false;
		try {
			if (serverSocket != null && !serverSocket.isClosed()) {
				serverSocket.close();
			}
		} catch (IOException ignored) {
		}
	}

	public String getCodePartie() {
		return codePartie;
	}

	public Jeux getJeux() {
		return jeux;
	}

	public void setOnEtatMisAJour(Consumer<Jeux> onEtatMisAJour) {
		this.onEtatMisAJour = onEtatMisAJour;
	}
}
