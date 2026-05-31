# 🛒 Système de Gestion d'une Plateforme E-Commerce

> **Projet Final Java — AU 2025–2026**  
> Programmation Orientée Objet + Collections Java

---

## 📋 Description

Application Java simulant une plateforme de vente en ligne avec gestion complète des produits, clients, commandes et paiements.

---

## 🏗️ Architecture du projet

```
src/main/java/com/ecommerce/
│
├── model/
│   ├── produit/
│   │   ├── Produit.java              ← Classe abstraite (encapsulation, abstraction)
│   │   ├── ProduitElectronique.java  ← Héritage + override calculerPrixFinal()
│   │   └── ProduitAlimentaire.java   ← Héritage + gestion date d'expiration
│   │
│   ├── commande/
│   │   ├── Payable.java              ← Interface
│   │   ├── Commande.java             ← Classe abstraite (implements Payable)
│   │   ├── CommandeNormale.java      ← Aucun frais supplémentaire
│   │   └── CommandeExpress.java      ← +15 TND frais de livraison
│   │
│   └── Client.java                   ← Agrège ses commandes
│
├── collection/
│   ├── Catalogue.java                ← List + Set + Map
│   └── FileAttenteCommandes.java     ← Queue (LinkedList)
│
├── service/
│   └── StatistiquesService.java      ← Stats globales
│
└── Main.java                         ← Scénario complet (4 parties)
```

---

## 🎯 Concepts OOP implémentés

| Concept         | Où                                                      |
|-----------------|---------------------------------------------------------|
| **Encapsulation** | Tous les attributs `private` + getters/setters        |
| **Héritage**      | `ProduitElectronique`, `ProduitAlimentaire` → `Produit` |
| **Abstraction**   | `Produit` abstraite, `Commande` abstraite              |
| **Interface**     | `Payable` → implémentée par `Commande`                 |
| **Polymorphisme** | `calculerPrixFinal()`, `calculerTotal()`, `payer()`    |

---

## 📦 Collections Java utilisées

| Collection        | Classe                   | Usage                                    |
|-------------------|--------------------------|------------------------------------------|
| `ArrayList`       | `Catalogue`              | Stockage ordonné des produits            |
| `HashSet`         | `Catalogue`              | Unicité des produits (par référence)     |
| `HashMap`         | `Catalogue`              | Accès O(1) par référence                 |
| `LinkedList/Queue`| `FileAttenteCommandes`   | Traitement FIFO des commandes            |

---

## 🧮 Logique métier

### Prix final des produits
- **`ProduitElectronique`** : `prix × (1 + 5% × années_garantie)`
- **`ProduitAlimentaire`** :
  - Expire dans **< 7 jours** → réduction de **20%**
  - Déjà expiré → prix = **0**
  - Sinon → prix normal

### Total des commandes
- **`CommandeNormale`** : somme des prix finaux des produits
- **`CommandeExpress`** : idem + **15 TND** de frais de livraison

---

## ▶️ Instructions d'exécution

### Prérequis
- Java JDK 17 ou supérieur
- (Optionnel) Maven ou un IDE : IntelliJ IDEA / Eclipse / VS Code

### Compilation et exécution en ligne de commande

```bash
# Depuis la racine du projet
find src -name "*.java" -print > sources.txt
mkdir -p out
javac -d out @sources.txt
java -cp out com.ecommerce.Main
```

### Avec IntelliJ IDEA
1. Ouvrir le dossier `ecommerce/` comme projet Java
2. Marquer `src/main/java` comme *Sources Root*
3. Lancer `Main.java`

---

## 🖥️ Fonctionnalités démontrées

### Partie 1 — Création
- Création de produits électroniques et alimentaires
- Ajout au catalogue (List + Set + Map)
- Création de clients et de commandes (normale / express)
- Ajout de produits aux commandes

### Partie 2 — Tri & Modification
- Tri par prix croissant
- Tri par nom alphabétique
- Modification du prix d'un produit
- Suppression conditionnelle (produits au-dessus d'un seuil)

### Partie 3 — Statistiques
- Nombre de produits
- Produit le plus cher
- Valeur totale du catalogue
- Total des ventes payées
- Répartition par catégorie

### Partie 4 — Gestion avancée
- Regroupement par catégorie (`groupingBy`)
- Recherche par référence (Map O(1))
- Recherche par mot-clé
- Filtrage par prix maximum
- Vérification d'unicité (Set)
- File d'attente FIFO (Queue)

---

## 👤 Auteur

Projet réalisé dans le cadre du cours de **Programmation Orientée Objet** — iTeam University, AU 2025–2026.
