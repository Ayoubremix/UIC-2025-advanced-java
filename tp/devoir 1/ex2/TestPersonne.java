
import java.util.stream.Stream;

public class TestPersonne {

    final static Etudiant[] etudiants = new Etudiant[] {
        new Etudiant("Ali", 20, 1, "Licence"),
        new Etudiant("Sara", 22, 2, "Master"),
        new Etudiant("Omar", 19, 3, "Licence"),
        new Etudiant("Lina", 21, 4, "Master"),
        new Etudiant("Youssef", 23, 5, "Doctorat")
    };

    public Etudiant findByName(String name) {
        Etudiant found = null;
        Stream<Etudiant> studentStream = Stream.of(etudiants);
        found = studentStream.filter(e -> e.getNom().equals(name)).findFirst().orElse(null);
        return found;
    }

    public static void main(String[] args) {
        TestPersonne tp = new TestPersonne();
        Etudiant omar;
        Etudiant notFound;
        Etudiant oldest = etudiants[0];
        Stream<Etudiant> studentStream = Stream.of(etudiants);

        System.out.println("Liste des étudiants:");
        studentStream.forEach(e -> System.out.println("Nom: " + e.getNom() + ", Age: " + e.getAge() + ", Niveau: " + e.getNiveau()));

        for (Etudiant e : TestPersonne.etudiants) {
            if (e.getAge() > oldest.getAge()) {
                oldest = e;
            }
        }

        System.out.println("L'étudiant le plus âgé est: " + oldest.getNom() + ", Age: " + oldest.getAge() + ", Niveau: " + oldest.getNiveau());

        omar = tp.findByName("Omar");
        notFound = tp.findByName("NonExistent");

        if (omar != null) {
            System.out.println("Etudiant trouvé: " + omar.getNom() + ", Niveau: " + omar.getNiveau());
        } else {
            System.out.println("omar non trouvé");
        }
        if (notFound != null) {
            System.out.println("Etudiant trouvé: " + notFound.getNom() + ", Niveau: " + notFound.getNiveau());
        } else {
            System.out.println("Etudiant non trouvé");
        }
    }
}
