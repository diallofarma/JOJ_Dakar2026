package dao;

import model.Pays;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PaysDAO {

    // Ajouter un pays
    public void ajouter(Pays pays) {
        String sql = "INSERT INTO pays (nomPays, continent) VALUES (?, ?)";
        try (Connection connection = Database.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, pays.getNomPays());
            ps.setString(2, pays.getContinent());

            ps.executeUpdate();
            System.out.println("Pays ajouté avec succès.");
        } catch (SQLException e) {
            System.out.println("Erreur lors de l'ajout : " + e.getMessage());
        }
    }

    // Modifier un pays
    public void modifier(Pays pays) {
        String sql = "UPDATE pays SET nomPays=?, continent=? WHERE idPays=?";
        try (Connection connection = Database.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, pays.getNomPays());
            ps.setString(2, pays.getContinent());
            ps.setInt(3, pays.getIdPays());

            ps.executeUpdate();
            System.out.println("Pays modifié avec succès.");
        } catch (SQLException e) {
            System.out.println("Erreur lors de la modification : " + e.getMessage());
        }
    }

    // Supprimer un pays
    public void supprimer(int idPays) {
        String sql = "DELETE FROM pays WHERE idPays=?";
        try (Connection connection = Database.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, idPays);
            ps.executeUpdate();
            System.out.println("Pays supprimé avec succès.");
        } catch (SQLException e) {
            System.out.println("Erreur lors de la suppression : " + e.getMessage());
        }
    }

    // Rechercher un pays par nom
    public Pays rechercher(String nomPays) {
        String sql = "SELECT * FROM pays WHERE nomPays=?";
        try (Connection connection = Database.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, nomPays);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Pays(
                        rs.getInt("idPays"),
                        rs.getString("nomPays"),
                        rs.getString("continent")
                );
            }
        } catch (SQLException e) {
            System.out.println("Erreur lors de la recherche : " + e.getMessage());
        }
        return null;
    }

    // Afficher tous les pays
    public List<Pays> afficherTous() {
        List<Pays> liste = new ArrayList<>();
        String sql = "SELECT * FROM pays";
        try (Connection connection = Database.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                liste.add(new Pays(
                        rs.getInt("idPays"),
                        rs.getString("nomPays"),
                        rs.getString("continent")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Erreur lors de l'affichage : " + e.getMessage());
        }
        return liste;
    }

    // Compte le nombre total de lignes dans la table
    public int compter() {
        String sql = "SELECT COUNT(*) FROM pays";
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
