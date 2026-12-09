package com.example.gemaitch;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class pantallaLogin extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_pantalla_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Botón Iniciar Sesión -> abre MainActivity y cierra Login para que no regrese con el botón "Atrás"
        findViewById(R.id.btnIniciarSesion).setOnClickListener(v -> {
            Intent intent = new Intent(pantallaLogin.this, MainActivity.class);
            startActivity(intent);
            finish();
        });

// Texto Registrarse -> abre pantallaCrearCuenta
        findViewById(R.id.tvRegistrarse).setOnClickListener(v -> {
            Intent intent = new Intent(pantallaLogin.this, pantallaCrearCuenta.class);
            startActivity(intent);
        });

    }
}