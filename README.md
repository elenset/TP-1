# TP 1 - Programmation Orientée Objet Java

Ce projet contient la solution complète du TP 1 sur la Programmation Orientée Objet en Java, comprenant 7 exercices couvrant les concepts fondamentaux de l'OOP.

## Structure du Projet

```
TP 1/
├── src/
│   ├── exercice1/          # Gestion de comptes bancaires
│   ├── exercice2/          # Système de bibliothèque avec héritage
│   ├── exercice3/          # Hiérarchie de véhicules
│   ├── exercice4/          # Classes abstraites - Employés
│   ├── exercice5/          # Classes abstraites - Figures géométriques
│   ├── exercice6/          # Interfaces - Système d'emprunt
│   └── exercice7/          # Polymorphisme - Système de paiement
└── README.md
```

## Exercices Réalisés

### Exercice 1 : Gestion de Comptes Bancaires
**Fichiers :** `Compte.java`, `TestCompte.java`

Implémentation d'une classe `Compte` avec :
- Attributs : numéro, solde, nombre de comptes (statique)
- Méthodes : déposer, retirer, affichage des informations
- Gestion des erreurs de retrait

**Concepts abordés :** Encapsulation, attributs statiques, constructeurs

### Exercice 2 : Système de Bibliothèque
**Fichiers :** `Personne.java`, `Adherent.java`, `Auteur.java`, `Livre.java`, `TestBibliotheque.java`

Hiérarchie de classes basée sur le diagramme UML fourni :
- Classe mère `Personne` avec attributs de base
- Classes filles `Adherent` et `Auteur` avec numéros spécifiques
- Classe `Livre` avec association vers `Auteur`

**Concepts abordés :** Héritage, redéfinition de méthodes, association entre classes

### Exercice 3 : Hiérarchie de Véhicules
**Fichiers :** `Vehicule.java`, `Voiture.java`, `Moto.java`, `Avion.java`, `TestVehicules.java`

Système de véhicules avec :
- Classe de base `Vehicule`
- Sous-classes spécialisées avec attributs spécifiques
- Redéfinition de méthodes `emettreSon()` et `afficherInformations()`

**Concepts abordés :** Héritage, polymorphisme, redéfinition de méthodes

### Exercice 4 : Gestion d'Employés (Classes Abstraites)
**Fichiers :** `Employe.java`, `Ingenieur.java`, `Manager.java`, `TestEmployes.java`

Système de gestion salariale avec :
- Classe abstraite `Employe` avec méthode abstraite `calculerSalaire()`
- Implémentations spécifiques pour `Ingenieur` (+15%) et `Manager` (+20%)
- Demonstration du polymorphisme

**Concepts abordés :** Classes abstraites, méthodes abstraites, polymorphisme

### Exercice 5 : Figures Géométriques (Classes Abstraites)
**Fichiers :** `Figure.java`, `Cercle.java`, `Rectangle.java`, `Triangle.java`, `TestFigures.java`

Calcul d'aires et périmètres pour différentes figures :
- Classe abstraite `Figure` avec méthodes abstraites
- Implémentations pour cercle (π×r²), rectangle (L×l), triangle (formule de Héron)
- Utilisation du polymorphisme pour traitement uniforme

**Concepts abordés :** Classes abstraites, formules mathématiques, polymorphisme

### Exercice 6 : Système d'Emprunt (Interfaces)
**Fichiers :** `Empruntable.java`, `Livre.java`, `DVD.java`, `Utilisateur.java`, `GestionBibliothequeApp.java`

Système d'emprunt générique avec :
- Interface `Empruntable` définissant le contrat d'emprunt
- Implémentations pour `Livre` et `DVD`
- Classe `Utilisateur` utilisant le polymorphisme d'interface
- Gestion des états d'emprunt

**Concepts abordés :** Interfaces, implémentation d'interfaces, polymorphisme d'interface

### Exercice 7 : Système de Paiement (Polymorphisme)
**Fichiers :** `Paiement.java`, `CarteCredit.java`, `PayPal.java`, `Commande.java`, `GestionPaiementApp.java`

Application e-commerce avec :
- Classe de base `Paiement`
- Implémentations spécifiques `CarteCredit` et `PayPal`
- Classe `Commande` utilisant le polymorphisme
- Traitement uniforme de différents moyens de paiement

**Concepts abordés :** Polymorphisme, héritage, encapsulation

## Comment Exécuter

### Prérequis
- Java JDK 8 ou supérieur
- IDE Java (Eclipse, IntelliJ IDEA, VSCode) ou terminal

### Compilation et Exécution

#### Via Terminal
```bash
# Se placer dans le répertoire src
cd src

# Compiler un exercice (exemple : exercice 1)
javac exercice1/*.java

# Exécuter le test
java exercice1.TestCompte
```

#### Via IDE
1. Importer le projet dans votre IDE
2. Naviguer vers le package souhaité
3. Exécuter la classe de test correspondante

### Tests Disponibles
- `exercice1.TestCompte` - Test des comptes bancaires
- `exercice2.TestBibliotheque` - Test du système bibliothèque
- `exercice3.TestVehicules` - Test des véhicules
- `exercice4.TestEmployes` - Test de la gestion employés
- `exercice5.TestFigures` - Test des figures géométriques
- `exercice6.GestionBibliothequeApp` - Test du système d'emprunt
- `exercice7.GestionPaiementApp` - Test du système de paiement

## Concepts OOP Démontrés

1. **Encapsulation** : Utilisation de modificateurs d'accès (private, protected, public)
2. **Héritage** : Création de hiérarchies de classes avec `extends`
3. **Polymorphisme** : Utilisation de références de classe parent pour objets enfants
4. **Classes Abstraites** : Définition de contrats avec implémentations partielles
5. **Interfaces** : Définition de contrats purs avec `implements`
6. **Redéfinition de Méthodes** : Utilisation de `@Override`
7. **Attributs Statiques** : Comptage d'instances avec `static`

## Résultats Attendus

Chaque test produit une sortie formatée montrant :
- Le fonctionnement correct des méthodes implémentées
- La démonstration des concepts OOP
- La gestion des cas d'erreur (retrait insuffisant, emprunt déjà effectué, etc.)
- L'utilisation du polymorphisme pour traiter uniformément différents types d'objets

## Notes Techniques

- Tous les commentaires sont en français
- Respect des conventions de nommage Java
- Gestion appropriée des exceptions et cas limites
- Code bien structuré et documenté
- Tests complets pour chaque fonctionnalité

---
*Projet réalisé dans le cadre du cours de Programmation Orientée Objet*