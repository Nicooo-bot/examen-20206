package com.example.campofresco;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

// Muestra los pedidos guardados en la base de datos SQLite
public class HistorialPedidosActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_historial);

        ListView listView = findViewById(R.id.listHistorial);
        DBHelper db = new DBHelper(this);
        Cursor c = db.obtenerPedidos();

        List<String> pedidos = new ArrayList<>();
        while (c.moveToNext()) {
            pedidos.add("#" + c.getInt(0) + " - " + c.getString(1) + ": "
                    + c.getInt(3) + " x " + c.getString(2) + " (" + c.getString(4) + ")");
        }
        c.close();

        listView.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, pedidos));
    }
}
