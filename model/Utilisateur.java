package model;

public class Utilisateur {
    protected int id;
    protected String nom;
    protected String email;
    protected String role;

    public Utilisateur(int id, String nom, String email, String role) {
        this.id = id;
        this.nom = nom;
        this.email = email;
        this.role = role;
    }

    public String getNom() { return nom; }
    public String getEmail() { return email; }
    public String getRole() { return role; }

    // Généralisation : ChefDeProjet hérite de Developpeur
    public static class Developpeur extends Utilisateur {
        public Developpeur(int id, String nom, String email) {
            super(id, nom, email, "Developpeur");
        }
    }

    public static class Testeur extends Utilisateur {
        public Testeur(int id, String nom, String email) {
            super(id, nom, email, "Testeur");
        }
    }

    public static class ChefDeProjet extends Developpeur {
        public ChefDeProjet(int id, String nom, String email) {
            super(id, nom, email);
            this.role = "ChefDeProjet";
        }
    }

    public static class Administrateur extends Utilisateur {
        public Administrateur(int id, String nom, String email) {
            super(id, nom, email, "Administrateur");
        }
    }
}
