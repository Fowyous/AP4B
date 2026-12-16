package com.utbm.AP4Bproj.reseau;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import com.utbm.AP4Bproj.model.Jeux;

/**
 * Gere l'emplacement du dossier de sauvegarde (Parametres), la sauvegarde et la reprise de Jeux.
 */
public class GestionnaireSauvegarde {
	private static final File FICHIER_CONFIG = new File(System.getProperty("user.home"), ".ap4b_utbm.properties");
	private File dossierSauvegarde;

	public GestionnaireSauvegarde() {
		this.dossierSauvegarde = chargerDossierDepuisConfig();
	}

	private File chargerDossierDepuisConfig() {
		Properties props = new Properties();
		if (FICHIER_CONFIG.exists()) {
			try (FileInputStream fis = new FileInputStream(FICHIER_CONFIG)) {
				props.load(fis);
				String chemin = props.getProperty("dossierSauvegarde");
				if (chemin != null && !chemin.trim().isEmpty()) {
					File dir = new File(chemin);
					if (!dir.exists()) {
						dir.mkdirs();
					}
					return dir;
				}
			} catch (IOException ignored) {
			}
		}
		File defaut = new File(System.getProperty("user.home"), "AP4B_Sauvegardes");
		if (!defaut.exists()) {
			defaut.mkdirs();
		}
		return defaut;
	}

	public File getDossierSauvegarde() {
		return dossierSauvegarde;
	}

	public void definirDossier(File nouveauDossier) {
		if (nouveauDossier == null) {
			return;
		}
		if (!nouveauDossier.exists()) {
			nouveauDossier.mkdirs();
		}
		this.dossierSauvegarde = nouveauDossier;
		Properties props = new Properties();
		props.setProperty("dossierSauvegarde", nouveauDossier.getAbsolutePath());
		try (FileOutputStream fos = new FileOutputStream(FICHIER_CONFIG)) {
			props.store(fos, "Configuration AP4B Les Aventuriers de l'UTBM");
		} catch (IOException ignored) {
		}
	}

	public File sauvegarderJeux(Jeux jeux, String nomPartie) throws IOException {
		if (!dossierSauvegarde.exists()) {
			dossierSauvegarde.mkdirs();
		}
		String nomPropre = nomPartie.replaceAll("[^a-zA-Z0-9_-]", "_");
		if (!nomPropre.endsWith(".sav")) {
			nomPropre += ".sav";
		}
		File cible = new File(dossierSauvegarde, nomPropre);
		try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(cible))) {
			oos.writeObject(jeux);
		}
		return cible;
	}

	public List<String> listerPartiesSauvegardees() {
		List<String> liste = new ArrayList<>();
		if (dossierSauvegarde != null && dossierSauvegarde.exists()) {
			File[] fichiers = dossierSauvegarde.listFiles();
			if (fichiers != null) {
				for (File f : fichiers) {
					if (f.isFile() && f.getName().endsWith(".sav")) {
						liste.add(f.getName());
					}
				}
			}
		}
		return liste;
	}

	public Jeux chargerJeux(String nomFichier) throws IOException, ClassNotFoundException {
		File cible = new File(dossierSauvegarde, nomFichier);
		try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(cible))) {
			return (Jeux) ois.readObject();
		}
	}
}
