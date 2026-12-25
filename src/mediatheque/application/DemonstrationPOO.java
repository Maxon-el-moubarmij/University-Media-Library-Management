package mediatheque.application;

import mediatheque.model.Document;
import mediatheque.model.Empruntable;
import mediatheque.model.Livre;
import mediatheque.model.Revue;
import mediatheque.service.Mediatheque;
import mediatheque.service.RegleEmprunt;

public class DemonstrationPOO {

    public void executer(Mediatheque.Statistiques statistiques) {
        System.out.println("\n-- Static members and catalogue totals --");
        System.out.println("Library: " + Mediatheque.getNomMediatheque());
        Document.afficherNombreDocuments();
        statistiques.afficherTout();

        System.out.println("\n-- Polymorphism and toString() --");
        Document[] exemples = {
            new Livre(901, "Demo Book", 2020, "Ada Lovelace", 120),
            new Revue(902, "Demo Journal", 2024, 7, "Monthly"),
            new Livre(901, "Same Code", 2021, "Alan Turing", 90)
        };
        for (Document document : exemples) {
            System.out.println(document);
        }
        exemples[0].afficherDetails();
        exemples[1].afficherDetails();

        System.out.println("\n-- equals() --");
        // Part VI - Two books share code 901. equals() is true although == is false.
        System.out.println("First equals third (same code 901)? " + exemples[0].equals(exemples[2]));
        System.out.println("First equals second?                " + exemples[0].equals(exemples[1]));
        System.out.println("First == third (same object)?       " + (exemples[0] == exemples[2]));

        System.out.println("\n-- Empruntable reference and inner class --");
        Empruntable objet = exemples[0];
        System.out.println("Can be borrowed? " + RegleEmprunt.peutEtreEmprunte(objet));
        objet.emprunter();
        System.out.println("After emprunter(), available? " + objet.estDisponible());
        objet.retourner();
        System.out.println("After retourner(), available? " + objet.estDisponible());
        Document.Historique historique = exemples[0].new Historique();
        historique.afficherHistorique();

        System.out.println("\n-- Object life cycle and Garbage Collector --");
        demontrerRamasseMiettes(exemples);
    }

    /*
     * Part IV - Object life cycle and garbage collection
     * The array holds the only references to the journal and the third book.
     * Setting these entries to null makes both objects unreachable. The garbage
     * collector can now reuse their memory. The first book is still accessible.
     * We can observe the empty entries, but we cannot tell when memory is freed.
     * Even System.gc() would only request collection.
     */
    private void demontrerRamasseMiettes(Document[] exemples) {
        exemples[1] = null;
        exemples[2] = null;
        System.out.println("Journal reference: " + exemples[1]);
        System.out.println("Third document reference: " + exemples[2]);
        System.out.println("First book still available in the array: " + exemples[0].getTitre());
    }
}
