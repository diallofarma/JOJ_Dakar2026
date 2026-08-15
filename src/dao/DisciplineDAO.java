package dao;

import model.Discipline;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DisciplineDAO {

    // Ajouter une discipline
    public void ajouter(Discipline discipline) {
        String sql = "INSERT INTO discipline (nomDiscipline, description) VALUES (?, ?)";
        try (Connection connection = Database.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, discipline.getNomDiscipline());
            ps.setString(2, discipline.getDescription());

            ps.executeUpdate();
            System.out.println("Discipline ajoutée avec succès.");
        } catch (SQLException e) {
            System.out.println("Erreur lors de l'ajout : " + e.getMessage());
        }
    }

    // Modifier une discipline
    public void modifier(Discipline discipline) {
        String sql = "UPDATE discipline SET nomDiscipline=?, description=? WHERE idDiscipline=?";
        try (Connection connection = Database.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, discipline.getNomDiscipline());
            ps.setString(2, discipline.getDescription());
            ps.setInt(3, discipline.getIdDiscipline());

            ps.executeUpdate();
            System.out.println("Discipline modifiée avec succès.");
        } catch (SQLException e) {
            System.out.println("Erreur lors de la modification : " + e.getMessage());
        }
    }

    // Supprimer une discipline
    public void supprimer(int idDiscipline) {
        String sql = "DELETE FROM discipline WHERE idDiscipline=?";
        try (Connection connection = Database.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, idDiscipline);
            ps.executeUpdate();
            System.out.println("Discipline supprimée avec succès.");
        } catch (SQLException e) {
            System.out.println("Erreur lors de la suppression : " + e.getMessage());
        }
    }

    // Rechercher une discipline par nom
    public Discipline rechercher(String nomDiscipline) {
        String sql = "SELECT * FROM discipline WHERE nomDiscipline=?";
        try (Connection connection = Database.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, nomDiscipline);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Discipline(
                        rs.getInt("idDiscipline"),
                        rs.getString("nomDiscipline"),
                        rs.getString("description")
                );
            }
        } catch (SQLException e) {
            System.out.println("Erreur lors de la recherche : " + e.getMessage());
        }
        return null;
    }

    // Afficher toutes les disciplines
    public List<Discipline> afficherTous() {
        List<Discipline> liste = new ArrayList<>();
        String sql = "SELECT * FROM discipline";
        try (Connection connection = Database.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                liste.add(new Discipline(
                        rs.getInt("idDiscipline"),
                        rs.getString("nomDiscipline"),
                        rs.getString("description")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Erreur lors de l'affichage : " + e.getMessage());
        }
        return liste;
    }

    // Compte le nombre total de lignes dans la table
    public int compter() {
        String sql = "SELECT COUNT(*) FROM discipline";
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