package com.ecommerce.model.produit;

public class ProduitElectronique extends Produit {

    private int garantie; // en années

    public ProduitElectronique(String reference, String nom, double prix, int garantie) {
        super(reference, nom, prix);
        this.garantie = garantie;
    }

    /**
     * Prix final = prix de base + 5% de TVA par année de garantie
     */
    @Override
    public double calculerPrixFinal() {
        double taxeGarantie = getPrix() * 0.05 * garantie;
        return getPrix() + taxeGarantie;
    }

    public int getGarantie() { return garantie; }
    public void setGarantie(int garantie) { this.garantie = garantie; }

    @Override
    public String toString() {
        return String.format("[ELEC] %s | Garantie: %d an(s) | Prix final: %.2f TND",
                getNom(), garantie, calculerPrixFinal());
    }
}
