package Table;

import java.sql.*;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Emprunts {

    public static Connection getConnection() throws SQLException {
        String url = "jdbc:postgresql://localhost:5432/Bibliothèque";
        String username = "postgres";
        String password = "";
        return DriverManager.getConnection(url, username, password);
    }
    public static void emprunterLivre() {
    Scanner sc = new Scanner(System.in);

    String exemplaire = "SELECT exemplaire FROM livres WHERE idLivre = ?";
    String insert = "INSERT INTO emprunts(idLivre, idMembre, datePret, dateRetour) VALUES(?, ?, ?, ?)";
    String updateExemplaire = "UPDATE livres SET exemplaire = exemplaire - 1 WHERE idLivre = ?";

    try (Connection conn = getConnection();
         PreparedStatement psExemplaire = conn.prepareStatement(exemplaire);
         PreparedStatement psInsert = conn.prepareStatement(insert);
         PreparedStatement psUpdate = conn.prepareStatement(updateExemplaire)) {

        System.out.print("ID Livre: ");
        int idLivre = sc.nextInt();

        System.out.print("ID Membre: ");
        int idMembre = sc.nextInt();
        sc.nextLine();

        // vérifier stock
        psExemplaire.setInt(1, idLivre);
        ResultSet rs = psExemplaire.executeQuery();

        if (rs.next()) {
            int stock = rs.getInt("exemplaire");

            if (stock <= 0) {
                System.out.println("Livre indisponible !");
                return;
            }
        } else {
            System.out.println("Livre introuvable !");
            return;
        }

       

        System.out.print("Nombre de jour pour l'emprunt: ");
        int nbJours = sc.nextInt();

        java.time.format.DateTimeFormatter format = java.time.format.DateTimeFormatter.ofPattern("dd-MM-yyyy");

        java.time.LocalDate dateEmp = LocalDate.now();
        java.time.LocalDate dateRet = dateEmp.plusDays(nbJours);
        

        
        psInsert.setInt(1, idLivre);
        psInsert.setInt(2, idMembre);
        psInsert.setDate(3, java.sql.Date.valueOf(dateEmp));
        psInsert.setDate(4, java.sql.Date.valueOf(dateRet));
        psInsert.executeUpdate();

        
        psUpdate.setInt(1, idLivre);
        psUpdate.executeUpdate();

        System.out.println("Emprunt effectué avec succès");

    } catch (Exception e) {
        e.printStackTrace();
    }
}

public static void retournerLivre() {
    Scanner sc = new Scanner(System.in);

    String select = "SELECT idLivre, dateRetour FROM emprunts WHERE idEmprunt = ?";
    String updateEmp = "UPDATE emprunts SET rendu = ?, droitRetard = ? WHERE idEmprunt = ?";
    String updateExemplaire = "UPDATE livres SET exemplaire = exemplaire + 1 WHERE idLivre = ?";

    try (Connection conn = getConnection();
         PreparedStatement psSelect = conn.prepareStatement(select);
         PreparedStatement psUpdateEmp = conn.prepareStatement(updateEmp);
         PreparedStatement psUpdateStock = conn.prepareStatement(updateExemplaire)) {

        System.out.print("ID Emprunt: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Date retour réelle (JJ-MM-AAAA): ");
        String input = sc.nextLine();

        java.time.format.DateTimeFormatter format = java.time.format.DateTimeFormatter.ofPattern("dd-MM-yyyy");
        java.time.LocalDate dateRetourReelle = java.time.LocalDate.parse(input, format);

        psSelect.setInt(1, id);
        ResultSet rs = psSelect.executeQuery();

        if (rs.next()) {
            int idLivre = rs.getInt("idLivre");
            java.time.LocalDate datePrevue = rs.getDate("dateRetour").toLocalDate();

            long retard = java.time.temporal.ChronoUnit.DAYS.between(datePrevue, dateRetourReelle);

            double penalite = (retard > 0) ? retard * 1000 : 0;

            
            psUpdateEmp.setDate(1, java.sql.Date.valueOf(dateRetourReelle));
            psUpdateEmp.setDouble(2, penalite);
            psUpdateEmp.setInt(3, id);
            psUpdateEmp.executeUpdate();

            
            psUpdateStock.setInt(1, idLivre);
            psUpdateStock.executeUpdate();

            System.out.println("Retour effectué !");
            System.out.println("Retard: " + (retard > 0 ? retard : 0) + " jours");
            System.out.println("Pénalité: " + penalite + " Ar");

        } else {
            System.out.println("Emprunt introuvable !");
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}


public static void supprimerEmprunt() {
    Scanner sc = new Scanner(System.in);

    String select = "SELECT idLivre, rendu FROM emprunts WHERE idEmprunt = ?";
    String delete = "DELETE FROM emprunts WHERE idEmprunt = ?";
    String updateStock = "UPDATE livres SET exemplaire = exemplaire + 1 WHERE idLivre = ?";

    try (Connection conn = getConnection();
         PreparedStatement psSelect = conn.prepareStatement(select);
         PreparedStatement psDelete = conn.prepareStatement(delete);
         PreparedStatement psStock = conn.prepareStatement(updateStock)) {

        System.out.print("ID Emprunt à supprimer: ");
        int id = sc.nextInt();

        // vérifier
        psSelect.setInt(1, id);
        ResultSet rs = psSelect.executeQuery();

        if (rs.next()) {
            int idLivre = rs.getInt("idLivre");
            Date retour = rs.getDate("rendu");

            // si pas encore retourné → remettre stock
            if (retour == null) {
                psStock.setInt(1, idLivre);
                psStock.executeUpdate();
            }

            
            psDelete.setInt(1, id);
            psDelete.executeUpdate();

            System.out.println("Emprunt supprimé avec succès");

        } else {
            System.out.println("Emprunt introuvable");
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}


public static void afficherEmprunts() {

    String sql = "SELECT * FROM emprunts";

    try (Connection conn = getConnection();
         PreparedStatement ps = conn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        System.out.println("******** LISTE DES EMPRUNTS ********");

        while (rs.next()) {
            int id = rs.getInt("idEmprunt");
            int idLivre = rs.getInt("idLivre");
            int idMembre = rs.getInt("idMembre");
            Date d1 = rs.getDate("datePret");
            Date d2 = rs.getDate("dateRetour");
            Date d3 = rs.getDate("rendu");
            double penalite = rs.getDouble("droitRetard");

            System.out.println("-----------------------------------");
            System.out.println(
                id + " | Livre: " + idLivre +
                " | Membre: " + idMembre +
                " | Emprunt: " + d1 +
                " | Retour prévu: " + d2 +
                " | Retour réel: " + d3 +
                " | Pénalité: " + penalite + " Ar"
            );
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}

}
