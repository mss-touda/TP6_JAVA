package tp6;

import java.util.HashSet;
import java.util.TreeSet;

public class Teste3 {

    public static void main(String[] args) {

        HashSet<String> matieres = new HashSet<>();

        matieres.add("Java");
        matieres.add("Math");
        matieres.add("Reseau");
        matieres.add("Java");

        // afficher
        System.out.println(matieres);

        // TreeSet
        TreeSet<String> trie = new TreeSet<>(matieres);

        System.out.println(trie);
    }
}