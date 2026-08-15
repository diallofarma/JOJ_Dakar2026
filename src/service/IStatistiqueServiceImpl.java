package service;

import dao.PaysDAO;
import dao.AthleteDAO;
import dao.DisciplineDAO;
import dao.CompetitionDAO;
import dao.ResultatDAO;

public class IStatistiqueServiceImpl implements IStatistiqueService {

    // On a besoin de tous les DAO pour compter les éléments de chaque table
    private PaysDAO paysDAO = new PaysDAO();
    private AthleteDAO athleteDAO = new AthleteDAO();
    private DisciplineDAO disciplineDAO = new DisciplineDAO();
    private CompetitionDAO competitionDAO = new CompetitionDAO();
    private ResultatDAO resultatDAO = new ResultatDAO();

    @Override
    public int nombrePays() {
        return paysDAO.compter();
    }

    @Override
    public int nombreAthletes() {
        return athleteDAO.compter();
    }

    @Override
    public int nombreDisciplines() {
        return disciplineDAO.compter();
    }

    @Override
    public int nombreCompetitions() {
        return competitionDAO.compter();
    }

    @Override
    public int nombreResultats() {
        return resultatDAO.compter();
    }

    // Affiche le tableau des médailles (délègue directement au DAO)
    public void afficherTableauMedailles() {
        resultatDAO.afficherTableauMedailles();
    }
}