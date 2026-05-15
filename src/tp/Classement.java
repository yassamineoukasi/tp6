package tp;
import java.util.*;
public class Classement {
	TreeMap<Integer, String> map = new TreeMap<>();
	public void ajouter() {
		map.put(120, "yassmine");
		map.put( 90,"aicha");
		map.put(50, "hamou");
	}
	public void afficher() {
		System.out.println(map);
	}
	public void premierDernier() {
		System.out.println("premier:"+map.firstEntry()+ "dernier:"+ map.lastEntry());
	}
	public void filtre() {
		System.out.println(map.tailMap(100));
	}
}
