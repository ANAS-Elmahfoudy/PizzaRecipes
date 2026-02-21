package com.example.pizzarecipes.modeles;

/**
 * Classe représentant une recette de pizza personnalisée
 * Modifiée pour l'exercice (Architecture et nommage)
 */
public class Pizza {
    // Compteur pour la génération automatique des identifiants
    private static long COMPTEUR_ID = 1;

    private long id;
    private String intitule;      // Nom de la pizza
    private double tarif;        // Prix unitaire
    private int iconeRecette;    // Référence de l'image (R.drawable)
    private String tempsPreparation; // Durée de préparation
    private String listeComposants;  // Ingrédients
    private String resume;       // Description courte
    private String preparation;  // Étapes de fabrication

    // Constructeur par défaut avec auto-incrémentation
    public Pizza() {
        this.id = COMPTEUR_ID++;
    }

    // Constructeur complet pour initialiser tous les attributs
    public Pizza(String intitule, double tarif, int iconeRecette, String tempsPreparation,
                 String listeComposants, String resume, String preparation) {
        this.id = COMPTEUR_ID++;
        this.intitule = intitule;
        this.tarif = tarif;
        this.iconeRecette = iconeRecette;
        this.tempsPreparation = tempsPreparation;
        this.listeComposants = listeComposants;
        this.resume = resume;
        this.preparation = preparation;
    }

    // --- Accesseurs (Getters) et Mutateurs (Setters) ---

    public long getId() { return id; }

    public String getIntitule() { return intitule; }
    public void setIntitule(String intitule) { this.intitule = intitule; }

    public double getTarif() { return tarif; }
    public void setTarif(double tarif) { this.tarif = tarif; }

    public int getIconeRecette() { return iconeRecette; }
    public void setIconeRecette(int iconeRecette) { this.iconeRecette = iconeRecette; }

    public String getTempsPreparation() { return tempsPreparation; }
    public void setTempsPreparation(String tempsPreparation) { this.tempsPreparation = tempsPreparation; }

    public String getListeComposants() { return listeComposants; }
    public void setListeComposants(String listeComposants) { this.listeComposants = listeComposants; }

    public String getResume() { return resume; }
    public void setResume(String resume) { this.resume = resume; }

    public String getPreparation() { return preparation; }
    public void setPreparation(String preparation) { this.preparation = preparation; }

    @Override
    public String toString() {
        return this.intitule + " [ " + this.tarif + " DH ]";
    }
}