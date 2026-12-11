package cl.ipvg.campofresco;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.Timestamp;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

// Muestra los pedidos guardados en Firestore
public class HistorialPedidosActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_historial);

        ListView listView = findViewById(R.id.listHistorial);
        List<String> pedidos = new ArrayList<>();
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, pedidos);
        listView.setAdapter(adapter);

        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault());

        FirebaseFirestore.getInstance().collection("Pedidos")
                .orderBy("fecha", Query.Direction.DESCENDING)
                .get()
                .addOnSuccessListener(snapshots -> {
                    pedidos.clear();
                    int numero = snapshots.size();
                    for (QueryDocumentSnapshot doc : snapshots) {
                        Long cantidad = doc.getLong("cantidad");
                        Timestamp fecha = doc.getTimestamp("fecha");
                        pedidos.add("#" + numero-- + " - " + doc.getString("cliente") + ": "
                                + (cantidad != null ? cantidad : 0) + " x " + doc.getString("producto")
                                + (fecha != null ? " (" + formato.format(fecha.toDate()) + ")" : ""));
                    }
                    adapter.notifyDataSetChanged();
                    if (pedidos.isEmpty()) {
                        Toast.makeText(this, "Aún no hay pedidos", Toast.LENGTH_SHORT).show();
                    }
                })
                .addOnFailureListener(e ->
                        Toast.makeText(this, "Error al cargar historial: " + e.getMessage(),
                                Toast.LENGTH_LONG).show());
    }
}
