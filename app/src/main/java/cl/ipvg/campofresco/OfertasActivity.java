package cl.ipvg.campofresco;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

// Muestra ofertas y productos desde Firebase Firestore
public class OfertasActivity extends AppCompatActivity {

    private List<Producto> listaProductos;
    private ProductoAdapter adapter;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ofertas);

        RecyclerView recycler = findViewById(R.id.recyclerOfertas);
        recycler.setLayoutManager(new LinearLayoutManager(this));

        listaProductos = new ArrayList<>();
        adapter = new ProductoAdapter(listaProductos);
        recycler.setAdapter(adapter);

        db = FirebaseFirestore.getInstance();
        cargarOfertasDesdeFirestore();
    }

    private void cargarOfertasDesdeFirestore() {
        db.collection("Productos")
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    listaProductos.clear();
                    int contadorId = 1;

                    for (QueryDocumentSnapshot doc : queryDocumentSnapshots) {
                        int id = doc.getLong("id") != null
                                ? doc.getLong("id").intValue()
                                : contadorId++;
                        String nombre = doc.getString("nombre");
                        double precio = doc.getDouble("precio") != null
                                ? doc.getDouble("precio")
                                : 0.0;
                        double precioOferta = doc.getDouble("precioOferta") != null
                                ? doc.getDouble("precioOferta")
                                : 0.0;

                        // La imagen se busca en res/drawable con el nombre del campo "imagen"
                        // (o con el nombre del producto si no existe). Ej: tomate.png
                        String claveImagen = doc.getString("imagen");
                        if (claveImagen == null || claveImagen.trim().isEmpty()) claveImagen = nombre;
                        int imagenResId = obtenerImagen(claveImagen);

                        listaProductos.add(new Producto(id, nombre, precio, precioOferta, imagenResId));
                    }

                    adapter.notifyDataSetChanged();
                })
                .addOnFailureListener(e ->
                        Toast.makeText(this, "Error al cargar ofertas: " + e.getMessage(), Toast.LENGTH_LONG).show()
                );
    }

    // Devuelve el drawable con ese nombre, o un ícono por defecto si no existe
    private int obtenerImagen(String clave) {
        if (clave == null) return android.R.drawable.ic_menu_gallery;
        String nombreRecurso = java.text.Normalizer.normalize(clave.trim().toLowerCase(), java.text.Normalizer.Form.NFD)
                .replaceAll("[^a-z0-9_]", "");
        int resId = getResources().getIdentifier(nombreRecurso, "drawable", getPackageName());
        return resId != 0 ? resId : android.R.drawable.ic_menu_gallery;
    }
}
