package mediatheque.application;

import java.util.ArrayList;
import java.util.Scanner;

import mediatheque.model.Document;
import mediatheque.model.Enseignant;
import mediatheque.model.Etudiant;
import mediatheque.model.Livre;
import mediatheque.model.Revue;
import mediatheque.service.Mediatheque;
import mediatheque.service.RegleEmprunt;
import mediatheque.service.ResultatEmprunt;
import mediatheque.util.ActionDocument;
import mediatheque.util.Saisie;
import mediatheque.util.Validation;

/*
 * Part I - GestionMediatheque starts in mediatheque.application. The model
 * package defines documents, members and loans. The service package manages
 * the catalogue and rules. The util package handles input and validation.
 */
public class ApplicationMediatheque {

    private static final String LIGNE = "============================================================";

    private final Mediatheque mediatheque = new Mediatheque();
    private final Saisie saisie;

    public ApplicationMediatheque(Saisie saisie) {
        this.saisie = saisie;
    }

    public static void main(String[] args) {
        afficherAccueil();
        System.out.println("Contents at startup:");
        // Part VIII - This static nested class can be used before the application
        // constructs the Mediatheque held in its instance field.
        new Mediatheque.Statistiques().afficherTout();
        Scanner scanner = new Scanner(System.in);
        ApplicationMediatheque app = new ApplicationMediatheque(new Saisie(scanner));
        app.demarrer();
        scanner.close();
    }

    public void demarrer() {
        boolean continuer = true;
        while (continuer) {
            afficherMenu();
            if (!saisie.aUneLigne()) {
                System.out.println("\nInput closed.");
                continuer = false;
            } else {
                String choix = saisie.ligne("Your choice: ");
                if (choix == null) {
                    System.out.println("Operation cancelled.");
                } else {
                    continuer = traiter(choix);
                }
            }
        }
        System.out.println("Goodbye.");
    }

    // Part V - Options 1 to 10 follow the assignment order. The remaining
    // options expose member details, histories, removal, examples and help.
    private boolean traiter(String choix) {
        System.out.println();
        switch (choix) {
            case "1": ajouterLivre(); break;
            case "2": ajouterRevue(); break;
            case "3": ajouterEtudiant(); break;
            case "4": ajouterEnseignant(); break;
            case "5": afficherDocuments(); break;
            case "6": rechercher(); break;
            case "7": emprunter(); break;
            case "8": retourner(); break;
            case "9": afficherStatistiques(); break;
            case "10": return false;
            case "11": mediatheque.afficherAdherents(); break;
            case "12": afficherHistoriqueGeneral(); break;
            case "13": afficherHistoriqueDocument(); break;
            case "14": supprimer(); break;
            case "15": new DemonstrationPOO().executer(mediatheque.statistiques()); break;
            case "16": afficherAide(); break;
            default: System.out.println("Unknown choice. Enter a number from 1 to 16.");
        }
        return true;
    }

    private static void afficherAccueil() {
        System.out.println(LIGNE);
        System.out.println("   " + Mediatheque.getNomMediatheque().toUpperCase());
        System.out.println(LIGNE);
        System.out.println("Data is kept for this session only. You can:");
        System.out.println("  - register books, journals, students and teachers");
        System.out.println("  - display and search documents");
        System.out.println("  - lend and take back documents");
        System.out.println("  - show statistics and operation history");
        System.out.println("Type 16 for help. Type * inside a form to cancel it.");
    }

    private void afficherMenu() {
        System.out.println("\n------------------------- MENU -----------------------------");
        System.out.println("  1. Add a book               9. Display statistics");
        System.out.println("  2. Add a journal           10. Exit");
        System.out.println("  3. Add a student           11. Display members");
        System.out.println("  4. Add a teacher           12. Operation history");
        System.out.println("  5. Display all documents   13. History of a document");
        System.out.println("  6. Search for a document   14. Remove a document");
        System.out.println("  7. Borrow a document       15. OOP demonstration");
        System.out.println("  8. Return a document       16. Help");
        System.out.println("------------------------------------------------------------");
    }

    private void afficherAide() {
        System.out.println("HELP");
        System.out.println(LIGNE);
        System.out.println("Type the number of an option, then press Enter.");
        System.out.println("Type * at any question to cancel and return to the menu.");
        System.out.println();
        System.out.println("Getting started: add a document (1 or 2), add a member");
        System.out.println("(3 or 4), then borrow (7) using the code and the member ID.");
        System.out.println();
        System.out.println("Rules:");
        System.out.println("  - document codes and member IDs are unique positive numbers");
        System.out.println("  - one email address per member");
        System.out.println("  - publication year from " + Validation.ANNEE_MIN + " to " + Validation.ANNEE_MAX);
        System.out.println("  - loan period: " + RegleEmprunt.DUREE_MAX_EMPRUNT + " days");
        System.out.println("  - maximum loans per member: " + RegleEmprunt.NB_MAX_EMPRUNTS);
        System.out.println("  - a borrowed document cannot be removed");
        System.out.println();
        System.out.println("6  searches by code, by title word, or by title and year.");
        System.out.println("15 shows static members, polymorphism, equals(), inner");
        System.out.println("   classes and the Garbage Collector on temporary objects.");
    }

