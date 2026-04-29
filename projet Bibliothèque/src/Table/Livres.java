package Table;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Livres {
 
    public static Connection getConnection() throws SQLException {
    String url = "jdbc:postgresql://localhost:5432/Bibliothèque";
    String username = "postgres";
    String password = "";
    return DriverManager.getConnection(url, username, password);
}



    public static void ajouterLivre(){
        Scanner sc = new Scanner(System.in);
     
        Driver monDriver = new org.postgresql.Driver();
        
       try{
        DriverManager.registerDriver(monDriver);
        Connection conn = getConnection();

        PreparedStatement ps = conn.prepareStatement("INSERT INTO Livres(titre, auteur, annéePublication, genre, exemplaire) VALUES(?, ?, ?, ?, ?)");
        System.out.print("Titre: ");
        String titre = sc.nextLine();
        System.out.print("Auteur: ");
        String auteur = sc.nextLine();
        System.out.print("Année de publication: ");
        String année = sc.nextLine();
        System.out.print("Genre: ");
        String genre = sc.nextLine();
        System.out.print("exemplaire(s): ");
        int exemplaire = sc.nextInt();
        sc.nextLine();

        ps.setString(1, titre);
        ps.setString(2, auteur);
        ps.setString(3, année);
        ps.setString(4, genre);
        ps.setInt(5, exemplaire);

        ps.executeUpdate();

        System.out.println("Livre ajouter avec succèse");
        ps.close();
        conn.close();

    } catch(SQLException e){e.printStackTrace();}
    }



    public static void modifierLivre(){
        Scanner sc = new Scanner(System.in);

        Driver monDriver = new org.postgresql.Driver();


        try {

        DriverManager.registerDriver(monDriver);
        Connection conn = getConnection();

        System.out.print("ID du livre à modifier: ");
        Integer idLivre = sc.nextInt();
        sc.nextLine();
        System.out.println("Veuillez entrez les nouvlles informations: ");
        System.out.print("Titre: ");
        String nTitre = sc.nextLine();
        System.out.print("Auteur: ");
        String nAuteur = sc.nextLine();
        System.out.print("Année de publication: ");
        String nAnneePub = sc.nextLine();
        System.out.print("Genre: ");
        String nGenre = sc.nextLine();
        System.out.print("exemplaire(s): ");
        int nExemplaire = sc.nextInt();

        String modifier = "UPDATE Livres SET titre = ?, auteur = ?, annéePublication = ?, genre= ?, exemplaire= ? WHERE idLivre = ?";
        PreparedStatement ps = conn.prepareStatement(modifier);
        ps.setString(1, nTitre);
        ps.setString(2, nAuteur);
        ps.setString(3, nAnneePub);
        ps.setString(4, nGenre);
        ps.setInt(5, nExemplaire);
        ps.setInt(6, idLivre);
        ps.executeUpdate();
        System.out.println("Le livre Id: "+ idLivre+"  a bien été modifier");


        conn.close();
        ps.close();
            
        } catch (Exception e) {
            e.printStackTrace();
        }  
    }


    public static void supprimerLivre(){
        Scanner sc = new Scanner(System.in);

        Driver monDriver = new org.postgresql.Driver();


        try {

            DriverManager.registerDriver(monDriver);
            Connection conn = getConnection();
            System.out.println("Entrez le titre du livre à supprimer: ");
            int idLivre = sc.nextInt();
            sc.nextLine();

            String supprimer = "DELETE FROM Livres WHERE idLivre = ?";
            PreparedStatement ps = conn.prepareStatement(supprimer);
            ps.setInt(1, idLivre);
            ps.executeUpdate();
            System.out.print("La suppression du livre numéro "+ idLivre+ " est réussie.");

            ps.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void afficherLivre(){
    
        Driver monDriver = new org.postgresql.Driver();


        try {        
        DriverManager.registerDriver(monDriver);
        Connection conn = getConnection();
        
        String afficher = "SELECT * FROM Livres";

        PreparedStatement ps = conn.prepareStatement(afficher);
        ResultSet rs = ps.executeQuery();
        System.out.println("***************LISTES DES LIVRES***************");
        while (rs.next()) {
            int id = rs.getInt("idLivre");
            String titre = rs.getString("titre");
            String auteur = rs.getString("auteur");
            String annee = rs.getString("annéePublication");
            String genre = rs.getString("genre");
            int exemplaire = rs.getInt("exemplaire");
            
             System.out.println("----------------------------------------------------------");
             System.out.println(
                id+" | "+
                titre+" | "+
                auteur+" | "+
                annee+" | "+
                genre+" | "+
                exemplaire );
             System.out.println("----------------------------------------------------------");
        }

        rs.close();
        ps.close();
        conn.close();

            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
