package service;

// Interface pour les statistiques
public interface IStatistiqueService {

    int nombrePays();
    int nombreAthletes();
    int nombreDisciplines();
    int nombreCompetitions();
    int nombreResultats();

    void afficherTableauMedailles();
}