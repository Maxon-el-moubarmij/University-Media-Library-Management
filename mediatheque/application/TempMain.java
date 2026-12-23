package mediatheque.application;

import mediatheque.model.*;
import mediatheque.service.Mediatheque;

public class TempMain {

    public static void main(String[] args) {

        // 1. Create a Document
        Document d1 = new Document(101, "Algorithmique", 2006, true );

        // 2. Create a Livre
        Livre l1 = new Livre(102, "Object Oriented Programming", 2000, true, "sidahmed", 350);

        // 3. Create a Revue
        Revue r1 = new Revue(103, "Computer Science Review", 2014, true, 12, "Monthly");

        // 4. Create an Adherent
        Adherent a1 = new Adherent(201, "robert", "Ahmed", "ahmed@gmail.com" );

        // 5. Create an Etudiant
        Etudiant e1 = new Etudiant(202, "Medjmadj", "Abderrahim","abdou@gmail.com", "242431774015","Computer Science", "Second Year");

        // 6. Create an Enseignant
        Enseignant ens1 = new Enseignant(203, "Mekahlia", "Fatma","mekahlia@gmail.com", "OOP", "Computer Science");

        // Display information
        System.out.println("===== DOCUMENT =====");
        d1.displayDocument();

        System.out.println("\n===== LIVRE =====");
        l1.displayLivre();

        System.out.println("\n===== REVUE =====");
        r1.displayRevue();

        System.out.println("\n===== ADHERENT =====");
        a1.displayAdherent();

        System.out.println("\n===== ETUDIANT =====");
        e1.displayEtudiant();

        System.out.println("\n===== ENSEIGNANT =====");
        ens1.displayEnseignant();

        // Part II: Test static members

System.out.println("\n===== STATIC MEMBERS =====");

// Display total number of documents
Document.afficherNombreDocuments();

// Display the library name
Mediatheque.afficherNomMediatheque();

// Display maximum borrowing duration
System.out.println("Duree maximale d'emprunt: "
        + Mediatheque.DUREE_MAX_EMPRUNT + " jours");
    }

    
}