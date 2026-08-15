package dao;

import model.Utilisateur;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UtilisateurDAO {

    // Authentification
    public Utilisateur seConnecter(String login, String motDePasse) {

        // La requête SQL à exécuter
        String sql = "SELECT * FROM utilisateur WHERE login=? AND motDePasse=?";

        // Connexion à la base de données
        try (Connection connection = Database.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            // On remplace le 1er ? par le login
            ps.setString(1, login);

            // On remplace le 2ème ? par le mot de passe
            ps.setString(2, motDePasse);

            // On exécute la requête
            ResultSet rs = ps.executeQuery();

            // Si un utilisateur est trouvé
            if (rs.next()) {

                // On crée l'objet de type Utilisateur avec les données trouvées
                return new Utilisateur(
                        rs.getInt("idUtilisateur"),
                        rs.getString("nomComplet"),
                        rs.getString("login"),
                        rs.getString("motDePasse"),
                        rs.getString("role")
                );
            }
        } catch (SQLException e) {
            // Erreur de connexion
            System.out.println("Erreur lors de la connexion : " + e.getMessage());
        }

        // Aucun utilisateur trouvé
        return null;
    }

    // Ajouter un utilisateur
    public void ajouter(Utilisateur utilisateur) {
        String sql = "INSERT INTO utilisateur (nomComplet, login, motDePasse, role) VALUES (?, ?, ?, ?)";
        try (Connection connection = Database.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, utilisateur.getNomComplet());
            ps.setString(2, utilisateur.getLogin());
            ps.setString(3, utilisateur.getMotDePasse());
            ps.setString(4, utilisateur.getRole());

            ps.executeUpdate();
            System.out.println("Utilisateur ajouté avec succès.");
        } catch (SQLException e) {
            System.out.println("Erreur lors de l'ajout : " + e.getMessage());
        }
    }

    // Modifier un utilisateur
    public void modifier(Utilisateur utilisateur) {
        String sql = "UPDATE utilisateur SET nomComplet=?, login=?, motDePasse=?, role=? WHERE idUtilisateur=?";
        try (Connection connection = Database.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, utilisateur.getNomComplet());
            ps.setString(2, utilisateur.getLogin());
            ps.setString(3, utilisateur.getMotDePasse());
            ps.setString(4, utilisateur.getRole());
            ps.setInt(5, utilisateur.getIdUtilisateur());

            ps.executeUpdate();
            System.out.println("Utilisateur modifié avec succès.");
        } catch (SQLException e) {
            System.out.println("Erreur lors de la modification : " + e.getMessage());
        }
    }

    // Supprimer un utilisateur
    public void supprimer(int idUtilisateur) {
        String sql = "DELETE FROM utilisateur WHERE idUtilisateur=?";
        try (Connection connection = Database.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, idUtilisateur);
            ps.executeUpdate();
            System.out.println("Utilisateur supprimé avec succès.");
        } catch (SQLException e) {
            System.out.println("Erreur lors de la suppression : " + e.getMessage());
        }
    }

    // Rechercher un utilisateur par login
    public Utilisateur rechercher(String login) {
        String sql = "SELECT * FROM utilisateur WHERE login=?";
        try (Connection connection = Database.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, login);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Utilisateur(
                        rs.getInt("idUtilisateur"),
                        rs.getString("nomComplet"),
                        rs.getString("login"),
                        rs.getString("motDePasse"),
                        rs.getString("role")
                );
            }
        } catch (SQLException e) {
            System.out.println("Erreur lors de la recherche : " + e.getMessage());
        }
        return null;
    }

    // Afficher tous les utilisateurs
    public List<Utilisateur> afficherTous() {
        List<Utilisateur> liste = new ArrayList<>();
        String sql = "SELECT * FROM utilisateur";
        try (Connection connection = Database.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                liste.add(new Utilisateur(
                        rs.getInt("idUtilisateur"),
                        rs.getString("nomComplet"),
                        rs.getString("login"),
                        rs.getString("motDePasse"),
                        rs.getString("role")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Erreur lors de l'affichage : " + e.getMessage());
        }
        return liste;
    }
}