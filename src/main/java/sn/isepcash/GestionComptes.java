package sn.isepcash;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/** Gestion des opérations SQL avec Statement uniquement, selon la consigne du TP. */
public class GestionComptes {
    public void creerTable() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS compte ("
                + "numero INT AUTO_INCREMENT PRIMARY KEY, "
                + "titulaire VARCHAR(100) NOT NULL, "
                + "type VARCHAR(40) NOT NULL, "
                + "solde DECIMAL(15,2) NOT NULL DEFAULT 0.00)";
        try (Connection cn = ConnexionBD.obtenirConnexion();
             Statement st = cn.createStatement()) {
            st.executeUpdate(sql);
            System.out.println("Table compte créée ou déjà existante.");
        }
    }

    public void ajouterCompte(Compte compte) throws SQLException {
        String sql = "INSERT INTO compte (titulaire, type, solde) VALUES ('"
                + echapper(compte.getTitulaire()) + "', '"
                + echapper(compte.getType()) + "', "
                + compte.getSolde().toPlainString() + ")";
        try (Connection cn = ConnexionBD.obtenirConnexion();
             Statement st = cn.createStatement()) {
            System.out.println(st.executeUpdate(sql) + " compte ajouté(s).");
        }
    }

    public List<Compte> listerComptes() throws SQLException {
        List<Compte> comptes = new ArrayList<>();
        String sql = "SELECT numero, titulaire, type, solde FROM compte ORDER BY numero";
        try (Connection cn = ConnexionBD.obtenirConnexion();
             Statement st = cn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                comptes.add(new Compte(rs.getInt("numero"), rs.getString("titulaire"),
                        rs.getString("type"), rs.getBigDecimal("solde")));
            }
        }
        return comptes;
    }

    public Compte rechercherCompte(int numero) throws SQLException {
        String sql = "SELECT numero, titulaire, type, solde FROM compte WHERE numero = " + numero;
        try (Connection cn = ConnexionBD.obtenirConnexion();
             Statement st = cn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) return new Compte(rs.getInt("numero"), rs.getString("titulaire"),
                    rs.getString("type"), rs.getBigDecimal("solde"));
        }
        return null;
    }

    public void modifierSolde(int numero, BigDecimal nouveauSolde) throws SQLException {
        if (nouveauSolde.compareTo(BigDecimal.ZERO) < 0)
            throw new IllegalArgumentException("Le solde ne peut pas être négatif.");
        String sql = "UPDATE compte SET solde = " + nouveauSolde.toPlainString()
                + " WHERE numero = " + numero;
        try (Connection cn = ConnexionBD.obtenirConnexion();
             Statement st = cn.createStatement()) {
            System.out.println(st.executeUpdate(sql) + " compte(s) modifié(s).");
        }
    }

    public void supprimerCompte(int numero) throws SQLException {
        String sql = "DELETE FROM compte WHERE numero = " + numero;
        try (Connection cn = ConnexionBD.obtenirConnexion();
             Statement st = cn.createStatement()) {
            System.out.println(st.executeUpdate(sql) + " compte(s) supprimé(s).");
        }
    }

    public void ajouterColonneDateCreation() throws SQLException {
        String sql = "ALTER TABLE compte ADD COLUMN IF NOT EXISTS "
                + "date_creation TIMESTAMP DEFAULT CURRENT_TIMESTAMP";
        try (Connection cn = ConnexionBD.obtenirConnexion();
             Statement st = cn.createStatement()) {
            st.executeUpdate(sql);
            System.out.println("Colonne date_creation ajoutée ou déjà présente.");
        }
    }

    private String echapper(String valeur) {
        if (valeur == null) throw new IllegalArgumentException("Valeur obligatoire.");
        return valeur.replace("\\", "\\\\").replace("'", "''");
    }
}
