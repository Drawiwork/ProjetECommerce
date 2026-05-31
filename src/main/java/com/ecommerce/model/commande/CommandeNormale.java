package com.ecommerce.model.commande;

import com.ecommerce.model.produit.Produit;

public class CommandeNormale extends Commande {

    public CommandeNormale(String numeroCommande) {
        super(numeroCommande);
    }

    /**
     * Aucun frais supplémentaire : total = somme des prix finaux des produits
     */
    @Override
    public double calculerTotal() {
        return getListeProduits().stream()
                .mapToDouble(Produit::calculerPrixFinal)
                .sum();
    }

    @Override
    public String toString() {
        return "[NORMALE] " + super.toString();
    }
}
