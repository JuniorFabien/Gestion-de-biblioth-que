package database;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Base {

    
    public static void CreationTable(){
       
        try {
            Class.forName("org.postgresql.Driver");
              
              
            String url = "jdbc:postgresql://localhost:5432/Bibliothèque";
            String username = "postgres";
            String password = "1516";
             
            Connection conn = DriverManager.getConnection(url, username, password);

            Statement stm= conn.createStatement();
            String Livres = "CREATE TABLE IF NOT EXISTS Livres ("+
            "idLivre SERIAL PRIMARY KEY,"+
            "titre VARCHAR(50),"+
            "auteur VARCHAR(50),"+
            "annéePublication VARCHAR(4),"+
            "genre VARCHAR(50),"+
            "exemplaire INT"+")";
        
            stm.execute(Livres);

            String Membre = "CREATE TABLE IF NOT EXISTS Membres ("+
                            "idMembre SERIAL PRIMARY KEY,"+
                            "nom VARCHAR(100),"+
                            "prenom VARCHAR(100),"+
                            "adresse VARCHAR(100),"+
                            "date_naissance DATE"+")";
            
            stm.execute(Membre);


             String Emprunt = "CREATE TABLE IF NOT EXISTS Emprunts ("+
                            "idEmprunt SERIAL PRIMARY KEY,"+
                            "idMembre INT,"+
                            "idLivre INT,"+
                            "datePret DATE,"+
                            "dateRetour DATE,"+   
                            "rendu DATE,"+"droitRetard DECIMAL"+
                            ")";
            
            stm.execute(Emprunt);

            System.out.println("Creation des tables réussies ou tables déja existants");

            stm.close();
            conn.close();

            } catch (Exception e) {
                e.printStackTrace();
        }
      


    }

}
