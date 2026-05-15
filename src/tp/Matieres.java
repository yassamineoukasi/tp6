package tp;
import java.util.*;
public class Matieres {
		HashSet<String> set = new HashSet<>();
		public void ajouter() {
			set.add("math");
			set.add("svt");
			set.add("physi");
			set.add("eng");
		}
		public void afficher() {
			System.out.println(set);
		}
		public void trier() {
			TreeSet<String> tree = new TreeSet<>(set);
			System.out.println(tree);
		}
	}


