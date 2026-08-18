import model.*;
import service.IAuthService;
import service.IAuthServiceImpl;
import model.Utilisateur;
import dao.PaysDAO;
import dao.UtilisateurDAO;
import dao.AthleteDAO;
import dao.CompetitionDAO;
import service.IStatistiqueService;
import service.IStatistiqueServiceImpl;
import dao.ResultatDAO;
import dao.DisciplineDAO;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {

    // On déclare le scanner et le DAO en dehors du main() pour pouvoir les utiliser dans menuPays()
    static Scanner scanner = new Scanner(System.in);
    static PaysDAO paysDAO = new PaysDAO();
    static UtilisateurDAO utilisateurDAO = new UtilisateurDAO();
    static AthleteDAO athleteDAO = new AthleteDAO();
    static CompetitionDAO competitionDAO = new CompetitionDAO();
    static DisciplineDAO disciplineDAO = new DisciplineDAO();
    static ResultatDAO resultatDAO = new ResultatDAO();
    static IStatistiqueService statistiqueService = new IStatistiqueServiceImpl();

    public static void main(String[] args) {

        IAuthService authService = new IAuthServiceImpl();

        // Contrôle la boucle extérieure : reste "true" tant qu'on n'a pas choisi Quitter
        boolean quitterProgramme = false;

        while (!quitterProgramme) {

            System.out.println("=== CONNEXION ===");
            System.out.print("Login : ");
            String login = scanner.nextLine();

            System.out.print("Mot de passe : ");
            String motDePasse = scanner.nextLine();

            Utilisateur utilisateur = authService.connexion(login, motDePasse);

            if (utilisateur != null) {
                System.out.println("Connexion réussie ! Bienvenue " + utilisateur.getNomComplet());

                // Contrôle la boucle intérieure (menu principal) : reste "true" tant qu'on ne se déconnecte pas
                boolean deconnecte = false;

                while (!deconnecte) {

                    System.out.println("\n===================================");
                    System.out.println("JEUX OLYMPIQUES DE LA JEUNESSE 2026");
                    System.out.println("===================================");
                    System.out.println("1. Gestion des utilisateurs");
                    System.out.println("2. Gestion des pays");
                    System.out.println("3. Gestion des disciplines");
                    System.out.println("4. Gestion des athlètes");
                    System.out.println("5. Gestion des compétitions");
                    System.out.println("6. Gestion des résultats");
                    System.out.println("7. Statistiques");
                    System.out.println("8. Déconnexion");
                    System.out.println("9. Quitter");
                    System.out.print("Votre choix : ");

                    int choix = Integer.parseInt(scanner.nextLine());

                    switch (choix) {
                        case 1:
                            if (utilisateur.getRole().equals("ADMIN")) {
                                menuUtilisateur();
                            } else {
                                System.out.println("Accès refusé : réservé à l'administrateur.");
                            }
                            break;
                        case 2:
                            menuPays();
                            break;
                        case 3:
                            menuDisciplines();
                            break;
                        case 4:
                            menuAthlete();
                            break;
                        case 5:
                            menuCompetition();
                            break;
                        case 6:
                            menuResultat();
                            break;
                        case 7:
                            menuStatistique();
                            break;
                        case 8:
                            // On sort du menu principal -> retour à l'écran de connexion
                            deconnecte = true;
                            System.out.println("Déconnexion...");
                            break;
                        case 9:
                            // On arrête complètement le programme
                            deconnecte = true;
                            quitterProgramme = true;
                            System.out.println("Fermeture du programme...");
                            break;
                        default:
                            System.out.println("Cette option n'est pas encore disponible.");
                            break;
                    }
                }

            } else {
                System.out.println("Login ou mot de passe incorrect.");
            }
        }
    }

    // Sous-menu complet pour la gestion des utilisateurs
    static void menuUtilisateur() {

        boolean continuer = true;

        while (continuer) {

            System.out.println("\n--- Gestion des utilisateurs ---");
            System.out.println("1. Ajouter utilisateur");
            System.out.println("2. Modifier utilisateur");
            System.out.println("3. Supprimer utilisateur");
            System.out.println("4. Rechercher utilisateur");
            System.out.println("5. Afficher utilisateurs");
            System.out.println("6. Retour");
            System.out.print("Votre choix : ");

            int choix = Integer.parseInt(scanner.nextLine());

            switch (choix) {
                case 1: // Ajouter
                    System.out.print("Nom complet : ");
                    String nomComplet = scanner.nextLine();
                    System.out.print("Login : ");
                    String login = scanner.nextLine();
                    System.out.print("Mot de passe : ");
                    String motDePasse = scanner.nextLine();
                    System.out.print("Rôle (ADMIN / GESTIONNAIRE) : ");
                    String role = scanner.nextLine();

                    Utilisateur nouvelUtilisateur = new Utilisateur(nomComplet, login, motDePasse, role);
                    utilisateurDAO.ajouter(nouvelUtilisateur);
                    break;

                case 2: // Modifier
                    System.out.print("Id de l'utilisateur à modifier : ");
                    int idAModifier = Integer.parseInt(scanner.nextLine());
                    System.out.print("Nouveau nom complet : ");
                    String nouveauNom = scanner.nextLine();
                    System.out.print("Nouveau login : ");
                    String nouveauLogin = scanner.nextLine();
                    System.out.print("Nouveau mot de passe : ");
                    String nouveauMotDePasse = scanner.nextLine();
                    System.out.print("Nouveau rôle : ");
                    String nouveauRole = scanner.nextLine();

                    Utilisateur utilisateurModifie = new Utilisateur(idAModifier, nouveauNom, nouveauLogin, nouveauMotDePasse, nouveauRole);
                    utilisateurDAO.modifier(utilisateurModifie);
                    break;

                case 3: // Supprimer
                    System.out.print("Id de l'utilisateur à supprimer : ");
                    int idASupprimer = Integer.parseInt(scanner.nextLine());
                    utilisateurDAO.supprimer(idASupprimer);
                    break;

                case 4: // Rechercher
                    System.out.print("Login à rechercher : ");
                    String loginRecherche = scanner.nextLine();
                    Utilisateur resultat = utilisateurDAO.rechercher(loginRecherche);

                    if (resultat != null) {
                        System.out.println("Trouvé : " + resultat.getIdUtilisateur() + " - " + resultat.getNomComplet() + " - " + resultat.getLogin() + " - " + resultat.getRole());
                    } else {
                        System.out.println("Aucun utilisateur trouvé avec ce login.");
                    }
                    break;

                case 5: // Afficher
                    List<Utilisateur> listeUtilisateurs = utilisateurDAO.afficherTous();
                    System.out.println("--- Liste des utilisateurs ---");
                    for (Utilisateur u : listeUtilisateurs) {
                        System.out.println(u.getIdUtilisateur() + " - " + u.getNomComplet() + " - " + u.getLogin() + " - " + u.getRole());
                    }
                    break;

                case 6: // Retour
                    continuer = false;
                    break;

                default:
                    System.out.println("Option invalide.");
                    break;
            }
        }
    }

    // Sous-menu complet pour la gestion des pays
    static void menuPays() {

        boolean continuer = true;

        while (continuer) {

            System.out.println("\n--- Gestion des pays ---");
            System.out.println("1. Ajouter pays");
            System.out.println("2. Modifier pays");
            System.out.println("3. Supprimer pays");
            System.out.println("4. Rechercher pays");
            System.out.println("5. Liste des pays");
            System.out.println("6. Retour");
            System.out.print("Votre choix : ");

            int choix = Integer.parseInt(scanner.nextLine());

            switch (choix) {
                case 1: // Ajouter
                    System.out.print("Nom du pays : ");
                    String nomPays = scanner.nextLine();
                    System.out.print("Continent : ");
                    String continent = scanner.nextLine();

                    Pays nouveauPays = new Pays(nomPays, continent);
                    paysDAO.ajouter(nouveauPays);
                    break;

                case 2: // Modifier
                    System.out.print("Id du pays à modifier : ");
                    int idAModifier = Integer.parseInt(scanner.nextLine());
                    System.out.print("Nouveau nom : ");
                    String nouveauNom = scanner.nextLine();
                    System.out.print("Nouveau continent : ");
                    String nouveauContinent = scanner.nextLine();

                    Pays paysModifie = new Pays(idAModifier, nouveauNom, nouveauContinent);
                    paysDAO.modifier(paysModifie);
                    break;

                case 3: // Supprimer
                    System.out.print("Id du pays à supprimer : ");
                    int idASupprimer = Integer.parseInt(scanner.nextLine());
                    paysDAO.supprimer(idASupprimer);
                    break;

                case 4: // Rechercher
                    System.out.print("Nom du pays à rechercher : ");
                    String nomRecherche = scanner.nextLine();
                    Pays resultat = paysDAO.rechercher(nomRecherche);

                    if (resultat != null) {
                        System.out.println("Trouvé : " + resultat.getIdPays() + " - " + resultat.getNomPays() + " - " + resultat.getContinent());
                    } else {
                        System.out.println("Aucun pays trouvé avec ce nom.");
                    }
                    break;

                case 5: // Liste
                    List<Pays> listePays = paysDAO.afficherTous();
                    System.out.println("--- Liste des pays ---");
                    for (Pays p : listePays) {
                        System.out.println(p.getIdPays() + " - " + p.getNomPays() + " - " + p.getContinent());
                    }
                    break;

                case 6: // Retour
                    continuer = false;
                    break;

                default:
                    System.out.println("Option invalide.");
                    break;
            }
        }
    }

    // Sous-menu complet pour la gestion des athlètes
    static void menuAthlete() {

        boolean continuer = true;

        while (continuer) {

            System.out.println("\n--- Gestion des athlètes ---");
            System.out.println("1. Ajouter athlète");
            System.out.println("2. Modifier athlète");
            System.out.println("3. Supprimer athlète");
            System.out.println("4. Rechercher athlète");
            System.out.println("5. Afficher athlètes");
            System.out.println("6. Retour");
            System.out.print("Votre choix : ");

            int choix = Integer.parseInt(scanner.nextLine());

            switch (choix) {
                case 1: // Ajouter
                    System.out.print("Nom : ");
                    String nom = scanner.nextLine();
                    System.out.print("Prénom : ");
                    String prenom = scanner.nextLine();
                    System.out.print("Sexe (M/F) : ");
                    String sexe = scanner.nextLine();
                    System.out.print("Date de naissance (AAAA-MM-JJ) : ");
                    LocalDate dateNaissance = LocalDate.parse(scanner.nextLine());
                    System.out.print("Id du pays : ");
                    int idPays = Integer.parseInt(scanner.nextLine());
                    System.out.print("Id de la discipline : ");
                    int idDiscipline = Integer.parseInt(scanner.nextLine());

                    Athlete nouvelAthlete = new Athlete(nom, prenom, sexe, dateNaissance, idPays, idDiscipline);
                    athleteDAO.ajouter(nouvelAthlete);
                    break;

                case 2: // Modifier
                    System.out.print("Id de l'athlète à modifier : ");
                    int idAModifier = Integer.parseInt(scanner.nextLine());
                    System.out.print("Nouveau nom : ");
                    String nouveauNom = scanner.nextLine();
                    System.out.print("Nouveau prénom : ");
                    String nouveauPrenom = scanner.nextLine();
                    System.out.print("Nouveau sexe (M/F) : ");
                    String nouveauSexe = scanner.nextLine();
                    System.out.print("Nouvelle date de naissance (AAAA-MM-JJ) : ");
                    LocalDate nouvelleDateNaissance = LocalDate.parse(scanner.nextLine());
                    System.out.print("Nouvel id de pays : ");
                    int nouvelIdPays = Integer.parseInt(scanner.nextLine());
                    System.out.print("Nouvel id de discipline : ");
                    int nouvelIdDiscipline = Integer.parseInt(scanner.nextLine());

                    Athlete athleteModifie = new Athlete(idAModifier, nouveauNom, nouveauPrenom, nouveauSexe, nouvelleDateNaissance, nouvelIdPays, nouvelIdDiscipline);
                    athleteDAO.modifier(athleteModifie);
                    break;

                case 3: // Supprimer
                    System.out.print("Id de l'athlète à supprimer : ");
                    int idASupprimer = Integer.parseInt(scanner.nextLine());
                    athleteDAO.supprimer(idASupprimer);
                    break;

                case 4: // Rechercher
                    System.out.print("Nom de l'athlète à rechercher : ");
                    String nomRecherche = scanner.nextLine();
                    Athlete resultat = athleteDAO.rechercher(nomRecherche);

                    if (resultat != null) {
                        System.out.println("Trouvé : " + resultat.getIdAthlete() + " - " + resultat.getNom() + " " + resultat.getPrenom() + " - " + resultat.getDateNaissance());
                    } else {
                        System.out.println("Aucun athlète trouvé avec ce nom.");
                    }
                    break;

                case 5: // Afficher
                    List<Athlete> listeAthletes = athleteDAO.afficherTous();
                    System.out.println("--- Liste des athlètes ---");
                    for (Athlete a : listeAthletes) {
                        System.out.println(a.getIdAthlete() + " - " + a.getNom() + " " + a.getPrenom() + " - " + a.getSexe() + " - " + a.getDateNaissance());
                    }
                    break;

                case 6: // Retour
                    continuer = false;
                    break;

                default:
                    System.out.println("Option invalide.");
                    break;
            }
        }
    }

    // Sous-menu complet pour la gestion des compétitions
    static void menuCompetition() {

        boolean continuer = true;

        while (continuer) {

            System.out.println("\n--- Gestion des compétitions ---");
            System.out.println("1. Ajouter compétition");
            System.out.println("2. Modifier compétition");
            System.out.println("3. Supprimer compétition");
            System.out.println("4. Rechercher compétition");
            System.out.println("5. Afficher compétitions");
            System.out.println("6. Retour");
            System.out.print("Votre choix : ");

            int choix = Integer.parseInt(scanner.nextLine());

            switch (choix) {
                case 1: // Ajouter
                    System.out.print("Nom de la compétition : ");
                    String nomCompetition = scanner.nextLine();
                    System.out.print("Date (AAAA-MM-JJ) : ");
                    LocalDate dateCompetition = LocalDate.parse(scanner.nextLine());
                    System.out.print("Lieu (Dakar / Diamniadio / Saly) : ");
                    String lieu = scanner.nextLine();
                    System.out.print("Id de la discipline : ");
                    int idDiscipline = Integer.parseInt(scanner.nextLine());

                    Competition nouvelleCompetition = new Competition(nomCompetition, dateCompetition, lieu, idDiscipline);
                    competitionDAO.ajouter(nouvelleCompetition);
                    break;

                case 2: // Modifier
                    System.out.print("Id de la compétition à modifier : ");
                    int idAModifier = Integer.parseInt(scanner.nextLine());
                    System.out.print("Nouveau nom : ");
                    String nouveauNom = scanner.nextLine();
                    System.out.print("Nouvelle date (AAAA-MM-JJ) : ");
                    LocalDate nouvelleDate = LocalDate.parse(scanner.nextLine());
                    System.out.print("Nouveau lieu : ");
                    String nouveauLieu = scanner.nextLine();
                    System.out.print("Nouvel id de discipline : ");
                    int nouvelIdDiscipline = Integer.parseInt(scanner.nextLine());

                    Competition competitionModifiee = new Competition(idAModifier, nouveauNom, nouvelleDate, nouveauLieu, nouvelIdDiscipline);
                    competitionDAO.modifier(competitionModifiee);
                    break;

                case 3: // Supprimer
                    System.out.print("Id de la compétition à supprimer : ");
                    int idASupprimer = Integer.parseInt(scanner.nextLine());
                    competitionDAO.supprimer(idASupprimer);
                    break;

                case 4: // Rechercher
                    System.out.print("Nom de la compétition à rechercher : ");
                    String nomRecherche = scanner.nextLine();
                    Competition resultat = competitionDAO.rechercher(nomRecherche);

                    if (resultat != null) {
                        System.out.println("Trouvé : " + resultat.getIdCompetition() + " - " + resultat.getNomCompetition() + " - " + resultat.getDateCompetition() + " - " + resultat.getLieu());
                    } else {
                        System.out.println("Aucune compétition trouvée avec ce nom.");
                    }
                    break;

                case 5: // Afficher
                    List<Competition> listeCompetitions = competitionDAO.afficherTous();
                    System.out.println("--- Liste des compétitions ---");
                    for (Competition c : listeCompetitions) {
                        System.out.println(c.getIdCompetition() + " - " + c.getNomCompetition() + " - " + c.getDateCompetition() + " - " + c.getLieu());
                    }
                    break;

                case 6: // Retour
                    continuer = false;
                    break;

                default:
                    System.out.println("Option invalide.");
                    break;
            }
        }
    }

    // Sous-menu complet pour la gestion des disciplines
    static void menuDisciplines() {

        boolean continuer = true;

        while (continuer) {

            System.out.println("\n--- Gestion des disciplines ---");
            System.out.println("1. Ajouter discipline");
            System.out.println("2. Modifier discipline");
            System.out.println("3. Supprimer discipline");
            System.out.println("4. Rechercher discipline");
            System.out.println("5. Afficher disciplines");
            System.out.println("6. Retour");
            System.out.print("Votre choix : ");

            int choix = Integer.parseInt(scanner.nextLine());

            switch (choix) {
                case 1:
                    System.out.print("Nom de la discipline : ");
                    String nomDiscipline = scanner.nextLine();
                    System.out.print("Description : ");
                    String description = scanner.nextLine();
                    Discipline nouvelleDiscipline = new Discipline(nomDiscipline, description);
                    disciplineDAO.ajouter(nouvelleDiscipline);
                    break;

                case 2:
                    System.out.print("Id de la discipline à modifier : ");
                    int idAModifier = Integer.parseInt(scanner.nextLine());
                    System.out.print("Nouveau nom : ");
                    String nouveauNom = scanner.nextLine();
                    System.out.print("Nouvelle description : ");
                    String nouvelleDescription = scanner.nextLine();
                    Discipline disciplineModifiee = new Discipline(idAModifier, nouveauNom, nouvelleDescription);
                    disciplineDAO.modifier(disciplineModifiee);
                    break;

                case 3:
                    System.out.print("Id de la discipline à supprimer : ");
                    int idASupprimer = Integer.parseInt(scanner.nextLine());
                    disciplineDAO.supprimer(idASupprimer);
                    break;

                case 4:
                    System.out.print("Nom de la discipline à rechercher : ");
                    String nomRecherche = scanner.nextLine();
                    Discipline resultat = disciplineDAO.rechercher(nomRecherche);
                    if (resultat != null) {
                        System.out.println("Trouvé : " + resultat.getIdDiscipline() + " - " + resultat.getNomDiscipline() + " - " + resultat.getDescription());
                    } else {
                        System.out.println("Aucune discipline trouvée avec ce nom.");
                    }
                    break;

                case 5:
                    List<Discipline> listeDisciplines = disciplineDAO.afficherTous();
                    System.out.println("--- Liste des disciplines ---");
                    for (Discipline d : listeDisciplines) {
                        System.out.println(d.getIdDiscipline() + " - " + d.getNomDiscipline() + " - " + d.getDescription());
                    }
                    break;

                case 6:
                    continuer = false;
                    break;

                default:
                    System.out.println("Option invalide.");
                    break;
            }
        }
    }

    // Sous-menu complet pour la gestion des resultats
    static void menuResultat() {

        boolean continuer = true;

        while (continuer) {

            System.out.println("\n--- Gestion des résultats ---");
            System.out.println("1. Enregistrer résultat");
            System.out.println("2. Modifier résultat");
            System.out.println("3. Supprimer résultat");
            System.out.println("4. Classement compétition");
            System.out.println("5. Afficher résultats");
            System.out.println("6. Retour");
            System.out.print("Votre choix : ");

            int choix = Integer.parseInt(scanner.nextLine());

            switch (choix) {
                case 1:
                    System.out.print("Id de l'athlète : ");
                    int idAthlete = Integer.parseInt(scanner.nextLine());
                    System.out.print("Id de la compétition : ");
                    int idCompetition = Integer.parseInt(scanner.nextLine());
                    System.out.print("Score : ");
                    double score = Double.parseDouble(scanner.nextLine());
                    System.out.print("Rang : ");
                    int rang = Integer.parseInt(scanner.nextLine());
                    Resultat nouveauResultat = new Resultat(idAthlete, idCompetition, score, rang);
                    resultatDAO.ajouter(nouveauResultat);
                    break;

                case 2:
                    System.out.print("Id du résultat à modifier : ");
                    int idAModifier = Integer.parseInt(scanner.nextLine());
                    System.out.print("Nouvel id athlète : ");
                    int nouvelIdAthlete = Integer.parseInt(scanner.nextLine());
                    System.out.print("Nouvel id compétition : ");
                    int nouvelIdCompetition = Integer.parseInt(scanner.nextLine());
                    System.out.print("Nouveau score : ");
                    double nouveauScore = Double.parseDouble(scanner.nextLine());
                    System.out.print("Nouveau rang : ");
                    int nouveauRang = Integer.parseInt(scanner.nextLine());
                    Resultat resultatModifie = new Resultat(idAModifier, nouvelIdAthlete, nouvelIdCompetition, nouveauScore, nouveauRang);
                    resultatDAO.modifier(resultatModifie);
                    break;

                case 3:
                    System.out.print("Id du résultat à supprimer : ");
                    int idASupprimer = Integer.parseInt(scanner.nextLine());
                    resultatDAO.supprimer(idASupprimer);
                    break;

                case 4:
                    System.out.print("Id de la compétition : ");
                    int idCompetitionClassement = Integer.parseInt(scanner.nextLine());
                    List<Resultat> classement = resultatDAO.classementCompetition(idCompetitionClassement);
                    System.out.println("--- Classement ---");
                    for (Resultat r : classement) {
                        System.out.println("Rang " + r.getRang() + " - Athlète id " + r.getIdAthlete() + " - Score : " + r.getScore());
                    }
                    break;

                case 5:
                    List<Resultat> listeResultats = resultatDAO.afficherTous();
                    System.out.println("--- Liste des résultats ---");
                    for (Resultat r : listeResultats) {
                        System.out.println(r.getIdResultat() + " - Athlète " + r.getIdAthlete() + " - Compétition " + r.getIdCompetition() + " - Score " + r.getScore() + " - Rang " + r.getRang());
                    }
                    break;

                case 6:
                    continuer = false;
                    break;

                default:
                    System.out.println("Option invalide.");
                    break;
            }
        }
    }


    // Sous-menu Statistiques
    static void menuStatistique() {

        boolean continuer = true;

        while (continuer) {

            System.out.println("\n--- Statistiques ---");
            System.out.println("1. Voir les statistiques générales");
            System.out.println("2. Tableau des médailles");
            System.out.println("3. Retour");
            System.out.print("Votre choix : ");

            int choix = Integer.parseInt(scanner.nextLine());

            switch (choix) {
                case 1: // Statistiques générales
                    System.out.println("Nombre de pays : " + statistiqueService.nombrePays());
                    System.out.println("Nombre d'athlètes : " + statistiqueService.nombreAthletes());
                    System.out.println("Nombre de disciplines : " + statistiqueService.nombreDisciplines());
                    System.out.println("Nombre de compétitions : " + statistiqueService.nombreCompetitions());
                    System.out.println("Nombre de résultats : " + statistiqueService.nombreResultats());
                    break;

                case 2: // Tableau des médailles
                    statistiqueService.afficherTableauMedailles();
                    break;

                case 3: // Retour
                    continuer = false;
                    break;

                default:
                    System.out.println("Option invalide.");
                    break;
            }
        }
    }




































}