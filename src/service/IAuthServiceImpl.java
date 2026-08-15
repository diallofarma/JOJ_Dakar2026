package service;

import dao.UtilisateurDAO;
import model.Utilisateur;

// Implémentation du service d'authentification
public class IAuthServiceImpl implements IAuthService {

    // On utilise le DAO pour aller chercher les infos dans la base de données
    private UtilisateurDAO utilisateurDAO = new UtilisateurDAO();

    @Override
    public Utilisateur connexion(String login, String motDePasse) {
        // On demande au DAO de vérifier le login/mot de passe dans la BDD
        // Retourne l'utilisateur trouvé, ou null si login/mot de passe incorrects
        return utilisateurDAO.seConnecter(login, motDePasse);
    }
}