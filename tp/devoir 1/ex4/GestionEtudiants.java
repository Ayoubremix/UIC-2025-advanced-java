
import java.util.*;
import java.io.*;

import Etudiant;

public class GestionEtudiants {

	private static String cheminFichier = "data/etudiants.txt";
	private static List<Etudiant> listeEtudiants = new ArrayList<>();
	private static final Scanner scanner = new Scanner(System.in);

	private static void afficherEtudiants() {
		System.out.println("Liste de tous les étudiants:");
		for (Etudiant e : listeEtudiants) {
			System.out.println(e.toString());
		}
		System.out.println();
	}

	private static void afficherEtudiantsTries() {
		System.out.println("Liste de tous les étudiants triés:");
		listeEtudiants.stream()
			.sorted((e1, e2) -> e1.getNom().compareTo(e2.getNom()))
			.forEach(e -> System.out.println(e.toString()));
		System.out.println();
	}

	private static void afficherEtudiantsPlus20() {
		System.out.println("Liste des étudiants de plus de 20 ans:");
		for (Etudiant e : listeEtudiants) {
			if (e.getAge() > 20) {
				System.out.println(e.toString());
			}
		}
		System.out.println();
	}

	private static void ajouterEtudiant() {
		System.out.print("Nom de l'étudiant: ");
		String nom = scanner.nextLine();
		System.out.print("Âge de l'étudiant: ");
		int age;
		try {
			age = Integer.parseInt(scanner.nextLine());
		} catch (NumberFormatException e) {
			System.out.println("Âge invalide. Opération annulée.");
			return;
		}
		System.out.print("Niveau de l'étudiant: ");
		String niveau = scanner.nextLine();
		int nouvelId = listeEtudiants.stream()
			.mapToInt(Etudiant::getId)
			.max()
			.orElse(0) + 1;
		Etudiant nouvelEtudiant = new Etudiant(nom, age, nouvelId, niveau);
		listeEtudiants.add(nouvelEtudiant);
		System.out.println("Étudiant ajouté: " + nouvelEtudiant.toString());
	}

	private static void supprimerEtudiant() {
		afficherEtudiants();
		System.out.print("ID de l'étudiant à supprimer: ");
		String saisie = scanner.nextLine();
		try {
			int id = Integer.parseInt(saisie);
			Etudiant aSupprimer = null;
			for (Etudiant e : listeEtudiants) {
				if (e.getId() == id) {
					aSupprimer = e;
					break;
				}
			}
			if (aSupprimer != null) {
				listeEtudiants.remove(aSupprimer);
				System.out.println("Étudiant supprimé.");
			} else {
				System.out.println("Aucun étudiant trouvé avec cet ID.");
			}
		} catch (NumberFormatException e) {
			System.out.println("Numéro invalide.");
		}
	}

	private static String formatsDisponibles() {
		return "(txt, json, csv)";
	}

	private static void enregistrerFichier() {
		System.out.print("Format " + formatsDisponibles() + ": ");
		String format = scanner.nextLine().trim().toLowerCase();

		System.out.print("Nom du fichier (" + cheminFichier + "): ");
		String nomFichier = scanner.nextLine();
		if (nomFichier.isEmpty()) {
			nomFichier = cheminFichier;
		}

		try (PrintWriter writer = new PrintWriter(nomFichier)) {
			if (format.equals("txt")) {
				for (Etudiant e : listeEtudiants) {
					writer.println(e.getId() + "," + e.getNom() + "," + e.getAge() + "," + e.getNiveau());
				}
			} else if (format.equals("csv")) {
				writer.println("id,nom,age,niveau");
				for (Etudiant e : listeEtudiants) {
					writer.println(e.getId() + "," + e.getNom() + "," + e.getAge() + "," + e.getNiveau());
				}
			} else if (format.equals("json")) {
				writer.println("[");
				for (int i = 0; i < listeEtudiants.size(); i++) {
					Etudiant e = listeEtudiants.get(i);
					writer.print("  {\"id\": " + e.getId() + ", \"nom\": \"" + e.getNom() + "\", \"age\": " + e.getAge() + ", \"niveau\": \"" + e.getNiveau() + "\"}");
					if (i < listeEtudiants.size() - 1) writer.println(",");
					else writer.println();
				}
				writer.println("]");
			} else {
				System.out.println("Format inconnu. Utilisez txt, csv ou json.");
				return;
			}
			System.out.println("Fichier enregistré.");
		} catch (IOException e) {
			System.out.println("Erreur lors de l'enregistrement.");
		}
	}

	private static void chargerFichier(String[] args) {
		System.out.println("Gestion des étudiants");
		System.out.println("---------------------");
		System.out.println("Chargement des étudiants depuis: " + cheminFichier);

		if (args.length == 1) {
			cheminFichier = args[0];
		}

		listeEtudiants.clear();
		try (BufferedReader reader = new BufferedReader(new FileReader(cheminFichier))) {
			String ligne;
			while ((ligne = reader.readLine()) != null) {
				String[] parties = ligne.split(",");
				if (parties.length >= 4) {
					int id = Integer.parseInt(parties[0]);
					String nom = parties[1];
					int age = Integer.parseInt(parties[2]);
					String niveau = parties[3];
					listeEtudiants.add(new Etudiant(nom, age, id, niveau));
				}
			}
		} catch (IOException e) {
			System.out.println("Erreur lors de la lecture du fichier. Liste vide.");
		}
	}

	private static void afficherMenu() {
		System.out.println("1. Afficher tous les étudiants");
		System.out.println("2. Afficher tous les étudiants (triés alphabétiquement)");
		System.out.println("3. Afficher les étudiants de plus de 20 ans");
		System.out.println("4. Ajouter un étudiant");
		System.out.println("5. Supprimer un étudiant");
		System.out.println("6. Enregistrer le fichier");
		System.out.println("7. Quitter");
		System.out.print("Votre choix: ");
	}

	public static void main(String[] args) {
		chargerFichier(args);
		while (true) {
			afficherMenu();
			String choix = scanner.nextLine();
			switch (choix) {
				case "1":
					afficherEtudiants();
					break;
				case "2":
					afficherEtudiantsTries();
					break;
				case "3":
					afficherEtudiantsPlus20();
					break;
				case "4":
					ajouterEtudiant();
					break;
				case "5":
					supprimerEtudiant();
					break;
				case "6":
					enregistrerFichier();
					break;
				case "7":
					System.out.println("Au revoir !");
					return;
				default:
					System.out.println("Choix invalide.");
			}
		}
	}
}
