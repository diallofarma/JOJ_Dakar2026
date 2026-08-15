package dao;

import model.Competition;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CompetitionDAO {

    // Ajouter une compétition
    public void ajouter(Competition competition) {
        String sql = "INSERT INTO competition (nomCompetition, dateCompetition, lieu, idDiscipline) VALUES (?, ?, ?, ?)";
        try (Connection connection = Database.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, competition.getNomCompetition());
            ps.setDate(2, Date.valueOf(competition.getDateCompetition()));
            ps.setString(3, competition.getLieu());
            ps.setInt(4, competition.getIdDiscipline());

            ps.executeUpdate();
            System.out.println("Compétition ajoutée avec succès.");
        } catch (SQLException e) {
            System.out.println("Erreur lors de l'ajout : " + e.getMessage());
        }
    }

    // Modifier une compétition
    public void modifier(Competition competition) {
        String sql = "UPDATE competition SET nomCompetition=?, dateCompetition=?, lieu=?, idDiscipline=? WHERE idCompetition=?";
        try (Connection connection = Database.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, competition.getNomCompetition());
            ps.setDate(2, Date.valueOf(competition.getDateCompetition()));
            ps.setString(3, competition.getLieu());
            ps.setInt(4, competition.getIdDiscipline());
            ps.setInt(5, competition.getIdCompetition());

            ps.executeUpdate();
            System.out.println("Compétition modifiée avec succès.");
        } catch (SQLException e) {
            System.out.println("Erreur lors de la modification : " + e.getMessage());
        }
    }

    // Supprimer une compétition
    public void supprimer(int idCompetition) {
        String sql = "DELETE FROM competition WHERE idCompetition=?";
        try (Connection connection = Database.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, idCompetition);
            ps.executeUpdate();
            System.out.println("Compétition supprimée avec succès.");
        } catch (SQLException e) {
            System.out.println("Erreur lors de la suppression : " + e.getMessage());
        }
    }

    // Rechercher une compétition par nom
    public Competition rechercher(String nomCompetition) {
        String sql = "SELECT * FROM competition WHERE nomCompetition=?";
        try (Connection connection = Database.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, nomCompetition);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Competition(
                        rs.getInt("idCompetition"),
                        rs.getString("nomCompetition"),
                        rs.getDate("dateCompetition").toLocalDate(),
                        rs.getString("lieu"),
                        rs.getInt("idDiscipline")
                );
            }
        } catch (SQLException e) {
            System.out.println("Erreur lors de la recherche : " + e.getMessage());
        }
        return null;
    }

    // Afficher toutes les compétitions
    public List<Competition> afficherTous() {
        List<Competition> liste = new ArrayList<>();
        String sql = "SELECT * FROM competition";
        try (Connection connection = Database.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                liste.add(new Competition(
                        rs.getInt("idCompetition"),
                        rs.getString("nomCompetition"),
                        rs.getDate("dateCompetition").toLocalDate(),
                        rs.getString("lieu"),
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
        String sql = "SELECT COUNT(*) FROM competition";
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