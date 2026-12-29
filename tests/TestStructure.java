package tests;

import java.time.LocalDate;
import java.util.Arrays;
import model.Tache;
import model.Utilisateur;
import service.GestionService.*;

public class TestStructure {
    public static void main(String[] args) {
        // 1. Utilisateurs (selon diagramme)
        Utilisateur.Developpeur dev = new Utilisateur.Developpeur(1, "Ines", "Bouteraa", "ines@mail.com", "0550", "1234", "Java");
        Utilisateur.ChefDeProjet cp = new Utilisateur.ChefDeProjet(2, "Ghofrane", "Seraia", "ghof@mail.com", "0660", "abcd", "Gestion");

        // 2. Projet
        Tache.Projet projet = new Tache.Projet(1, "Gestion Projet Logiciel", "Projet 14", LocalDate.now().minusDays(10), LocalDate.now().plusDays(20));

        // 3. Tâche en retard + assignation
        Tache t1 = new Tache("T1", "Modélisation UML", "Diagrammes", "Analyse", "Haute", LocalDate.now().minusDays(5).toString(), LocalDate.now().minusDays(1).toString());
        Tache t2 = new Tache("T2", "Code Java", "Développement", "Dev", "Moyenne", LocalDate.now().minusDays(2).toString(), LocalDate.now().plusDays(5).toString());
        t2.changerEtat("TERMINE");

        projet.ajouterTache(t1);
        projet.ajouterTache(t2);

        // 4. Services
        TacheService tacheService = new TacheService();
        tacheService.assignerEtNotifier(t1, dev, cp);
        tacheService.verifierRetards(Arrays.asList(t1, t2));

        // 5. Bug + Livrable
        BugService bugService = new BugService();
        Tache.Bug bug = new Tache.Bug(1, "Logiciel", "Erreur de calcul", "Critique");
        bugService.signalerBug(bug);
        bugService.corrigerBug(bug);

        Tache.Livrable livrable = new Tache.Livrable(1, "Rapport final", LocalDate.now().plusDays(3));
        cp.validerLivrable(livrable);

        // 6. Vérifications (affichage)
        System.out.println("Connexion dev : " + dev.seConnecter("ines@mail.com", "1234"));
        System.out.println("Avancement projet : " + projet.calculerAvancement() + "%");
        System.out.println("T1 en retard ? " + t1.estEnRetard());
        System.out.println("T1 durée (jours) : " + t1.calculerDuree());
        System.out.println("Etat livrable : " + livrable.etat);
        System.out.println("Bug corrigé ? " + bug.etat.equals("CORRIGE"));
    }
}
