package com.example.campofresco;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

// Activity de inicio: menú principal de Campo Fresco
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView tvBienvenida = findViewById(R.id.tvBienvenida);
        Button btnOfertas = findViewById(R.id.btnOfertas);
        Button btnPedido = findViewById(R.id.btnPedido);
        Button btnMapa = findViewById(R.id.btnMapa);
        Button btnSensores = findViewById(R.id.btnSensores);
        Button btnHistorial = findViewById(R.id.btnHistorial);
        Button btnSalir = findViewById(R.id.btnSalir);

        // Personalizar saludo con el usuario de la sesión
        SharedPreferences prefs = getSharedPreferences("sesion", MODE_PRIVATE);
        String usuario = prefs.getString("usuario", "cliente");
        tvBienvenida.setText("¡Bienvenido a Campo Fresco, " + usuario + "!");

        btnOfertas.setOnClickListener(v -> startActivity(new Intent(this, OfertasActivity.class)));
        btnPedido.setOnClickListener(v -> startActivity(new Intent(this, PedidoActivity.class)));
        btnMapa.setOnClickListener(v -> startActivity(new Intent(this, MapaActivity.class)));
        btnSensores.setOnClickListener(v -> startActivity(new Intent(this, SensoresActivity.class)));
        btnHistorial.setOnClickListener(v -> startActivity(new Intent(this, HistorialPedidosActivity.class)));
        btnSalir.setOnClickListener(v -> cerrarSesion());
    }

    private void cerrarSesion() {
        getSharedPreferences("sesion", MODE_PRIVATE).edit().clear().apply();
        Toast.makeText(this, "Sesión cerrada", Toast.LENGTH_SHORT).show();
        startActivity(new Intent(this, LoginActivity.class));
        finish();
    }
}
