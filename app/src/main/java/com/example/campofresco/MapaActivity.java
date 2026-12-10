package com.example.campofresco;

import android.Manifest;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

// GPS y Mapas: muestra la verdulería y permite marcar el punto de retiro del pedido
public class MapaActivity extends AppCompatActivity implements OnMapReadyCallback {

    private GoogleMap mMap;
    private FusedLocationProviderClient fusedClient;
    private static final int CODIGO_PERMISO = 100;
    // Ubicación de la verdulería Campo Fresco (ejemplo: Santiago Centro)
    private static final LatLng VERDULERIA = new LatLng(-33.4489, -70.6693);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mapa);
        fusedClient = LocationServices.getFusedLocationProviderClient(this);

        SupportMapFragment mapFragment = (SupportMapFragment)
                getSupportFragmentManager().findFragmentById(R.id.map);
        if (mapFragment != null) mapFragment.getMapAsync(this);
    }

    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {
        mMap = googleMap;
        mMap.addMarker(new MarkerOptions().position(VERDULERIA).title("Verdulería Campo Fresco"));
        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(VERDULERIA, 15f));

        // Al mantener presionado, el cliente indica dónde retirará su pedido
        mMap.setOnMapLongClickListener(punto -> {
            mMap.clear();
            mMap.addMarker(new MarkerOptions().position(VERDULERIA).title("Verdulería Campo Fresco"));
            mMap.addMarker(new MarkerOptions().position(punto).title("Punto de retiro de mi pedido"));

            SharedPreferences.Editor e = getSharedPreferences("ubicacion", MODE_PRIVATE).edit();
            e.putLong("lat", Double.doubleToLongBits(punto.latitude));
            e.putLong("lng", Double.doubleToLongBits(punto.longitude));
            e.apply();
            Toast.makeText(this, "Ubicación de retiro guardada", Toast.LENGTH_SHORT).show();
        });

        obtenerMiUbicacion();
    }

    private void obtenerMiUbicacion() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION,
                            Manifest.permission.ACCESS_COARSE_LOCATION}, CODIGO_PERMISO);
            return;
        }
        mMap.setMyLocationEnabled(true);
        fusedClient.getLastLocation().addOnSuccessListener(this, (Location location) -> {
            if (location != null) {
                LatLng yo = new LatLng(location.getLatitude(), location.getLongitude());
                mMap.addMarker(new MarkerOptions().position(yo).title("Usted está aquí"));
            }
        });
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == CODIGO_PERMISO && grantResults.length > 0
                && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            obtenerMiUbicacion();
        }
    }
}
