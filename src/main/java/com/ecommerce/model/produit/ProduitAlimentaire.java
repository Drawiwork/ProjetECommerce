package com.ecommerce.model.produit;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class ProduitAlimentaire extends Produit {

    private LocalDate dateExpiration;

    public ProduitAlimentaire(String reference, String nom, double prix, LocalDate dateExpiration) {
        super(reference, nom, prix);
        this.dateExpiration = dateExpiration;
    }

    /**
     * Si le produit expire dans moins de 7 jours → réduction de 20%
     * Si déjà expiré → prix = 0 (ne devrait pas être vendu)
     */
    @Override
    public double calculerPrixFinal() {
        long joursRestants = ChronoUnit.DAYS.between(LocalDate.now(), dateExpiration);
        if (joursRestants < 0) return 0.0;
        if (joursRestants < 7) return getPrix() * 0.80;
        return getPrix();
    }

    public boolean estExpire() {
        return LocalDate.now().isAfter(dateExpiration);
    }

    public LocalDate getDateExpiration() { return dateExpiration; }
    public void setDateExpiration(LocalDate dateExpiration) { this.dateExpiration = dateExpiration; }

    @Override
    public String toString() {
        return String.format("[ALIM] %s | Expiration: %s | Prix final: %.2f TND",
                getNom(), dateExpiration, calculerPrixFinal());
    }
}