    private int nouveauCode() {
        while (true) {
            int code = saisie.entierPositif("Code: ", "Code");
            if (code == Saisie.CODE_ANNULE) {
                return Saisie.CODE_ANNULE;
            }
            if (!mediatheque.documentExiste(code)) {
                return code;
            }
            System.out.println("  ! This code is already used.");
        }
    }

    private void ajouterLivre() {
        int code = nouveauCode();
        if (code == Saisie.CODE_ANNULE) {
            System.out.println("Operation cancelled.");
            return;
        }
        String titre = saisie.texte("Title: ", "Title");
        if (titre == null) {
            System.out.println("Operation cancelled.");
            return;
        }
        int annee = saisie.annee("Publication year: ");
        if (annee == Saisie.CODE_ANNULE) {
            System.out.println("Operation cancelled.");
            return;
        }
        String auteur = saisie.nom("Author: ", "Author");
        if (auteur == null) {
            System.out.println("Operation cancelled.");
            return;
        }
        int pages = saisie.entierPositif("Number of pages: ", "Number of pages");
        if (pages == Saisie.CODE_ANNULE) {
            System.out.println("Operation cancelled.");
            return;
        }
        mediatheque.ajouterDocument(new Livre(code, titre, annee, auteur, pages));
        System.out.println("Book added.");
    }

    private void ajouterRevue() {
        int code = nouveauCode();
        if (code == Saisie.CODE_ANNULE) {
            System.out.println("Operation cancelled.");
            return;
        }
        String titre = saisie.texte("Title: ", "Title");
        if (titre == null) {
            System.out.println("Operation cancelled.");
            return;
        }
        int annee = saisie.annee("Publication year: ");
        if (annee == Saisie.CODE_ANNULE) {
            System.out.println("Operation cancelled.");
            return;
        }
        int numero = saisie.entierPositif("Issue number: ", "Issue number");
        if (numero == Saisie.CODE_ANNULE) {
            System.out.println("Operation cancelled.");
            return;
        }
        String periodicite = saisie.texte("Frequency (weekly, monthly...): ", "Frequency");
        if (periodicite == null) {
            System.out.println("Operation cancelled.");
            return;
        }
        mediatheque.ajouterDocument(new Revue(code, titre, annee, numero, periodicite));
        System.out.println("Journal added.");
    }

    private int nouvelId() {
        while (true) {
            int id = saisie.entierPositif("Member ID: ", "ID");
            if (id == Saisie.CODE_ANNULE) {
                return Saisie.CODE_ANNULE;
            }
            if (mediatheque.rechercherAdherent(id) == null) {
                return id;
            }
            System.out.println("  ! This ID is already used.");
        }
    }

    private String nouvelEmail() {
        while (true) {
            String email = saisie.email("Email: ");
            if (email == null) {
                return null;
            }
            if (!mediatheque.emailUtilise(email)) {
                return email;
            }
            System.out.println("  ! This email is already used.");
        }
    }

    private void ajouterEtudiant() {
        int id = nouvelId();
        if (id == Saisie.CODE_ANNULE) {
            System.out.println("Operation cancelled.");
            return;
        }
        String nom = saisie.nom("Last name: ", "Last name");
        if (nom == null) {
            System.out.println("Operation cancelled.");
            return;
        }
        String prenom = saisie.nom("First name: ", "First name");
        if (prenom == null) {
            System.out.println("Operation cancelled.");
            return;
        }
        String email = nouvelEmail();
        if (email == null) {
            System.out.println("Operation cancelled.");
            return;
        }
        String filiere = saisie.texte("Field of study: ", "Field of study");
        if (filiere == null) {
            System.out.println("Operation cancelled.");
            return;
        }
        mediatheque.ajouterAdherent(new Etudiant(id, nom, prenom, email, filiere));
        System.out.println("Student registered.");
    }

    private void ajouterEnseignant() {
        int id = nouvelId();
        if (id == Saisie.CODE_ANNULE) {
            System.out.println("Operation cancelled.");
            return;
        }
        String nom = saisie.nom("Last name: ", "Last name");
        if (nom == null) {
            System.out.println("Operation cancelled.");
            return;
        }
        String prenom = saisie.nom("First name: ", "First name");
        if (prenom == null) {
            System.out.println("Operation cancelled.");
            return;
        }
        String email = nouvelEmail();
        if (email == null) {
            System.out.println("Operation cancelled.");
            return;
        }
        String departement = saisie.texte("Department: ", "Department");
        if (departement == null) {
            System.out.println("Operation cancelled.");
            return;
        }
        mediatheque.ajouterAdherent(new Enseignant(id, nom, prenom, email, departement));
        System.out.println("Teacher registered.");
    }

