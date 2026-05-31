package com.ecommerce.model.commande;

public interface Payable {
    /**
     * Effectue le paiement de la commande.
     * @return true si le paiement est accepté, false sinon.
     */
    boolean payer();
}
