package com.example.gemaitch;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private TextView tvCantPendientes, tvCantAtendidos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tvCantPendientes = findViewById(R.id.tvCantPendientes);
        tvCantAtendidos = findViewById(R.id.tvCantAtendidos);

        // Botón "Reportar Aula"
        View btnReportarAula = findViewById(R.id.btnReportarAula);
        if (btnReportarAula != null) {
            btnReportarAula.setOnClickListener(v -> {
                Intent intent = new Intent(MainActivity.this, pantallaNuevoReporte.class);
                intent.putExtra("TIPO_REPORTE", "AULA");
                startActivity(intent);
            });
        }

        // Botón "Cuenta Teams"
        View btnCuentaTeams = findViewById(R.id.btnCuentaTeams);
        if (btnCuentaTeams != null) {
            btnCuentaTeams.setOnClickListener(v -> {
                Intent intent = new Intent(MainActivity.this, pantallaNuevoReporte.class);
                intent.putExtra("TIPO_REPORTE", "TEAMS");
                startActivity(intent);
            });
        }

        // Botón "Mis Reportes"
        View btnMisReportes = findViewById(R.id.btnMisReportes);
        if (btnMisReportes != null) {
            btnMisReportes.setOnClickListener(v -> {
                Intent intent = new Intent(MainActivity.this, pantallaMisReportes.class);
                startActivity(intent);
            });
        }

        // Clics en tarjetas de resumen "Pendientes" y "Atendidos"
        View cardPendientes = findViewById(R.id.cardPendientes);
        if (cardPendientes != null) {
            cardPendientes.setOnClickListener(v -> {
                Intent intent = new Intent(MainActivity.this, pantallaMisReportes.class);
                startActivity(intent);
            });
        }

        View cardAtendidos = findViewById(R.id.cardAtendidos);
        if (cardAtendidos != null) {
            cardAtendidos.setOnClickListener(v -> {
                Intent intent = new Intent(MainActivity.this, pantallaMisReportes.class);
                startActivity(intent);
            });
        }

        View cardAvatar = findViewById(R.id.cardAvatar);
        if (cardAvatar != null) {
            cardAvatar.setOnClickListener(v -> {
                Intent intent = new Intent(MainActivity.this, pantallaAjustes.class);
                startActivity(intent);
            });
        }

        actualizarContadores();
    }

    @Override
    protected void onResume() {
        super.onResume();
        actualizarContadores();
    }

    private void actualizarContadores() {
        if (tvCantPendientes != null) {
            tvCantPendientes.setText(String.valueOf(ReporteRepository.getConteoPendientes(this)));
        }
        if (tvCantAtendidos != null) {
            tvCantAtendidos.setText(String.valueOf(ReporteRepository.getConteoAtendidos(this)));
        }
    }
}