    /*
     * Q (Part VIII) An anonymous inner class has no name and is declared and
     * instantiated in one expression, for a one-off implementation. A regular inner
     * class has a name, can have constructors and can be reused.
     */
    private void afficherDocuments() {
        ActionDocument action = new ActionDocument() {
            @Override
            public void executer() {
                System.out.println("The documents are being viewed.");
            }
        };
        action.executer();
        mediatheque.afficherTousLesDocuments();
    }

    private void rechercher() {
        System.out.println("  1. By code   2. By title   3. By title and year");
        int mode = saisie.entierPositif("Search mode: ", "Search mode");
        while (mode != Saisie.CODE_ANNULE && mode > 3) {
            System.out.println("  ! Enter 1, 2 or 3.");
            mode = saisie.entierPositif("Search mode: ", "Search mode");
        }
        if (mode == Saisie.CODE_ANNULE) {
            System.out.println("Operation cancelled.");
            return;
        }
        if (mode == 1) {
            int code = saisie.entierPositif("Code: ", "Code");
            if (code == Saisie.CODE_ANNULE) {
                System.out.println("Operation cancelled.");
                return;
            }
            afficherResultat(mediatheque.rechercherDocument(code));
        } else if (mode == 2) {
            String mot = saisie.texte("Title or word: ", "Title");
            if (mot == null) {
                System.out.println("Operation cancelled.");
                return;
            }
            afficherResultats(mediatheque.rechercherParMotCle(mot));
        } else {
            String titre = saisie.texte("Exact title: ", "Title");
            if (titre == null) {
                System.out.println("Operation cancelled.");
                return;
            }
            int annee = saisie.annee("Publication year: ");
            if (annee == Saisie.CODE_ANNULE) {
                System.out.println("Operation cancelled.");
                return;
            }
            afficherResultats(mediatheque.rechercherTous(titre, annee));
        }
    }

    private void afficherResultats(ArrayList<Document> resultats) {
        if (resultats.isEmpty()) {
            System.out.println("No document found.");
        }
        for (int i = 0; i < resultats.size(); i++) {
            resultats.get(i).afficherDetails();
        }
    }

    private void afficherResultat(Document document) {
        if (document == null) {
            System.out.println("No document found.");
        } else {
            document.afficherDetails();
        }
    }

    private void emprunter() {
        int code = saisie.entierPositif("Document code: ", "Code");
        if (code == Saisie.CODE_ANNULE) {
            System.out.println("Operation cancelled.");
            return;
        }
        if (!mediatheque.documentExiste(code)) {
            System.out.println(ResultatEmprunt.DOCUMENT_INTROUVABLE.getMessage());
            return;
        }
        if (!mediatheque.verifierDisponibilite(code)) {
            System.out.println(ResultatEmprunt.INDISPONIBLE.getMessage());
            return;
        }
        int id = saisie.entierPositif("Member ID: ", "ID");
        if (id == Saisie.CODE_ANNULE) {
            System.out.println("Operation cancelled.");
            return;
        }
        ResultatEmprunt resultat = mediatheque.emprunterDocument(code, id);
        System.out.println(resultat.getMessage());
        if (resultat == ResultatEmprunt.OK) {
            System.out.println("Maximum loan duration: " + RegleEmprunt.DUREE_MAX_EMPRUNT + " days.");
        }
    }

    private void retourner() {
        int code = saisie.entierPositif("Document code: ", "Code");
        if (code == Saisie.CODE_ANNULE) {
            System.out.println("Operation cancelled.");
            return;
        }
        System.out.println(mediatheque.retournerDocument(code).getMessage());
    }

    private void afficherStatistiques() {
        System.out.println("Statistics of " + Mediatheque.getNomMediatheque());
        mediatheque.statistiques().afficherTout();
        Document.afficherNombreDocuments();
    }

    private void afficherHistoriqueGeneral() {
        ArrayList<String> hist = mediatheque.getHistorique();
        if (hist.isEmpty()) {
            System.out.println("No operations yet.");
        }
        for (int i = 0; i < hist.size(); i++) {
            System.out.println("  " + hist.get(i));
        }
    }

    private void afficherHistoriqueDocument() {
        int code = saisie.entierPositif("Document code: ", "Code");
        if (code == Saisie.CODE_ANNULE) {
            System.out.println("Operation cancelled.");
            return;
        }
        Document document = mediatheque.rechercherDocument(code);
        if (document == null) {
            System.out.println("No document found.");
            return;
        }
        Document.Historique historique = document.new Historique();
        historique.afficherHistorique();
    }

    private void supprimer() {
        int code = saisie.entierPositif("Document code: ", "Code");
        if (code == Saisie.CODE_ANNULE) {
            System.out.println("Operation cancelled.");
            return;
        }
        if (!mediatheque.documentExiste(code)) {
            System.out.println("No document found.");
        } else if (mediatheque.supprimerDocument(code)) {
            System.out.println("Document removed.");
        } else {
            System.out.println("This document is borrowed; return it first.");
        }
    }
}
