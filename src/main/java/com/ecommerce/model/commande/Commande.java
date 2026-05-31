package com.ecommerce.model.commande;

import com.ecommerce.model.produit.Produit;
import java.util.ArrayList;
import java.util.List;

public abstract class Commande implements Payable {

    private String numeroCommande;
    private List<Produit> listeProduits;
    private boolean payee;

    public Commande(String numeroCommande) {
        this.numeroCommande = numeroCommande;
        this.listeProduits = new ArrayList<>();
        this.payee = false;
    }

    public void ajouterProduit(Produit produit) {
        listeProduits.add(produit);
        System.out.println("  ✔ Produit ajouté : " + produit.getNom());
    }

    public void supprimerProduit(Produit produit) {
        listeProduits.remove(produit);
    }

    // Méthode abstraite : chaque type de commande calcule son total différemment
    public abstract double calculerTotal();

    @Override
    public boolean payer() {
        if (listeProduits.isEmpty()) {
            System.out.println("  ✘ Impossible de payer une commande vide.");
            return false;
        }
        this.payee = true;
        System.out.printf("  ✔ Paiement de %.2f TND effectué pour la commande %s%n",
                calculerTotal(), numeroCommande);
        return true;
    }

    // Getters & Setters
    public String getNumeroCommande() { return numeroCommande; }
    public List<Produit> getListeProduits() { return listeProduits; }
    public boolean isPayee() { return payee; }

    @Override
    public String toString() {
        return String.format("Commande %s | %d produit(s) | Total: %.2f TND | Payée: %s",
                numeroCommande, listeProduits.size(), calculerTotal(), payee ? "Oui" : "Non");
    }
}
