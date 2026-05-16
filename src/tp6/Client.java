package tp6;
import java.util.LinkedList;

class Client {

    int numero;
    String nom;

    public Client(int numero, String nom) {

        this.numero = numero;
        this.nom = nom;
    }

    public String toString() {

        return numero + " " + nom;
    }
}

public class Test2 {

    public static void main(String[] args) {

        LinkedList<Client> file = new LinkedList<>();

        // ajouter clients
        file.add(new Client(1, "Ali"));
        file.add(new Client(2, "Sara"));
        file.add(new Client(3, "Yassine"));

        // afficher
        System.out.println(file);

        // servir premier client
        file.removeFirst();

        // ajouter fin de file
        file.addLast(new Client(4, "Meryem"));

        // afficher tête file
        System.out.println(file.getFirst());
    }
}