package tp;
import java.util.*;

public class Bibliotheque {
	ArrayList<Livre> livres = new ArrayList<>();
	HashSet<String> categories = new HashSet<>();
	HashMap<String, Livre> emprunts = new HashMap<>();
	
	public void ajouterLivre (Livre l){
		livres.add(l);
	}
	public void ajouterCategorie(String cat) {
		categories.add(cat);
	}
	
	public void emprunterLivre(String etudiant , Livre l) {
		emprunts.put(etudiant, l);
	}
	public void rechercher(String titre) {
		for (Livre l : livres) {
			if (l.titre.equalsIgnoreCase(titre)) {
				System.out.println("trouve:" +l);
				return;
			}
		}
		System.out.println("non trouve");
	}
	public void supprimer(String isbn) {
		livres.removeIf(l -> l.isbn.equals(isbn));
	}
	public void afficherLivres() {
		for (Livre l : livres) {
			System.out.println(l);
		}
	}
	public void rapport() {
		System.out.println("rapport");
		System.out.println("livres disponibles");
		afficherLivres();
		System.out.println("\n categories:");
		System.out.println(categories);
		System.out.println("\n emprunts:");
		for(String etu : emprunts.keySet()) {
			System.out.println(etu + "->" + emprunts.get(etu));
		}		
	}
}
