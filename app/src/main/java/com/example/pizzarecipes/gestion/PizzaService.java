package com.example.pizzarecipes.gestion;

import com.example.pizzarecipes.R;
import com.example.pizzarecipes.donnees.IDataManager;
import com.example.pizzarecipes.modeles.Pizza;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Service de gestion des pizzas (Pattern Singleton)
 * Implémente l'interface IDataManager
 */
public class PizzaService implements IDataManager<Pizza> {

    private static PizzaService instanceUnique;
    private final List<Pizza> cataloguePizzas = new ArrayList<>();

    // Constructeur privé pour le Singleton
    private PizzaService() {
        remplirCatalogue();
    }

    // Méthode pour récupérer l'unique instance du service
    public static PizzaService getInstance() {
        if (instanceUnique == null) instanceUnique = new PizzaService();
        return instanceUnique;
    }

    private void remplirCatalogue() {
        // Pizza 1 (png) - Correction : R.drawable au lieu de R.mipmap
        ajouter(new Pizza("BARBECUED CHICKEN PIZZA", 3.0, R.drawable.pizza1, "35 min",
                "- 2 boneless skinless chicken breast halves...\n- 1 cup barbecue sauce",
                "So fast and so easy with refrigerated pizza crust...",
                "STEP 1: Grill chicken...\nSTEP 2: Divide dough..."));

        // Pizza 2 (jpg)
        ajouter(new Pizza("BRUSCHETTA PIZZA", 5.0, R.drawable.pizza2, "35 min",
                "- 1/2 pound pork sausage\n- 1 prebaked crust",
                "Hearty pizza loaded with Italian flavor!",
                "STEP 1: Cook sausage...\nSTEP 2: Combine tomatoes..."));

        // Pizza 3 (jpg)
        ajouter(new Pizza("SPINACH PIZZA", 2.0, R.drawable.pizza3, "25 min",
                "- alfredo sauce\n- chopped fresh spinach",
                "Tasty and easy way to make a veggie-filled meal!",
                "STEP 1: Prepare dough...\nSTEP 2: Spread Alfredo sauce..."));

        // Pizza 4 (png)
        ajouter(new Pizza("DEEP-DISH SAUSAGE PIZZA", 8.0, R.drawable.pizza4, "45 min",
                "- active dry yeast\n- vegetable oil",
                "Grandma's wonderful pizza recipe.",
                "STEP 1: Dissolve yeast...\nSTEP 2: Saute onion..."));

        // Pizza 5 (png)
        //ajouter(new Pizza("HOMEMADE PIZZA", 4.0, R.drawable.pizza5, "50 min",
              //  "- sugar, water, oil, flour\n- ground beef",
              //  "Hearty main dish with a crisp, golden crust.",
               // "STEP 1: Dissolve yeast...\nSTEP 2: Knead dough..."));

        // Pizza 6 (webp)
        ajouter(new Pizza("PESTO CHICKEN PIZZA", 3.0, R.drawable.pizza6, "50 min",
                "- bread flour\n- pesto sauce",
                "Flavors of chicken and vegetables come through.",
                "STEP 1: Knead dough...\nSTEP 2: Cook chicken..."));

        // Compléter avec d'autres pizzas en réutilisant les drawables
        ajouter(new Pizza("MEXICAN PIZZA", 3.0, R.drawable.pizza1, "30 min", "- beans", "Flavorful.", "Step..."));
        ajouter(new Pizza("BACON PIZZA", 2.0, R.drawable.pizza2, "20 min", "- bacon", "Kid's favorite.", "Step..."));
        ajouter(new Pizza("MARGHERITA", 1.0, R.drawable.pizza3, "30 min", "- basil", "Classic.", "Step..."));
        ajouter(new Pizza("PEPPERONI", 5.0, R.drawable.pizza4, "45 min", "- pepperoni", "Tasty.", "Step..."));
    }

    @Override
    public Pizza ajouter(Pizza p) {
        cataloguePizzas.add(p);
        return p;
    }

    @Override
    public Pizza modifier(Pizza p) {
        for (int i = 0; i < cataloguePizzas.size(); i++) {
            if (cataloguePizzas.get(i).getId() == p.getId()) {
                cataloguePizzas.set(i, p);
                return p;
            }
        }
        return null;
    }

    @Override
    public boolean supprimer(long id) {
        return cataloguePizzas.removeIf(x -> x.getId() == id);
    }

    @Override
    public Pizza chercherParId(long id) {
        for (Pizza p : cataloguePizzas) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    @Override
    public List<Pizza> obtenirTout() {
        return Collections.unmodifiableList(cataloguePizzas);
    }
}