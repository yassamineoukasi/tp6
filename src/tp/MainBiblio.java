package tp;

public class MainBiblio {
	public static void main(String[] args) {

		Bibliotheque b = new Bibliotheque();

		Livre l1 = new Livre("111", "Java", "Oracle", 2020);
		Livre l2 = new Livre("222", "Python", "Guido", 2019);
		Livre l3 = new Livre("333", "C++", "Bjarne", 2018);

		b.ajouterLivre(l1);
		b.ajouterLivre(l2);
		b.ajouterLivre(l3);

		b.ajouterCategorie("Programmation");
		b.ajouterCategorie("Informatique");

		b.emprunterLivre("Ali", l1);
		b.emprunterLivre("Sara", l2);
		b.afficherLivres();
		b.rechercher("Java");
		b.supprimer("333");

		b.rapport();
	}
}


