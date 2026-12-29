package service;

import model.Tache;
import model.Utilisateur;

public class GestionService {

    public static class NotificationService {
        public void notifierAssignation(Tache t, Utilisateur d) {
            Tache.Notification n = new Tache.Notification(1, "Tâche '" + t.titre + "' assignée à " + d.nom);
            n.envoyer();
        }

        public void notifierRetard(Tache t) {
            Tache.Notification n = new Tache.Notification(2, "Retard détecté sur la tâche : " + t.titre);
            n.envoyer();
        }

        public void notifierBug(Tache.Bug b) {
            Tache.Notification n = new Tache.Notification(3, "Nouveau bug : " + b.description);
            n.envoyer();
        }
    }

    public static class TacheService {
        private NotificationService notifService = new NotificationService();

        public void verifierRetards(java.util.List<Tache> taches) {
            for (Tache t : taches) {
                if (t.estEnRetard()) {
                    notifService.notifierRetard(t);
                }
            }
        }

        public void assignerEtNotifier(Tache t, Utilisateur.Developpeur d, Utilisateur.ChefDeProjet cp) {
            cp.assignerTache(t, d);
            notifService.notifierAssignation(t, d);
        }
    }

    public static class BugService {
        private NotificationService notifService = new NotificationService();

        public void signalerBug(Tache.Bug b) {
            notifService.notifierBug(b);
        }

        public void corrigerBug(Tache.Bug b) {
            b.changerEtat("CORRIGE");
        }
    }
}
