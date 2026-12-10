package com.example.campofresco;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

// Pantalla de inicio de sesión (elementos de seguridad)
public class LoginActivity extends AppCompatActivity {

    private EditText etUsuario, etPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etUsuario = findViewById(R.id.etUsuario);
        etPassword = findViewById(R.id.etPassword);
        Button btnIngresar = findViewById(R.id.btnIngresar);

        // Si ya existe sesión activa, ir directo al menú
        SharedPreferences prefs = getSharedPreferences("sesion", MODE_PRIVATE);
        if (prefs.getBoolean("logueado", false)) {
            startActivity(new Intent(this, MainActivity.class));
            finish();
            return;
        }

        btnIngresar.setOnClickListener(v -> validarLogin());
    }

    private void validarLogin() {
        String usuario = etUsuario.getText().toString().trim();
        String pass = etPassword.getText().toString().trim();

        // Validación de campos vacíos
        if (TextUtils.isEmpty(usuario)) {
            etUsuario.setError("Ingrese su usuario");
            return;
        }
        if (TextUtils.isEmpty(pass)) {
            etPassword.setError("Ingrese su contraseña");
            return;
        }
        // Validación de credenciales (usuario demo)
        if (usuario.equals("cliente") && pass.equals("campo123")) {
            SharedPreferences.Editor e = getSharedPreferences("sesion", MODE_PRIVATE).edit();
            e.putBoolean("logueado", true);
            e.putString("usuario", usuario);
            e.apply();
            startActivity(new Intent(this, MainActivity.class));
            finish();
        } else {
            Toast.makeText(this, "Credenciales incorrectas", Toast.LENGTH_SHORT).show();
        }
    }
}
