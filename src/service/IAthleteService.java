package service;

import model.Athlete;
import java.util.List;

// Interface qui définit les actions possibles sur les athlètes
public interface IAthleteService {

    void ajouter(Athlete athlete);       // Ajouter un nouvel athlète

    void modifier(Athlete athlete);      // Modifier un athlète existant

    void supprimer(int idAthlete);       // Supprimer un athlète par son id

    Athlete rechercher(String nom);      // Rechercher un athlète par son nom

    List<Athlete> afficherTous();        // Récupérer la liste de tous les athlètes
}