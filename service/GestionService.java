package service;

import model.Tache;
import model.Utilisateur;

public class GestionService {

    // Service de gestion des tâches
    public static class TacheService {
        public void assignerTache(Tache tache, Utilisateur dev) {
            tache.setAssignee(dev);
        }

        public void changerEtat(Tache tache, Tache.Etat nouvelEtat) {
            tache.setEtat(nouvelEtat);
        }

        public boolean estEnRetard(Tache tache, String dateAujourdhui) {
            return tache.getEtat() != Tache.Etat.TERMINE
                && dateAujourdhui.compareTo(tache.getDateEcheance()) > 0;
        }
    }

    // Service de gestion des bugs
    public static class BugService {
        public void signalerBug(Tache.Bug bug) {
            // Logique de notification de bug
        }

        public void corrigerBug(Tache.Bug bug) {
            bug.setEtat(Tache.Bug.EtatBug.CORRIGE);
        }
    }

    // Service de notifications
    public static class NotificationService {
        public void envoyer(Tache.Notification notification) {
            System.out.println("[Notification -> " + notification.getDestinataire() + "] " + notification.getMessage());
        }
    }
}
