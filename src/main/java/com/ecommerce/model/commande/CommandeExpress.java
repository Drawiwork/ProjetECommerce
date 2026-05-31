package com.ecommerce.model.commande;

import com.ecommerce.model.produit.Produit;

public class CommandeExpress extends Commande {

    private static final double FRAIS_LIVRAISON = 15.0; // TND

    public CommandeExpress(String numeroCommande) {
        super(numeroCommande);
    }

    /**
     * Frais de livraison fixes ajoutés au total des produits
     */
    @Override
    public double calculerTotal() {
        double sousTotal = getListeProduits().stream()
                .mapToDouble(Produit::calculerPrixFinal)
                .sum();
        return sousTotal + FRAIS_LIVRAISON;
    }

    public static double getFraisLivraison() { return FRAIS_LIVRAISON; }

    @Override
    public String toString() {
        return String.format("[EXPRESS] %s (dont %.2f TND de livraison)", super.toString(), FRAIS_LIVRAISON);
    }
}
