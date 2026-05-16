package tp6;

import java.util.TreeMap;

public class Test5 {

    public static void main(String[] args) {

        TreeMap<Integer, String> etudiants = new TreeMap<>();

        etudiants.put(101, "Ali");
        etudiants.put(95, "Sara");
        etudiants.put(120, "Yassine");
        etudiants.put(110, "Meryem");

        // afficher
        System.out.println(etudiants);

        // premier
        System.out.println(etudiants.firstEntry());

        // dernier
        System.out.println(etudiants.lastEntry());

        // supérieur à 100
        System.out.println(etudiants.tailMap(101));
    }
}