package dao;

import model.Resultat;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ResultatDAO {

    // Enregistrer un résultat
    public void ajouter(Resultat resultat) {
        String sql = "INSERT INTO resultat (idAthlete, idCompetition, score, rang) VALUES (?, ?, ?, ?)";
        try (Connection connection = Database.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, resultat.getIdAthlete());
            ps.setInt(2, resultat.getIdCompetition());
            ps.setDouble(3, resultat.getScore());
            ps.setInt(4, resultat.getRang());

            ps.executeUpdate();
            System.out.println("Résultat enregistré avec succès.");
        } catch (SQLException e) {
            System.out.println("Erreur lors de l'ajout : " + e.getMessage());
        }
    }

    // Modifier un résultat
    public void modifier(Resultat resultat) {
        String sql = "UPDATE resultat SET idAthlete=?, idCompetition=?, score=?, rang=? WHERE idResultat=?";
        try (Connection connection = Database.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, resultat.getIdAthlete());
            ps.setInt(2, resultat.getIdCompetition());
            ps.setDouble(3, resultat.getScore());
            ps.setInt(4, resultat.getRang());
            ps.setInt(5, resultat.getIdResultat());

            ps.executeUpdate();
            System.out.println("Résultat modifié avec succès.");
        } catch (SQLException e) {
            System.out.println("Erreur lors de la modification : " + e.getMessage());
        }
    }

    // Supprimer un résultat
    public void supprimer(int idResultat) {
        String sql = "DELETE FROM resultat WHERE idResultat=?";
        try (Connection connection = Database.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, idResultat);
            ps.executeUpdate();
            System.out.println("Résultat supprimé avec succès.");
        } catch (SQLException e) {
            System.out.println("Erreur lors de la suppression : " + e.getMessage());
        }
    }

    // Afficher tous les résultats
    public List<Resultat> afficherTous() {
        List<Resultat> liste = new ArrayList<>();
        String sql = "SELECT * FROM resultat";
        try (Connection connection = Database.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                liste.add(new Resultat(
                        rs.getInt("idResultat"),
                        rs.getInt("idAthlete"),
                        rs.getInt("idCompetition"),
                        rs.getDouble("score"),
                        rs.getInt("rang")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Erreur lors de l'affichage : " + e.getMessage());
        }
        return liste;
    }

    // Classement d'une compétition (triés par rang)
    public List<Resultat> classementCompetition(int idCompetition) {
        List<Resultat> liste = new ArrayList<>();
        String sql = "SELECT * FROM resultat WHERE idCompetition=? ORDER BY rang ASC";
        try (Connection connection = Database.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, idCompetition);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                liste.add(new Resultat(
                        rs.getInt("idResultat"),
                        rs.getInt("idAthlete"),
                        rs.getInt("idCompetition"),
                        rs.getDouble("score"),
                        rs.getInt("rang")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Erreur lors du classement : " + e.getMessage());
        }
        return liste;
    }

    // Compte le nombre total de lignes dans la table
    public int compter() {
        String sql = "SELECT COUNT(*) FROM resultat";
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

    // Affiche le tableau des médailles : Or, Argent, Bronze par pays
    public void afficherTableauMedailles() {

        // Cette requête pour chaque pays, le nombre de rang 1 (Or), rang 2 (Argent), rang 3 (Bronze)
        String sql = "SELECT p.nomPays, " +
                "SUM(CASE WHEN r.rang = 1 THEN 1 ELSE 0 END) AS or_, " +
                "SUM(CASE WHEN r.rang = 2 THEN 1 ELSE 0 END) AS argent, " +
                "SUM(CASE WHEN r.rang = 3 THEN 1 ELSE 0 END) AS bronze " +
                "FROM resultat r " +
                "JOIN athlete a ON r.idAthlete = a.idAthlete " +
                "JOIN pays p ON a.idPays = p.idPays " +
                "WHERE r.rang IN (1, 2, 3) " +
                "GROUP BY p.nomPays";

        try (Connection connection = Database.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            // On exécute la requête
            ResultSet rs = ps.executeQuery();

            // Titre du tableau
            System.out.println("Pays | Or | Argent | Bronze");

            // On parcourt chaque ligne (chaque pays)
            while (rs.next()) {
                String nomPays = rs.getString("nomPays");
                int or = rs.getInt("or_");
                int argent = rs.getInt("argent");
                int bronze = rs.getInt("bronze");

                // On affiche directement la ligne
                System.out.println(nomPays + " | " + or + " | " + argent + " | " + bronze);
            }
        } catch (SQLException e) {
            System.out.println("Erreur lors de l'affichage du tableau des médailles : " + e.getMessage());
        }
    }
}