package com.example.pizzarecipes.affichage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.pizzarecipes.R;
import com.example.pizzarecipes.modeles.Pizza;

import java.util.List;

public class PizzaAdapter extends BaseAdapter {

    private List<Pizza> pizzas;
    private LayoutInflater inflater;

    public PizzaAdapter(Context context, List<Pizza> pizzas) {
        this.pizzas = pizzas;
        this.inflater = LayoutInflater.from(context);
    }

    @Override
    public int getCount() {
        return pizzas.size();
    }

    @Override
    public Object getItem(int position) {
        return pizzas.get(position);
    }

    @Override
    public long getItemId(int position) {
        return pizzas.get(position).getId();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.row_pizza, parent, false);
        }

        Pizza currentPizza = pizzas.get(position);

        ImageView img = convertView.findViewById(R.id.imgPizza);
        TextView nom = convertView.findViewById(R.id.tvNom);
        TextView meta = convertView.findViewById(R.id.tvMeta);

        img.setImageResource(currentPizza.getIconeRecette());
        nom.setText(currentPizza.getIntitule());
        meta.setText(currentPizza.getTempsPreparation() + " | " + currentPizza.getTarif() + " $");

        return convertView;
    }
}