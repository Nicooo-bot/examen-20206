package com.example.campofresco;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

// Realización de pedidos: TableLayout + Spinner + ScrollView + SQLite
public class PedidoActivity extends AppCompatActivity {

    private EditText etCliente, etCantidad;
    private Spinner spinnerProducto;
    private DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pedido);

        db = new DBHelper(this);
        etCliente = findViewById(R.id.etCliente);
        etCantidad = findViewById(R.id.etCantidad);
        spinnerProducto = findViewById(R.id.spinnerProducto);
        Button btnConfirmar = findViewById(R.id.btnConfirmarPedido);

        cargarSpinner();

        // Cliente por defecto desde la sesión
        SharedPreferences prefs = getSharedPreferences("sesion", MODE_PRIVATE);
        etCliente.setText(prefs.getString("usuario", ""));

        btnConfirmar.setOnClickListener(v -> confirmarPedido());
    }

    private void cargarSpinner() {
        List<Producto> productos = db.obtenerProductos();
        List<String> nombres = new ArrayList<>();
        for (Producto p : productos) nombres.add(p.getNombre());
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, nombres);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerProducto.setAdapter(adapter);
    }

    private void confirmarPedido() {
        String cliente = etCliente.getText().toString().trim();
        String cantidadStr = etCantidad.getText().toString().trim();

        if (cliente.isEmpty()) { etCliente.setError("Ingrese su nombre"); return; }
        if (cantidadStr.isEmpty()) { etCantidad.setError("Ingrese la cantidad"); return; }

        int cantidad = Integer.parseInt(cantidadStr);
        String producto = spinnerProducto.getSelectedItem().toString();

        // Coordenadas de retiro guardadas desde el mapa (si existen)
        SharedPreferences prefs = getSharedPreferences("ubicacion", MODE_PRIVATE);
        double lat = Double.longBitsToDouble(prefs.getLong("lat", 0));
        double lng = Double.longBitsToDouble(prefs.getLong("lng", 0));

        long id = db.guardarPedido(cliente, producto, cantidad, lat, lng);
        if (id > 0) {
            Toast.makeText(this, "Pedido #" + id + " registrado. Retiro en su ubicación GPS.",
                    Toast.LENGTH_LONG).show();
            finish();
        } else {
            Toast.makeText(this, "Error al guardar el pedido", Toast.LENGTH_SHORT).show();
        }
    }
}
