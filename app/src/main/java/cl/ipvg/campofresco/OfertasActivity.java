package com.example.campofresco;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

// Muestra ofertas y productos en un RecyclerView con CardViews
public class OfertasActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ofertas);

        RecyclerView recycler = findViewById(R.id.recyclerOfertas);
        recycler.setLayoutManager(new LinearLayoutManager(this));

        DBHelper db = new DBHelper(this);
        recycler.setAdapter(new ProductoAdapter(db.obtenerProductos()));
    }
}
