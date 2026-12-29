package model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Tache {
    public String id;
    public String titre;
    public String description;
    public String type;
    public String priorite;
    public String etat;
    public String dateDebut;
    public String dateLimite;

    public Tache(String id, String titre, String description, String type, String priorite, String dateDebut, String dateLimite) {
        this.id = id;
        this.titre = titre;
        this.description = description;
        this.type = type;
        this.priorite = priorite;
        this.etat = "A_FAIRE";
        this.dateDebut = dateDebut;
        this.dateLimite = dateLimite;
    }

    public void changerEtat(String nouvelEtat) {
        this.etat = nouvelEtat;
    }

    public boolean estEnRetard() {
        if (etat.equals("TERMINE")) return false;
        LocalDate limite = LocalDate.parse(dateLimite);
        return LocalDate.now().isAfter(limite);
    }

    public long calculerDuree() {
        LocalDate debut = LocalDate.parse(dateDebut);
        LocalDate limite = LocalDate.parse(dateLimite);
        return ChronoUnit.DAYS.between(debut, limite);
    }

    // --- Autres classes du diagramme ---

    public static class Projet {
        public int id;
        public String titre;
        public String description;
        public LocalDate dateDebut;
        public LocalDate dateLimite;
        public String etat;
        public java.util.List<Tache> taches = new java.util.ArrayList<>();

        public Projet(int id, String titre, String description, LocalDate dateDebut, LocalDate dateLimite) {
            this.id = id;
            this.titre = titre;
            this.description = description;
            this.dateDebut = dateDebut;
            this.dateLimite = dateLimite;
            this.etat = "EN_COURS";
        }

        public void ajouterTache(Tache t) {
            taches.add(t);
        }

        public int calculerAvancement() {
            if (taches.isEmpty()) return 0;
            long terminees = taches.stream().filter(t -> t.etat.equals("TERMINE")).count();
            return (int) (terminees * 100 / taches.size());
        }

        public boolean estEnRetard() {
            return LocalDate.now().isAfter(dateLimite) && !etat.equals("TERMINE");
        }
    }

    public static class Bug {
        public int id;
        public String type;
        public String description;
        public String priorite;
        public String etat;
        public LocalDate dateSignalement;

        public Bug(int id, String type, String description, String priorite) {
            this.id = id;
            this.type = type;
            this.description = description;
            this.priorite = priorite;
            this.etat = "OUVERT";
            this.dateSignalement = LocalDate.now();
        }

        public void changerEtat(String nouvelEtat) {
            this.etat = nouvelEtat;
        }
    }

    public static class Livrable {
        public int id;
        public String nom;
        public LocalDate dateRemise;
        public String etat;

        public Livrable(int id, String nom, LocalDate dateRemise) {
            this.id = id;
            this.nom = nom;
            this.dateRemise = dateRemise;
            this.etat = "EN_ATTENTE";
        }

        public void valider() {
            this.etat = "VALIDE";
        }

        public void rejeter() {
            this.etat = "REJETE";
        }
    }

    public static class Notification {
        public int id;
        public String message;
        public LocalDate dateEnvoi;
        public boolean estLue;

        public Notification(int id, String message) {
            this.id = id;
            this.message = message;
            this.dateEnvoi = LocalDate.now();
            this.estLue = false;
        }

        public void envoyer() {
            System.out.println("[Notification] " + message);
        }

        public void marquerCommeLue() {
            this.estLue = true;
        }
    }
}
