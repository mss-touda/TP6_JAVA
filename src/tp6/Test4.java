package tp6;

import java.util.HashMap;

public class Test4 {

    public static void main(String[] args) {

        HashMap<String, Double> notes = new HashMap<>();

        // ajouter
        notes.put("Ali", 14.5);
        notes.put("Sara", 17.0);
        notes.put("Yassine", 12.0);

        // afficher
        System.out.println(notes);

        // rechercher
        System.out.println(notes.get("Sara"));

        // modifier
        notes.put("Ali", 16.0);

        // supprimer
        notes.remove("Yassine");

        // moyenne
        double somme = 0;

        for (double n : notes.values()) {

            somme += n;
        }

        double moyenne = somme / notes.size();

        System.out.println(moyenne);
    }
}