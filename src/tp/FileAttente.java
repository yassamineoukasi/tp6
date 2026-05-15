package tp;
import java.util.*;
public class FileAttente {
	LinkedList<Client> file = new LinkedList<>();
	public void ajouter () {
		file.add(new Client(1, "nadia"));
		file.add(new Client(2, "oumayma"));
		file.add( new Client(3, "oussama"));
	}
	public void afficher() {
		for (Client c : file) {
			System.out.print(c);
		}
	}
	public void servir() {
		System.out.println("servi:"+ file.removeFirst());
	}
	public void ajouterClient(Client c) {
		file.addLast(c);
	}
	public void tete() {
		System.out.println("tete:" + file.getFirst());
	}

}
