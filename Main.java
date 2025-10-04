package com.example.tp;

public class Main {
    public static void main(String[] args) {
        System.out.println("===== Exercice 1 : Étudiants avec notes =====");
        Etudiant e1 = new Etudiant("El Idrissi", "Fatima");
        e1.ajouterNote(14);
        e1.ajouterNote(12);
        e1.ajouterNote(16);
        e1.afficherNotes();
        System.out.println(e1);

        System.out.println("\n===== Exercice 2 : Filière avec étudiants =====");
        Filiere info = new Filiere("Informatique");
        info.ajouterEtudiant(e1);
        info.ajouterEtudiant(new Etudiant("Bentaleb", "Omar"));
        info.ajouterEtudiant(new Etudiant("Amrani", "Salma"));
        info.ajouterEtudiant(new Etudiant("Lahlou", "Youssef"));
        info.ajouterEtudiant(new Etudiant("Roussafi", "Sara"));
        info.ajouterEtudiant(new Etudiant("Chouaib", "Yassine")); // pour tester agrandissement
        System.out.println(info);
        info.afficherEtudiants();

        System.out.println("\n===== Exercice 3 : Auteurs, Livres, Bibliothèques =====");
        Auteur hugo = new Auteur("Victor Hugo");
        Auteur orwell = new Auteur("George Orwell");
        Livre m1 = new Livre("Les Misérables", hugo);
        Livre ndp = new Livre("Notre-Dame de Paris", hugo);
        Livre l1984 = new Livre("1984", orwell);

        Bibliotheque centrale = new Bibliotheque("Centrale");
        centrale.ajouterLivre(m1);
        centrale.ajouterLivre(l1984);

        Bibliotheque quartier = new Bibliotheque("Quartier");
        quartier.ajouterLivre(m1);
        quartier.ajouterLivre(ndp);

        System.out.println(hugo);
        for (Livre l : hugo.getLivres()) {
            System.out.println("  • " + l);
        }

        System.out.println(centrale);
        for (Livre l : centrale.getCollection()) {
            System.out.println("  – " + l.getTitre() + " (id=" + l.getId() + ")");
        }
    }
}
