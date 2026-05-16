package tp6;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class Bibliotheque {

    public static void main(String[] args) {

        // ArrayList livres
        ArrayList<Livre> livres = new ArrayList<>();

        livres.add(new Livre("111", "Java",
                "Ahmed", 2020));

        livres.add(new Livre("222", "Python",
                "Sara", 2021));

        // HashSet catégories
        HashSet<String> categories = new HashSet<>();

        categories.add("Programmation");
        categories.add("Reseau");

        // HashMap emprunts
        HashMap<String, String> emprunts =
                new HashMap<>();

        emprunts.put("Ali", "Java");

        // rechercher livre
        for (Livre l : livres) {

            if (l.titre.equals("Java")) {

                System.out.println(l);
            }
        }

        // supprimer livre
        livres.remove(0);

        // afficher livres
        System.out.println(livres);

        // rapport final
        System.out.println(categories);
        System.out.println(emprunts);
    }
}