package sn.isepcash;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GestionComptes gestion = new GestionComptes();
        try (Scanner clavier = new Scanner(System.in)) {
            boolean continuer = true;
            while (continuer) {
                menu();
                System.out.print("Votre choix : ");
                String choix = clavier.nextLine().trim();
                try {
                    switch (choix) {
                        case "1" -> gestion.creerTable();
                        case "2" -> ajouter(clavier, gestion);
                        case "3" -> afficher(gestion.listerComptes());
                        case "4" -> rechercher(clavier, gestion);
                        case "5" -> modifier(clavier, gestion);
                        case "6" -> supprimer(clavier, gestion);
                        case "7" -> gestion.ajouterColonneDateCreation();
                        case "0" -> continuer = false;
                        default -> System.out.println("Choix invalide.");
                    }
                } catch (SQLException | IllegalArgumentException e) {
                    System.err.println("Erreur : " + e.getMessage());
                }
                System.out.println();
            }
        }
        System.out.println("Fin de ISEPCash.");
    }

    private static void menu() {
        System.out.println("========== ISEPCash ==========");
        System.out.println("1. Créer la table compte");
        System.out.println("2. Ajouter un compte (INSERT)");
        System.out.println("3. Afficher les comptes (SELECT)");
        System.out.println("4. Rechercher un compte");
        System.out.println("5. Modifier le solde (UPDATE)");
        System.out.println("6. Supprimer un compte (DELETE)");
        System.out.println("7. Ajouter date_creation (ALTER TABLE)");
        System.out.println("0. Quitter");
    }

    private static void ajouter(Scanner sc, GestionComptes g) throws SQLException {
        System.out.print("Titulaire : ");
        String titulaire = sc.nextLine().trim();
        System.out.print("Type (EPARGNE, COURANT...) : ");
        String type = sc.nextLine().trim();
        System.out.print("Solde initial : ");
        BigDecimal solde = new BigDecimal(sc.nextLine().trim().replace(',', '.'));
        if (solde.signum() < 0) throw new IllegalArgumentException("Solde négatif interdit.");
        g.ajouterCompte(new Compte(titulaire, type, solde));
    }

    private static void rechercher(Scanner sc, GestionComptes g) throws SQLException {
        System.out.print("Numéro : ");
        Compte c = g.rechercherCompte(Integer.parseInt(sc.nextLine().trim()));
        System.out.println(c == null ? "Compte introuvable." : c);
    }

    private static void modifier(Scanner sc, GestionComptes g) throws SQLException {
        System.out.print("Numéro : ");
        int numero = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Nouveau solde : ");
        BigDecimal solde = new BigDecimal(sc.nextLine().trim().replace(',', '.'));
        g.modifierSolde(numero, solde);
    }

    private static void supprimer(Scanner sc, GestionComptes g) throws SQLException {
        System.out.print("Numéro à supprimer : ");
        g.supprimerCompte(Integer.parseInt(sc.nextLine().trim()));
    }

    private static void afficher(List<Compte> comptes) {
        if (comptes.isEmpty()) {
            System.out.println("Aucun compte enregistré.");
        } else {
            comptes.forEach(System.out::println);
        }
    }
}
