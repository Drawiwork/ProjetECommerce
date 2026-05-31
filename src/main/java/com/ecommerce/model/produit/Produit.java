package com.ecommerce.model.produit;

public abstract class Produit implements Comparable<Produit> {

    private String reference;
    private String nom;
    private double prix;

    public Produit(String reference, String nom, double prix) {
        this.reference = reference;
        this.nom = nom;
        this.prix = prix;
    }

    // Méthode abstraite : chaque sous-classe calcule son propre prix final
    public abstract double calculerPrixFinal();

    // Getters & Setters
    public String getReference() { return reference; }
    public void setReference(String reference) { this.reference = reference; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public double getPrix() { return prix; }
    public void setPrix(double prix) { this.prix = prix; }

    @Override
    public int compareTo(Produit autre) {
        return Double.compare(this.calculerPrixFinal(), autre.calculerPrixFinal());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Produit)) return false;
        Produit p = (Produit) o;
        return this.reference.equals(p.reference);
    }

    @Override
    public int hashCode() {
        return reference.hashCode();
    }

    @Override
    public String toString() {
        return String.format("[%s] %s - Prix final: %.2f TND", reference, nom, calculerPrixFinal());
    }
}
