package com.ecommerce.model;

import com.ecommerce.model.commande.Commande;
import java.util.ArrayList;
import java.util.List;

public class Client {

    private int id;
    private String nom;
    private List<Commande> listeCommandes;

    public Client(int id, String nom) {
        this.id = id;
        this.nom = nom;
        this.listeCommandes = new ArrayList<>();
    }

    public void ajouterCommande(Commande commande) {
        listeCommandes.add(commande);
    }

    public double calculerTotalAchats() {
        return listeCommandes.stream()
                .mapToDouble(Commande::calculerTotal)
                .sum();
    }

    // Getters & Setters
    public int getId() { return id; }
    public String getNom() { return nom; }
    public List<Commande> getListeCommandes() { return listeCommandes; }

    @Override
    public String toString() {
        return String.format("Client #%d : %s | %d commande(s) | Total achats: %.2f TND",
                id, nom, listeCommandes.size(), calculerTotalAchats());
    }
}
