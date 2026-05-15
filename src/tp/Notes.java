package tp;
import java.util.*;
public class Notes {
	HashMap<String, Double> map = new HashMap<>();
	public void ajouter() {
		map.put("yassy", 17.3);
		map.put("zaki", 16.0);
		map.put("ouma", 17.5);
	}
	public void afficher() {
		System.out.println(map);
	}
	public void rechercher(String nom) {
		System.out.println(map.get(nom));
	}
	public void modifier(String nom, double note) {
		map.put(nom,note);
	}
	public void supprimer(String nom ) {
		map.remove(nom);
	}
	public void moyenne() {
		double sum = 0;
		for(double v : map.values()) {
			sum += v;
		}
		System.out.println("moyenne:"+ sum/map.size());
	}
	
}
