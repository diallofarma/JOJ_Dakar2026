package service;

import dao.AthleteDAO;
import model.Athlete;
import java.util.List;

// Implémentation du service Athlète
// Ce service fait juste l'intermédiaire entre le menu et le DAO
public class IAthleteServiceImpl implements IAthleteService {

    // Le DAO qui contient les vraies requêtes SQL
    private AthleteDAO athleteDAO = new AthleteDAO();

    @Override
    public void ajouter(Athlete athlete) {
        // On délègue l'ajout au DAO
        athleteDAO.ajouter(athlete);
    }

    @Override
    public void modifier(Athlete athlete) {
        // On délègue la modification au DAO
        athleteDAO.modifier(athlete);
    }

    @Override
    public void supprimer(int idAthlete) {
        // On délègue la suppression au DAO
        athleteDAO.supprimer(idAthlete);
    }

    @Override
    public Athlete rechercher(String nom) {
        // On délègue la recherche au DAO et on renvoie le résultat
        return athleteDAO.rechercher(nom);
    }

    @Override
    public List<Athlete> afficherTous() {
        // On délègue la récupération de la liste complète au DAO
        return athleteDAO.afficherTous();
    }
}