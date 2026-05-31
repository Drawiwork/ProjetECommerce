package com.ecommerce;

import com.ecommerce.collection.Catalogue;
import com.ecommerce.collection.FileAttenteCommandes;
import com.ecommerce.model.Client;
import com.ecommerce.model.commande.CommandeExpress;
import com.ecommerce.model.commande.CommandeNormale;
import com.ecommerce.model.produit.Produit;
import com.ecommerce.model.produit.ProduitAlimentaire;
import com.ecommerce.model.produit.ProduitElectronique;
import com.ecommerce.service.StatistiquesService;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public class Main {

    // ═══════════════════════════════════════════════════════════════════
    //  Utilitaire : affichage de section
    // ═══════════════════════════════════════════════════════════════════
    static void titre(String texte) {
        System.out.println("\n┌─────────────────────────────────────────────────┐");
        System.out.printf ("│  %-47s│%n", texte);
        System.out.println("└─────────────────────────────────────────────────┘");
    }

    // ═══════════════════════════════════════════════════════════════════
    //  MAIN
    // ═══════════════════════════════════════════════════════════════════
    public static void main(String[] args) {

        // ── PARTIE 1 : Création des produits & gestion des commandes ──────────

        titre("PARTIE 1 — Création des produits");

        ProduitElectronique laptop    = new ProduitElectronique("EL001", "Laptop HP",      2500.0, 2);
        ProduitElectronique phone     = new ProduitElectronique("EL002", "Samsung Galaxy", 1800.0, 1);
        ProduitElectronique tv        = new ProduitElectronique("EL003", "TV LG 55\"",     3200.0, 3);
        ProduitAlimentaire  fromage   = new ProduitAlimentaire ("AL001", "Fromage Gouda",    12.5,
                LocalDate.now().plusDays(3));   // expire bientôt → réduction 20%
        ProduitAlimentaire  jus       = new ProduitAlimentaire ("AL002", "Jus d'orange",     5.0,
                LocalDate.now().plusDays(30));
        ProduitAlimentaire  yaourt    = new ProduitAlimentaire ("AL003", "Yaourt nature",     3.2,
                LocalDate.now().plusDays(5));   // expire dans 5 j → réduction 20%

        // ── Catalogue (List + Set + Map) ──────────────────────────────────────

        titre("PARTIE 1 — Ajout au catalogue");

        Catalogue catalogue = new Catalogue();
        catalogue.ajouterProduit(laptop);
        catalogue.ajouterProduit(phone);
        catalogue.ajouterProduit(tv);
        catalogue.ajouterProduit(fromage);
        catalogue.ajouterProduit(jus);
        catalogue.ajouterProduit(yaourt);

        // Tentative de doublon
        catalogue.ajouterProduit(new ProduitElectronique("EL001", "Doublon Laptop", 999.0, 1));

        System.out.println("\n  Catalogue complet :");
        catalogue.afficherTous();

        // ── Clients ───────────────────────────────────────────────────────────

        titre("PARTIE 1 — Création des clients");

        Client client1 = new Client(1, "Ali Ben Salah");
        Client client2 = new Client(2, "Sarra Trabelsi");
        Client client3 = new Client(3, "Mohamed Chabbi");

        // ── Commandes ─────────────────────────────────────────────────────────

        titre("PARTIE 1 — Création et remplissage des commandes");

        CommandeNormale cmd1 = new CommandeNormale("CMD-001");
        System.out.println("  → " + cmd1.getNumeroCommande());
        cmd1.ajouterProduit(laptop);
        cmd1.ajouterProduit(fromage);

        CommandeExpress cmd2 = new CommandeExpress("CMD-002");
        System.out.println("  → " + cmd2.getNumeroCommande());
        cmd2.ajouterProduit(phone);
        cmd2.ajouterProduit(jus);

        CommandeNormale cmd3 = new CommandeNormale("CMD-003");
        System.out.println("  → " + cmd3.getNumeroCommande());
        cmd3.ajouterProduit(tv);
        cmd3.ajouterProduit(yaourt);

        CommandeExpress cmd4 = new CommandeExpress("CMD-004");
        System.out.println("  → " + cmd4.getNumeroCommande());
        cmd4.ajouterProduit(laptop);
        cmd4.ajouterProduit(phone);

        client1.ajouterCommande(cmd1);
        client2.ajouterCommande(cmd2);
        client2.ajouterCommande(cmd3);
        client3.ajouterCommande(cmd4);

        System.out.println("\n  Récapitulatif commandes :");
        System.out.println("  " + cmd1);
        System.out.println("  " + cmd2);
        System.out.println("  " + cmd3);
        System.out.println("  " + cmd4);

        // ── PARTIE 2 : Tri, modification, suppression conditionnelle ──────────

        titre("PARTIE 2 — Tri des produits par prix (croissant)");

        List<Produit> triPrix = catalogue.trierParPrix();
        triPrix.forEach(p -> System.out.printf("  %-30s %.2f TND%n", p.getNom(), p.calculerPrixFinal()));

        titre("PARTIE 2 — Tri des produits par nom");

        List<Produit> triNom = catalogue.trierParNom();
        triNom.forEach(p -> System.out.println("  • " + p.getNom()));

        titre("PARTIE 2 — Modification du prix");

        catalogue.modifierPrix("EL002", 1650.0);

        titre("PARTIE 2 — Suppression conditionnelle (prix > 3000 TND)");

        catalogue.supprimerProduitsChers(3000.0);
        System.out.println("  Catalogue après suppression :");
        catalogue.afficherTous();

        // ── PARTIE 3 : Statistiques ───────────────────────────────────────────

        titre("PARTIE 3 — Paiement des commandes (avant stats)");

        cmd1.payer();
        cmd2.payer();
        // cmd3 et cmd4 restent non payées intentionnellement

        List<Client> clients = List.of(client1, client2, client3);
        StatistiquesService.afficherStatistiques(clients, catalogue);

        // ── PARTIE 4 : Gestion avancée des collections ────────────────────────

        titre("PARTIE 4 — Regroupement par catégorie");

        Map<String, List<Produit>> groupes = catalogue.regrouperParCategorie();
        groupes.forEach((cat, prods) -> {
            System.out.println("  ▶ " + cat + " :");
            prods.forEach(p -> System.out.println("    - " + p));
        });

        titre("PARTIE 4 — Recherche par référence");

        Produit trouve = catalogue.rechercherParReference("EL002");
        System.out.println(trouve != null ? "  Trouvé : " + trouve : "  ✘ Introuvable");

        titre("PARTIE 4 — Recherche par mot-clé (\"jus\")");

        catalogue.rechercherParNom("jus")
                .forEach(p -> System.out.println("  • " + p));

        titre("PARTIE 4 — Filtrage par prix max (100 TND)");

        catalogue.filtrerParPrixMax(100.0)
                .forEach(p -> System.out.printf("  • %-30s %.2f TND%n",
                        p.getNom(), p.calculerPrixFinal()));

        titre("PARTIE 4 — Unicité (Set)");

        System.out.println("  Produits uniques dans le Set : " + catalogue.getProduitsUniques().size());

        // ── File d'attente ─────────────────────────────────────────────────────

        titre("PARTIE 4 — File d'attente des commandes (Queue)");

        FileAttenteCommandes file = new FileAttenteCommandes();
        file.enfiler(cmd3);
        file.enfiler(cmd4);

        System.out.println("\n  État de la file :");
        file.afficher();

        System.out.println("\n  Traitement séquentiel :");
        file.traiterToutes();

        // ── Résumé clients ─────────────────────────────────────────────────────

        titre("RÉSUMÉ — Clients");
        clients.forEach(c -> System.out.println("  " + c));

        System.out.println("\n  ✅ Simulation terminée.");
    }
}
