package dao;

import model.Athlete;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AthleteDAO {

    // Ajouter un athlète
    public void ajouter(Athlete athlete) {
        String sql = "INSERT INTO athlete (nom, prenom, sexe, dateNaissance, idPays, idDiscipline) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection connection = Database.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, athlete.getNom());
            ps.setString(2, athlete.getPrenom());
            ps.setString(3, athlete.getSexe());
            ps.setDate(4, Date.valueOf(athlete.getDateNaissance()));
            ps.setInt(5, athlete.getIdPays());
            ps.setInt(6, athlete.getIdDiscipline());

            ps.executeUpdate();
            System.out.println("Athlète ajouté avec succès.");
        } catch (SQLException e) {
            System.out.println("Erreur lors de l'ajout : " + e.getMessage());
        }
    }

    // Modifier un athlète
    public void modifier(Athlete athlete) {
        String sql = "UPDATE athlete SET nom=?, prenom=?, sexe=?, dateNaissance=?, idPays=?, idDiscipline=? WHERE idAthlete=?";
        try (Connection connection = Database.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, athlete.getNom());
            ps.setString(2, athlete.getPrenom());
            ps.setString(3, athlete.getSexe());
            ps.setDate(4, Date.valueOf(athlete.getDateNaissance()));
            ps.setInt(5, athlete.getIdPays());
            ps.setInt(6, athlete.getIdDiscipline());
            ps.setInt(7, athlete.getIdAthlete());

            ps.executeUpdate();
            System.out.println("Athlète modifié avec succès.");
        } catch (SQLException e) {
            System.out.println("Erreur lors de la modification : " + e.getMessage());
        }
    }

    // Supprimer un athlète
    public void supprimer(int idAthlete) {
        String sql = "DELETE FROM athlete WHERE idAthlete=?";
        try (Connection connection = Database.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, idAthlete);
            ps.executeUpdate();
            System.out.println("Athlète supprimé avec succès.");
        } catch (SQLException e) {
            System.out.println("Erreur lors de la suppression : " + e.getMessage());
        }
    }

    // Rechercher un athlète par nom
    public Athlete rechercher(String nom) {
        String sql = "SELECT * FROM athlete WHERE nom=?";
        try (Connection connection = Database.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, nom);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Athlete(
                        rs.getInt("idAthlete"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("sexe"),
                        rs.getDate("dateNaissance").toLocalDate(),
                        rs.getInt("idPays"),
                        rs.getInt("idDiscipline")
                );
            }
        } catch (SQLException e) {
            System.out.println("Erreur lors de la recherche : " + e.getMessage());
        }
        return null;
    }

    // Afficher tous les athlètes
    public List<Athlete> afficherTous() {
        List<Athlete> liste = new ArrayList<>();
        String sql = "SELECT * FROM athlete";
        try (Connection connection = Database.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                liste.add(new Athlete(
                        rs.getInt("idAthlete"),
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getString("sexe"),
                        rs.getDate("dateNaissance").toLocalDate(),
                        rs.getInt("idPays"),
                        rs.getInt("idDiscipline")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Erreur lors de l'affichage : " + e.getMessage());
        }
        return liste;
    }

    // Compte le nombre total de lignes dans la table
    public int compter() {
        String sql = "SELECT COUNT(*) FROM athlete";
        try (Connection connection = Database.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1); // récupère le résultat du COUNT(*)
            }
        } catch (SQLException e) {
            System.out.println("Erreur lors du comptage : " + e.getMessage());
        }
        return 0;
    }
}