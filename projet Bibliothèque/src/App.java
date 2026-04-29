import java.util.Scanner;
import Table.Livres;
import Table.Membres;
import Table.Emprunts;
import database.Base;

public class App {

    public static void main(String[] args) {
        Base.CreationTable();
        Scanner sc = new Scanner(System.in);
        int choix;

        do {
            System.out.println("\n~~**~~**~~**~~ BIENVENUE SUR BIBLIO-NUMERIQUE ~~**~~**~~**~~");
            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("1. Gestion Livres");
            System.out.println("2. Gestion Membres");
            System.out.println("3. Gestion Emprunts");
            System.out.println("0. Quitter");
            System.out.print("Choix: ");
            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {
                case 1:
                    menuLivres(sc);
                    break;
                case 2:
                    menuMembres(sc);
                    break;
                case 3:
                    menuEmprunts(sc);
                    break;
                case 0:
                    System.out.println("Au revoir !!!");
                    break;
                default:
                    System.out.println("Choix invalide !");
            }

        } while (choix != 0);
    }

    //  LIVRES 
    public static void menuLivres(Scanner sc) {
        int choix;

        do {
            System.out.println("\n--- MENU LIVRES ---");
            System.out.println("1. Ajouter livre");
            System.out.println("2. Modifier livre");
            System.out.println("3. Supprimer livre");
            System.out.println("4. Afficher livres");
            System.out.println("0. Retour");
            System.out.print("Choix: ");
            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {
                case 1:
                    Livres.ajouterLivre();
                    break;
                case 2:
                    Livres.modifierLivre();
                    break;
                case 3:
                    Livres.supprimerLivre();
                    break;
                case 4:
                    Livres.afficherLivre();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Choix invalide !");
            }

        } while (choix != 0);
    }

    //  MEMBRES 
    public static void menuMembres(Scanner sc) {
        int choix;

        do {
            System.out.println("\n--- MENU MEMBRES ---");
            System.out.println("1. Ajouter membre");
            System.out.println("2. Modifier membre");
            System.out.println("3. Supprimer membre");
            System.out.println("4. Afficher membres");
            System.out.println("0. Retour");
            System.out.print("Choix: ");
            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {
                case 1:
                    Membres.ajouterMembre();
                    break;
                case 2:
                    Membres.modifierMembre();
                    break;
                case 3:
                    Membres.supprimerMembre();
                    break;
                case 4:
                    Membres.afficherMembres();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Choix invalide !");
            }

        } while (choix != 0);
    }

    //  EMPRUNTS 
    public static void menuEmprunts(Scanner sc) {
        int choix;

        do {
            System.out.println("\n--- MENU EMPRUNTS ---");
            System.out.println("1. Emprunter livre");
            System.out.println("2. Retourner livre");
            System.out.println("3. Supprimer emprunt");
            System.out.println("4. Afficher emprunts");
            System.out.println("0. Retour");
            System.out.print("Choix: ");
            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {
                case 1:
                    Emprunts.emprunterLivre();
                    break;
                case 2:
                    Emprunts.retournerLivre();
                    break;
                case 3:
                    Emprunts.supprimerEmprunt();
                    break;
                case 4:
                    Emprunts.afficherEmprunts();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Choix invalide !");
            }

        } while (choix != 0);
    }
}