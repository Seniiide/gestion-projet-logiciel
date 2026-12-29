package model;

public class Tache {
    public enum Etat { A_FAIRE, EN_COURS, EN_REVUE, TERMINE, BLOQUEE }

    private int id;
    private String titre;
    private String description;
    private String dateEcheance;
    private Etat etat;
    private Utilisateur assignee;

    public Tache(int id, String titre, String description, String dateEcheance) {
        this.id = id;
        this.titre = titre;
        this.description = description;
        this.dateEcheance = dateEcheance;
        this.etat = Etat.A_FAIRE;
    }

    public int getId() { return id; }
    public String getTitre() { return titre; }
    public String getDateEcheance() { return dateEcheance; }
    public Etat getEtat() { return etat; }
    public void setEtat(Etat etat) { this.etat = etat; }
    public Utilisateur getAssignee() { return assignee; }
    public void setAssignee(Utilisateur assignee) { this.assignee = assignee; }

    // Classes du modèle : Bug, Notification, Projet
    public static class Bug {
        public enum EtatBug { OUVERT, EN_COURS, CORRIGE, FERME }
        private int id;
        private String description;
        private String priorite;
        private EtatBug etat = EtatBug.OUVERT;

        public Bug(int id, String description, String priorite) {
            this.id = id;
            this.description = description;
            this.priorite = priorite;
        }
        public void setEtat(EtatBug etat) { this.etat = etat; }
    }

    public static class Notification {
        private int id;
        private String message;
        private String destinataire;

        public Notification(int id, String message, String destinataire) {
            this.id = id;
            this.message = message;
            this.destinataire = destinataire;
        }
        public String getMessage() { return message; }
        public String getDestinataire() { return destinataire; }
    }

    public static class Projet {
        private int id;
        private String nom;
        private String description;

        public Projet(int id, String nom, String description) {
            this.id = id;
            this.nom = nom;
            this.description = description;
        }
    }
}
