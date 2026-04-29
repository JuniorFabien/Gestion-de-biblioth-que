package Table;


import java.sql.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Membres {

    public static Connection getConnection() throws SQLException {
        String url = "jdbc:postgresql://localhost:5432/Bibliothèque";
        String username = "postgres";
        String password = "";
        return DriverManager.getConnection(url, username, password);
    }


    public static void ajouterMembre() {
        Scanner sc = new Scanner(System.in);

        String sql = "INSERT INTO membres(nom, prenom, adresse, date_naissance) VALUES(?, ?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            System.out.print("Nom: ");
            String nom = sc.nextLine();

            System.out.print("Prénom: ");
            String prenom = sc.nextLine();

            System.out.print("Adresse: ");
            String adresse = sc.nextLine();

            System.out.print("Date de naissance (JJ-MM-AAAA): ");
            String date = sc.nextLine();

            DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            LocalDate localDate = LocalDate.parse(date,format);
            Date sqlDate = Date.valueOf(localDate);

            ps.setString(1, nom);
            ps.setString(2, prenom);
            ps.setString(3, adresse);
            ps.setDate(4, sqlDate);

            ps.executeUpdate();
            System.out.println("Membre ajouté avec succès");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    
    public static void modifierMembre() {
        Scanner sc = new Scanner(System.in);

        String sql = "UPDATE membres SET nom = ?, prenom = ?, adresse = ?, date_naissance = ? WHERE idMembre = ?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            System.out.print("ID du membre à modifier: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Nouveau nom: ");
            String nom = sc.nextLine();

            System.out.print("Nouveau prénom: ");
            String prenom = sc.nextLine();

            System.out.print("Nouvelle adresse: ");
            String adresse = sc.nextLine();
            System.out.print("Date de naissance (JJ-MM-AAAA): ");
            String date = sc.nextLine();
            
            DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            LocalDate localDate = LocalDate.parse(date,format);
            Date sqlDate = Date.valueOf(localDate);

            ps.setString(1, nom);
            ps.setString(2, prenom);
            ps.setString(3, adresse);
            ps.setDate(4, sqlDate);
            ps.setInt(5, id);

            ps.executeUpdate();
            System.out.println("Membre modifié avec succès");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    
    public static void supprimerMembre() {
        Scanner sc = new Scanner(System.in);

        String sql = "DELETE FROM membres WHERE idMembre = ?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            System.out.print("ID du membre à supprimer: ");
            int id = sc.nextInt();

            ps.setInt(1, id);
            ps.executeUpdate();

            System.out.println("Membre supprimé avec succès");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    
    public static void afficherMembres() {

        String sql = "SELECT * FROM membres";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("******** LISTE DES MEMBRES ********");

            while (rs.next()) {
                int id = rs.getInt("idMembre");
                String nom = rs.getString("nom");
                String prenom = rs.getString("prenom");
                String adresse = rs.getString("adresse");
                Date date = rs.getDate("date_naissance");

                System.out.println("-----------------------------------");
                System.out.println(
                        id + " | " +
                        nom + " | " +
                        prenom + " | " +
                        adresse + " | " +
                        date
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}