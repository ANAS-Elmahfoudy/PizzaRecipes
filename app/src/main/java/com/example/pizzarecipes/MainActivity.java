package com.example.pizzarecipes;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;


import com.example.pizzarecipes.R;
import com.example.pizzarecipes.affichage.PizzaAdapter;
import com.example.pizzarecipes.gestion.PizzaService;
import com.example.pizzarecipes.modeles.Pizza;
import com.example.pizzarecipes.affichage.DetailsActivity;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ListView lv;
    private PizzaAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);


        lv = findViewById(R.id.lvPizzas);


        List<Pizza> pizzas = PizzaService.getInstance().obtenirTout();


        adapter = new PizzaAdapter(this, pizzas);
        lv.setAdapter(adapter);

               lv.setOnItemClickListener((parent, view, position, id) -> {

            Pizza pizzaSelectionnee = (Pizza) adapter.getItem(position);


            Intent intent = new Intent(MainActivity.this, DetailsActivity.class);


            intent.putExtra("PIZZA_ID", pizzaSelectionnee.getId());

            startActivity(intent);
        });
    }
}