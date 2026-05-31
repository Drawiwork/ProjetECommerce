package com.ecommerce.collection;

import com.ecommerce.model.produit.Produit;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Gestion du catalogue de produits avec différentes collections Java.
 */
public class Catalogue {

    // 4.1 List : stockage ordonné, accès par index, doublons autorisés
    private List<Produit> listeProduits;

    // 4.2 Set : unicité garantie (equals/hashCode sur la référence)
    private Set<Produit> produitsUniques;

    // 4.3 Map : accès rapide par référence
    private Map<String, Produit> indexParReference;

    public Catalogue() {
        this.listeProduits      = new ArrayList<>();
        this.produitsUniques    = new HashSet<>();
        this.indexParReference  = new HashMap<>();
    }

    // ─── AJOUT ───────────────────────────────────────────────────────────────

    public void ajouterProduit(Produit produit) {
        if (indexParReference.containsKey(produit.getReference())) {
            System.out.println("  ⚠ Référence déjà existante : " + produit.getReference());
            return;
        }
        listeProduits.add(produit);
        produitsUniques.add(produit);
        indexParReference.put(produit.getReference(), produit);
        System.out.println("  ✔ Ajouté : " + produit);
    }

    // ─── MODIFICATION ────────────────────────────────────────────────────────

    public boolean modifierPrix(String reference, double nouveauPrix) {
        Produit p = indexParReference.get(reference);
        if (p == null) {
            System.out.println("  ✘ Produit introuvable : " + reference);
            return false;
        }
        p.setPrix(nouveauPrix);
        System.out.printf("  ✔ Prix de '%s' mis à jour : %.2f TND%n", p.getNom(), nouveauPrix);
        return true;
    }

    // ─── SUPPRESSION ─────────────────────────────────────────────────────────

    public boolean supprimerProduit(String reference) {
        Produit p = indexParReference.remove(reference);
        if (p == null) return false;
        listeProduits.remove(p);
        produitsUniques.remove(p);
        System.out.println("  ✔ Supprimé : " + p.getNom());
        return true;
    }

    /**
     * Suppression conditionnelle : retire tous les produits dont le prix final > seuil
     */
    public void supprimerProduitsChers(double seuil) {
        List<Produit> aSupprimer = listeProduits.stream()
                .filter(p -> p.calculerPrixFinal() > seuil)
                .collect(Collectors.toList());
        aSupprimer.forEach(p -> supprimerProduit(p.getReference()));
        System.out.printf("  ✔ %d produit(s) supprimé(s) au-dessus de %.2f TND%n",
                aSupprimer.size(), seuil);
    }

    // ─── RECHERCHE ────────────────────────────────────────────────────────────

    public Produit rechercherParReference(String reference) {
        return indexParReference.get(reference);
    }

    public List<Produit> rechercherParNom(String motCle) {
        return listeProduits.stream()
                .filter(p -> p.getNom().toLowerCase().contains(motCle.toLowerCase()))
                .collect(Collectors.toList());
    }

    // ─── FILTRAGE ─────────────────────────────────────────────────────────────

    public List<Produit> filtrerParPrixMax(double prixMax) {
        return listeProduits.stream()
                .filter(p -> p.calculerPrixFinal() <= prixMax)
                .collect(Collectors.toList());
    }

    // ─── REGROUPEMENT ─────────────────────────────────────────────────────────

    /**
     * Groupe les produits par leur type (nom simple de la classe)
     */
    public Map<String, List<Produit>> regrouperParCategorie() {
        return listeProduits.stream()
                .collect(Collectors.groupingBy(p -> p.getClass().getSimpleName()));
    }

    // ─── TRI ──────────────────────────────────────────────────────────────────

    public List<Produit> trierParPrix() {
        return listeProduits.stream()
                .sorted(Comparator.comparingDouble(Produit::calculerPrixFinal))
                .collect(Collectors.toList());
    }

    public List<Produit> trierParNom() {
        return listeProduits.stream()
                .sorted(Comparator.comparing(Produit::getNom))
                .collect(Collectors.toList());
    }

    // ─── STATISTIQUES ─────────────────────────────────────────────────────────

    public int nombreDeProduits() {
        return listeProduits.size();
    }

    public Optional<Produit> produitLePlusCher() {
        return listeProduits.stream()
                .max(Comparator.comparingDouble(Produit::calculerPrixFinal));
    }

    public double totalValeurCatalogue() {
        return listeProduits.stream()
                .mapToDouble(Produit::calculerPrixFinal)
                .sum();
    }

    // ─── AFFICHAGE ────────────────────────────────────────────────────────────

    public void afficherTous() {
        if (listeProduits.isEmpty()) {
            System.out.println("  (catalogue vide)");
            return;
        }
        listeProduits.forEach(p -> System.out.println("  • " + p));
    }

    // ─── GETTERS ──────────────────────────────────────────────────────────────

    public List<Produit> getListeProduits()             { return Collections.unmodifiableList(listeProduits); }
    public Set<Produit>  getProduitsUniques()           { return Collections.unmodifiableSet(produitsUniques); }
    public Map<String, Produit> getIndexParReference()  { return Collections.unmodifiableMap(indexParReference); }
}
