package cl.ipvg.campofresco;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.Timestamp;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Realización de pedidos: TableLayout + Spinner + ScrollView + Firestore
public class PedidoActivity extends AppCompatActivity {

    private EditText etCliente, etCantidad;
    private Spinner spinnerProducto;
    private Button btnConfirmar;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pedido);

        db = FirebaseFirestore.getInstance();
        etCliente = findViewById(R.id.etCliente);
        etCantidad = findViewById(R.id.etCantidad);
        spinnerProducto = findViewById(R.id.spinnerProducto);
        btnConfirmar = findViewById(R.id.btnConfirmarPedido);

        // Cliente por defecto desde la sesión
        SharedPreferences prefs = getSharedPreferences("sesion", MODE_PRIVATE);
        etCliente.setText(prefs.getString("usuario", ""));

        btnConfirmar.setEnabled(false);
        cargarSpinner();
        btnConfirmar.setOnClickListener(v -> confirmarPedido());
    }

    // Los productos del Spinner vienen de la colección "Productos" de Firestore
    private void cargarSpinner() {
        db.collection("Productos").get()
                .addOnSuccessListener(snapshots -> {
                    List<String> nombres = new ArrayList<>();
                    for (QueryDocumentSnapshot doc : snapshots) {
                        String nombre = doc.getString("nombre");
                        if (nombre != null) nombres.add(nombre);
                    }
                    ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                            android.R.layout.simple_spinner_item, nombres);
                    adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                    spinnerProducto.setAdapter(adapter);
                    btnConfirmar.setEnabled(!nombres.isEmpty());
                    if (nombres.isEmpty()) {
                        Toast.makeText(this, "No hay productos disponibles", Toast.LENGTH_SHORT).show();
                    }
                })
                .addOnFailureListener(e ->
                        Toast.makeText(this, "Error al cargar productos: " + e.getMessage(),
                                Toast.LENGTH_LONG).show());
    }

    private void confirmarPedido() {
        String cliente = etCliente.getText().toString().trim();
        String cantidadStr = etCantidad.getText().toString().trim();

        if (cliente.isEmpty()) { etCliente.setError("Ingrese su nombre"); return; }
        if (cantidadStr.isEmpty()) { etCantidad.setError("Ingrese la cantidad"); return; }
        if (spinnerProducto.getSelectedItem() == null) return;

        int cantidad;
        try {
            cantidad = Integer.parseInt(cantidadStr);
        } catch (NumberFormatException e) {
            etCantidad.setError("Cantidad inválida");
            return;
        }
        if (cantidad <= 0) { etCantidad.setError("Debe ser mayor a 0"); return; }

        String producto = spinnerProducto.getSelectedItem().toString();

        // Coordenadas de retiro guardadas desde el mapa (si existen)
        SharedPreferences prefs = getSharedPreferences("ubicacion", MODE_PRIVATE);
        double lat = Double.longBitsToDouble(prefs.getLong("lat", 0));
        double lng = Double.longBitsToDouble(prefs.getLong("lng", 0));

        Map<String, Object> pedido = new HashMap<>();
        pedido.put("cliente", cliente);
        pedido.put("producto", producto);
        pedido.put("cantidad", cantidad);
        pedido.put("latitud", lat);
        pedido.put("longitud", lng);
        pedido.put("fecha", Timestamp.now());

        btnConfirmar.setEnabled(false);
        db.collection("Pedidos").add(pedido)
                .addOnSuccessListener(ref -> {
                    Toast.makeText(this, "Pedido registrado. Retiro en su ubicación GPS.",
                            Toast.LENGTH_LONG).show();
                    finish();
                })
                .addOnFailureListener(e -> {
                    btnConfirmar.setEnabled(true);
                    Toast.makeText(this, "Error al guardar el pedido: " + e.getMessage(),
                            Toast.LENGTH_LONG).show();
                });
    }
}
