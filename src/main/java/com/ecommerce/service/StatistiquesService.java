package com.ecommerce.service;

import com.ecommerce.model.Client;
import com.ecommerce.model.commande.Commande;
import java.util.List;

/**
 * Service de calcul des statistiques globales de la plateforme.
 */
public class StatistiquesService {

    public static double calculerTotalVentes(List<Client> clients) {
        return clients.stream()
                .flatMap(c -> c.getListeCommandes().stream())
                .filter(Commande::isPayee)
                .mapToDouble(Commande::calculerTotal)
                .sum();
    }

    public static void afficherStatistiques(List<Client> clients,
                                            com.ecommerce.collection.Catalogue catalogue) {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║         STATISTIQUES GLOBALES        ║");
        System.out.println("╚══════════════════════════════════════╝");

        System.out.println("  📦 Nombre de produits au catalogue : " + catalogue.nombreDeProduits());

        catalogue.produitLePlusCher().ifPresent(p ->
                System.out.printf("  💰 Produit le plus cher : %s (%.2f TND)%n",
                        p.getNom(), p.calculerPrixFinal()));

        System.out.printf("  🛒 Valeur totale du catalogue : %.2f TND%n",
                catalogue.totalValeurCatalogue());

        System.out.printf("  ✅ Total des ventes payées : %.2f TND%n",
                calculerTotalVentes(clients));

        System.out.println("\n  Répartition par catégorie :");
        catalogue.regrouperParCategorie()
                .forEach((cat, prods) ->
                        System.out.printf("    %-25s : %d produit(s)%n", cat, prods.size()));
    }
}
