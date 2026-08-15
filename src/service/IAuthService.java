package service;

import model.Utilisateur;

// Interface qui définit ce que doit faire le service d'authentification
public interface IAuthService {

    // Vérifie le login et le mot de passe, retourne l'utilisateur si correct
    Utilisateur connexion(String login, String motDePasse);
}