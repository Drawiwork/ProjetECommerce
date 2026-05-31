package com.ecommerce.collection;

import com.ecommerce.model.commande.Commande;

import java.util.LinkedList;
import java.util.Queue;

/**
 * File d'attente pour le traitement séquentiel des commandes (FIFO).
 */
public class FileAttenteCommandes {

    private Queue<Commande> file;

    public FileAttenteCommandes() {
        this.file = new LinkedList<>();
    }

    public void enfiler(Commande commande) {
        file.offer(commande);
        System.out.println("  ↳ Commande mise en file : " + commande.getNumeroCommande());
    }

    /**
     * Traite la prochaine commande en tête de file (paiement + retrait).
     */
    public void traiterProchaine() {
        Commande cmd = file.poll();
        if (cmd == null) {
            System.out.println("  ⚠ File vide, aucune commande à traiter.");
            return;
        }
        System.out.println("  ► Traitement de : " + cmd.getNumeroCommande());
        cmd.payer();
    }

    public void traiterToutes() {
        System.out.println("  ► Traitement de toutes les commandes en attente (" + file.size() + ")...");
        while (!file.isEmpty()) {
            traiterProchaine();
        }
        System.out.println("  ✔ File vidée.");
    }

    public int taille() { return file.size(); }
    public boolean estVide() { return file.isEmpty(); }

    public void afficher() {
        if (file.isEmpty()) {
            System.out.println("  (file vide)");
            return;
        }
        file.forEach(c -> System.out.println("  ⏳ " + c));
    }
}
