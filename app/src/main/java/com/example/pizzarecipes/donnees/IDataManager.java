package com.example.pizzarecipes.donnees;

import java.util.List;

/**
 * Interface générique définissant les opérations de base sur les données
 * @param <T> Le type d'entité manipulée (ex: Pizza)
 */
public interface IDataManager<T> {

    // Ajouter une nouvelle entrée
    T ajouter(T objet);

    // Mettre à jour les informations d'un élément existant
    T modifier(T objet);

    // Supprimer un élément via son identifiant unique
    boolean supprimer(long identifiant);

    // Rechercher un élément spécifique par son ID
    T chercherParId(long identifiant);

    // Récupérer la liste complète des éléments
    List<T> obtenirTout();
}