package com.example.gemaitch;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class pantallaNuevoReporte extends AppCompatActivity {

    private TextView tvHeaderSubtitle;
    private LinearLayout layoutFormAula, layoutFormTeams;

    // Elementos Formulario Aula
    private Spinner spinnerEdificio, spinnerTipoFallaAula;
    private EditText edtAula, edtDescripcionAula;
    private TextView tvCounterAula;
    private MaterialButton btnEnviarReporteAula;
    private View boxAdjuntarFotoAula;

    // Elementos Formulario Teams
    private Spinner spinnerTipoProblemaTeams;
    private EditText edtMatriculaTeams, edtCorreoTeams, edtTelefonoTeams, edtDescripcionTeams;
    private TextView tvCounterTeams;
    private MaterialButton btnEnviarReporteTeams;
    private View boxAdjuntarFotoTeams;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_pantalla_nuevo_reporte);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initViews();
        setupSpinners();
        setupListeners();

        // Determinar qué formulario mostrar de forma fija según el tipo de reporte seleccionado
        String tipoReporte = getIntent().getStringExtra("TIPO_REPORTE");
        if ("TEAMS".equalsIgnoreCase(tipoReporte)) {
            mostrarFormularioTeams();
        } else {
            mostrarFormularioAula();
        }
    }

    private void initViews() {
        ImageView btnRegresar = findViewById(R.id.btnRegresar);
        if (btnRegresar != null) {
            btnRegresar.setOnClickListener(v -> finish());
        }

        tvHeaderSubtitle = findViewById(R.id.tvHeaderSubtitle);
        layoutFormAula = findViewById(R.id.layoutFormAula);
        layoutFormTeams = findViewById(R.id.layoutFormTeams);

        // Views Aula
        spinnerEdificio = findViewById(R.id.spinnerEdificio);
        spinnerTipoFallaAula = findViewById(R.id.spinnerTipoFallaAula);
        edtAula = findViewById(R.id.edtAula);
        edtDescripcionAula = findViewById(R.id.edtDescripcionAula);
        tvCounterAula = findViewById(R.id.tvCounterAula);
        btnEnviarReporteAula = findViewById(R.id.btnEnviarReporteAula);
        boxAdjuntarFotoAula = findViewById(R.id.boxAdjuntarFotoAula);

        // Views Teams
        spinnerTipoProblemaTeams = findViewById(R.id.spinnerTipoProblemaTeams);
        edtMatriculaTeams = findViewById(R.id.edtMatriculaTeams);
        edtCorreoTeams = findViewById(R.id.edtCorreoTeams);
        edtTelefonoTeams = findViewById(R.id.edtTelefonoTeams);
        edtDescripcionTeams = findViewById(R.id.edtDescripcionTeams);
        tvCounterTeams = findViewById(R.id.tvCounterTeams);
        btnEnviarReporteTeams = findViewById(R.id.btnEnviarReporteTeams);
        boxAdjuntarFotoTeams = findViewById(R.id.boxAdjuntarFotoTeams);
    }

    private void setupSpinners() {
        // Spinner Edificios (B-V excluyendo F, G, H, I, J, K, L, N, O, Q, T, U + R1 y R2)
        ArrayAdapter<CharSequence> adapterEdificios = ArrayAdapter.createFromResource(
                this,
                R.array.edificios_array,
                R.layout.spinner_item
        );
        adapterEdificios.setDropDownViewResource(R.layout.spinner_dropdown_item);
        spinnerEdificio.setAdapter(adapterEdificios);

        // Spinner Tipos de Falla para Aula
        ArrayAdapter<CharSequence> adapterFallasAula = ArrayAdapter.createFromResource(
                this,
                R.array.tipos_falla_aula_array,
                R.layout.spinner_item
        );
        adapterFallasAula.setDropDownViewResource(R.layout.spinner_dropdown_item);
        spinnerTipoFallaAula.setAdapter(adapterFallasAula);

        // Spinner Tipos de Problema para Teams
        ArrayAdapter<CharSequence> adapterProblemasTeams = ArrayAdapter.createFromResource(
                this,
                R.array.tipos_problema_teams_array,
                R.layout.spinner_item
        );
        adapterProblemasTeams.setDropDownViewResource(R.layout.spinner_dropdown_item);
        spinnerTipoProblemaTeams.setAdapter(adapterProblemasTeams);
    }

    private void setupListeners() {
        // Contador de caracteres para descripción de Aula
        edtDescripcionAula.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                int len = s != null ? s.length() : 0;
                tvCounterAula.setText(getString(R.string.caracteres_contador, len));
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        // Contador de caracteres para descripción de Teams
        edtDescripcionTeams.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                int len = s != null ? s.length() : 0;
                tvCounterTeams.setText(getString(R.string.caracteres_contador, len));
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        // Click en adjuntar foto (solo diseño)
        View.OnClickListener fotoClickListener = v ->
                Toast.makeText(pantallaNuevoReporte.this, "Adjuntar foto es solo una vista previa de diseño.", Toast.LENGTH_SHORT).show();

        boxAdjuntarFotoAula.setOnClickListener(fotoClickListener);
        boxAdjuntarFotoTeams.setOnClickListener(fotoClickListener);

        // Envío de reporte de Aula
        btnEnviarReporteAula.setOnClickListener(v -> validarYEnviarAula());

        // Envío de reporte de Teams
        btnEnviarReporteTeams.setOnClickListener(v -> validarYEnviarTeams());
    }

    private void mostrarFormularioAula() {
        if (tvHeaderSubtitle != null) {
            tvHeaderSubtitle.setText("Reporte de Aula");
        }
        layoutFormAula.setVisibility(View.VISIBLE);
        layoutFormTeams.setVisibility(View.GONE);
    }

    private void mostrarFormularioTeams() {
        if (tvHeaderSubtitle != null) {
            tvHeaderSubtitle.setText("Reporte de Cuenta Teams");
        }
        layoutFormAula.setVisibility(View.GONE);
        layoutFormTeams.setVisibility(View.VISIBLE);
    }

    private void validarYEnviarAula() {
        if (spinnerEdificio.getSelectedItemPosition() == 0) {
            Toast.makeText(this, "Por favor selecciona un edificio", Toast.LENGTH_SHORT).show();
            return;
        }

        String aula = edtAula.getText() != null ? edtAula.getText().toString().trim() : "";
        if (aula.isEmpty()) {
            edtAula.setError("Ingresa el aula");
            edtAula.requestFocus();
            return;
        }

        if (spinnerTipoFallaAula.getSelectedItemPosition() == 0) {
            Toast.makeText(this, "Por favor selecciona el tipo de falla", Toast.LENGTH_SHORT).show();
            return;
        }

        String edificio = spinnerEdificio.getSelectedItem().toString();
        String tipoFalla = spinnerTipoFallaAula.getSelectedItem().toString();
        String descripcion = edtDescripcionAula.getText() != null ? edtDescripcionAula.getText().toString().trim() : "";

        String nuevoId = ReporteRepository.generarSiguienteId(this);
        SimpleDateFormat sdf = new SimpleDateFormat("dd MMM, yyyy", new Locale("es", "ES"));
        String fecha = sdf.format(new Date());

        Reporte nuevoReporte = new Reporte(
                nuevoId,
                "AULA",
                tipoFalla,
                edificio + " - Aula " + aula,
                descripcion,
                fecha,
                "Pendiente",
                System.currentTimeMillis()
        );

        ReporteRepository.agregarReporte(this, nuevoReporte);

        Toast.makeText(this, "Reporte de Aula registrado exitosamente", Toast.LENGTH_SHORT).show();

        Intent intent = new Intent(this, pantallaMisReportes.class);
        startActivity(intent);
        finish();
    }

    private void validarYEnviarTeams() {
        if (spinnerTipoProblemaTeams.getSelectedItemPosition() == 0) {
            Toast.makeText(this, "Por favor selecciona el tipo de problema", Toast.LENGTH_SHORT).show();
            return;
        }

        String matricula = edtMatriculaTeams.getText() != null ? edtMatriculaTeams.getText().toString().trim() : "";
        if (matricula.isEmpty()) {
            edtMatriculaTeams.setError("Ingresa tu matrícula");
            edtMatriculaTeams.requestFocus();
            return;
        }

        String correo = edtCorreoTeams.getText() != null ? edtCorreoTeams.getText().toString().trim() : "";
        if (correo.isEmpty()) {
            edtCorreoTeams.setError("Ingresa el correo afectado");
            edtCorreoTeams.requestFocus();
            return;
        }

        String telefono = edtTelefonoTeams.getText() != null ? edtTelefonoTeams.getText().toString().trim() : "";
        if (telefono.length() < 10) {
            edtTelefonoTeams.setError("Ingresa un número telefónico válido (10 dígitos)");
            edtTelefonoTeams.requestFocus();
            return;
        }

        String tipoProblema = spinnerTipoProblemaTeams.getSelectedItem().toString();
        String descripcion = edtDescripcionTeams.getText() != null ? edtDescripcionTeams.getText().toString().trim() : "";

        String nuevoId = ReporteRepository.generarSiguienteId(this);
        SimpleDateFormat sdf = new SimpleDateFormat("dd MMM, yyyy", new Locale("es", "ES"));
        String fecha = sdf.format(new Date());

        Reporte nuevoReporte = new Reporte(
                nuevoId,
                "TEAMS",
                tipoProblema,
                "Matrícula: " + matricula,
                descripcion,
                fecha,
                "Pendiente",
                System.currentTimeMillis()
        );

        ReporteRepository.agregarReporte(this, nuevoReporte);

        Toast.makeText(this, "Reporte de Cuenta Teams registrado exitosamente", Toast.LENGTH_SHORT).show();

        Intent intent = new Intent(this, pantallaMisReportes.class);
        startActivity(intent);
        finish();
    }
}
