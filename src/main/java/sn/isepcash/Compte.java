package sn.isepcash;

import java.math.BigDecimal;

public class Compte {
    private int numero;
    private String titulaire;
    private String type;
    private BigDecimal solde;

    public Compte(int numero, String titulaire, String type, BigDecimal solde) {
        this.numero = numero;
        this.titulaire = titulaire;
        this.type = type;
        this.solde = solde;
    }
    public Compte(String titulaire, String type, BigDecimal solde) {
        this(0, titulaire, type, solde);
    }
    public int getNumero() { return numero; }
    public void setNumero(int numero) { this.numero = numero; }
    public String getTitulaire() { return titulaire; }
    public void setTitulaire(String titulaire) { this.titulaire = titulaire; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public BigDecimal getSolde() { return solde; }
    public void setSolde(BigDecimal solde) { this.solde = solde; }

    @Override
    public String toString() {
        return "Compte{numero=" + numero + ", titulaire='" + titulaire
                + "', type='" + type + "', solde=" + solde + "}";
    }
}
