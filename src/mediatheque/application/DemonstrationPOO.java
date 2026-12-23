package mediatheque.application;

import java.lang.ref.WeakReference;

import mediatheque.model.Document;
import mediatheque.model.Empruntable;
import mediatheque.model.Livre;
import mediatheque.model.Revue;
import mediatheque.service.Mediatheque;
import mediatheque.service.RegleEmprunt;

public class DemonstrationPOO {

    public void executer() {
        System.out.println("\n-- Static members (no object needed) --");
        System.out.println("Library: " + Mediatheque.getNomMediatheque());
        Document.afficherNombreDocuments();
        new Mediatheque.Statistiques().afficherTout();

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
        demontrerRamasseMiettes();
    }

    /*
     * Q (Part IV) When the last strong reference to an object is removed, the program
     * can no longer reach it. The Garbage Collector frees the memory of unreachable
     * objects automatically. System.gc() is only a request: the JVM decides when.
     */
    private void demontrerRamasseMiettes() {
        Document garde = new Livre(903, "Kept Book", 2019, "Grace Hopper", 200);
        Document jete = new Revue(904, "Dropped Journal", 2018, 2, "Weekly");
        WeakReference<Document> temoinGarde = new WeakReference<>(garde);
        WeakReference<Document> temoinJete = new WeakReference<>(jete);
        jete = null;
        System.gc();
        System.out.println("Referenced object still in memory?   " + (temoinGarde.get() != null));
        System.out.println("Unreferenced object still in memory? " + (temoinJete.get() != null));
        System.out.println("Kept object is usable: " + garde);
    }
}
