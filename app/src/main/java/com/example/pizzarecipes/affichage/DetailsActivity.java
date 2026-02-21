package com.example.pizzarecipes.affichage;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.pizzarecipes.R;
import com.example.pizzarecipes.modeles.Pizza;
import com.example.pizzarecipes.gestion.PizzaService;

public class DetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);

        // Activer s-sahm f l-bar l-foq
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        long pizzaId = getIntent().getLongExtra("PIZZA_ID", -1);
        Pizza pizza = PizzaService.getInstance().chercherParId(pizzaId);

        if (pizza != null) {
            ((ImageView) findViewById(R.id.img_details)).setImageResource(pizza.getIconeRecette());
            ((TextView) findViewById(R.id.txt_nom_details)).setText(pizza.getIntitule());
            ((TextView) findViewById(R.id.txt_desc_details)).setText(pizza.getPreparation());
        }
    }

    // Had l-methode hiya li kat-khlli s-sahm i-khdem mli t-cliqui 3lih
    @Override
    public boolean onSupportNavigateUp() {
        finish(); // Kat-ssed l-page dyal details u kat-rj3ek l-MainActivity
        return true;
    }
}