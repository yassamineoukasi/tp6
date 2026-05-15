package tp;
import java.util.*;
public class GestionEtudiants {
	ArrayList<Etudiant> liste = new ArrayList<>();
	public void ajouterEtudiant() {
		liste.add(new Etudiant(1, "yassamine", 16));
		liste.add(new Etudiant(1, "zakariae", 17));
		liste.add(new Etudiant(1, "ouissale", 18));
		liste.add(new Etudiant(1, "amir", 19));
		liste.add(new Etudiant(1, "anir", 19));
	}
	public void afficher() {
		for (Etudiant e : liste) {
				System.out.println(e);
			}
		}
	
	public void rechercher(String nom) {
		for (Etudiant e : liste) {
			if (e.nom.equalsIgnoreCase(nom)) {
				System.out.println(e);
			}
		}
	}
	public void supprimer(int id) {
		liste.removeIf(e -> e.id == id);
	}
	public void trier() {
		liste.sort(Comparator.comparingDouble(e -> e.moyenne));
	}
	public void meilleur() {
		Etudiant max = Collections.max(liste, Comparator.comparingDouble(e -> e.moyenne));
		System.out.println("meilleur:"+ max);
	}

}
