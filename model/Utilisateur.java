package model;

public class Utilisateur {
    public int id;
    public String nom;
    public String prenom;
    public String mail;
    public String numero;
    public String motDePasse;

    public Utilisateur(int id, String nom, String prenom, String mail, String numero, String motDePasse) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.mail = mail;
        this.numero = numero;
        this.motDePasse = motDePasse;
    }

    public boolean seConnecter(String email, String password) {
        return this.mail.equals(email) && this.motDePasse.equals(password);
    }

    public void seDeconnecter() {
        System.out.println(nom + " " + prenom + " s'est déconnecté.");
    }

    public static class Administrateur extends Utilisateur {
        public Administrateur(int id, String nom, String prenom, String mail, String numero, String motDePasse) {
            super(id, nom, prenom, mail, numero, motDePasse);
        }
        public void gererUtilisateurs() {
            System.out.println("Gestion des utilisateurs par " + nom);
        }
    }

    public static class Developpeur extends Utilisateur {
        public String specialite;

        public Developpeur(int id, String nom, String prenom, String mail, String numero, String motDePasse, String specialite) {
            super(id, nom, prenom, mail, numero, motDePasse);
            this.specialite = specialite;
        }

        public void mettreAJourTache(Tache t) {
            System.out.println("Tâche " + t.titre + " mise à jour par " + nom);
        }
    }

    public static class Testeur extends Utilisateur {
        public Testeur(int id, String nom, String prenom, String mail, String numero, String motDePasse) {
            super(id, nom, prenom, mail, numero, motDePasse);
        }

        public void testerUneTache(Tache t) {
            System.out.println("Test de la tâche : " + t.titre);
        }

        public void signalerUnBug(Tache.Bug b) {
            System.out.println("Bug signalé : " + b.description);
        }
    }

    public static class ChefDeProjet extends Developpeur {
        public ChefDeProjet(int id, String nom, String prenom, String mail, String numero, String motDePasse, String specialite) {
            super(id, nom, prenom, mail, numero, motDePasse, specialite);
        }

        public void creerTache(Tache t) {
            System.out.println("Tâche créée : " + t.titre);
        }

        public void assignerTache(Tache t, Developpeur d) {
            System.out.println("Tâche " + t.titre + " assignée à " + d.nom);
        }

        public void validerLivrable(Tache.Livrable l) {
            l.valider();
        }

        public void consulterRapports() {
            System.out.println("Consultation des rapports par le chef de projet " + nom);
        }
    }
}
