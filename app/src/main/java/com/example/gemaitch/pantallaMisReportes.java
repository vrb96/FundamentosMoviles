package com.example.gemaitch;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class pantallaMisReportes extends AppCompatActivity {

    private Spinner spinnerSemestre;
    private TextView tvTotalReportes;
    private RecyclerView rvReportes;
    private LinearLayout layoutSinReportes;
    private ReporteAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_pantalla_mis_reportes);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initViews();
        setupSpinner();
        cargarReportes();
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarReportes();
    }

    private void initViews() {
        ImageView btnRegresar = findViewById(R.id.btnRegresar);
        if (btnRegresar != null) {
            btnRegresar.setOnClickListener(v -> finish());
        }

        spinnerSemestre = findViewById(R.id.spinnerSemestre);
        tvTotalReportes = findViewById(R.id.tvTotalReportes);
        rvReportes = findViewById(R.id.rvReportes);
        layoutSinReportes = findViewById(R.id.layoutSinReportes);

        rvReportes.setLayoutManager(new LinearLayoutManager(this));
    }

    private void setupSpinner() {
        ArrayAdapter<CharSequence> adapterSemestre = ArrayAdapter.createFromResource(
                this,
                R.array.semestres_array,
                R.layout.spinner_item
        );
        adapterSemestre.setDropDownViewResource(R.layout.spinner_dropdown_item);
        spinnerSemestre.setAdapter(adapterSemestre);
    }

    private void cargarReportes() {
        List<Reporte> lista = ReporteRepository.getReportes(this);

        if (lista.isEmpty()) {
            rvReportes.setVisibility(View.GONE);
            layoutSinReportes.setVisibility(View.VISIBLE);
            tvTotalReportes.setText(getString(R.string.total_reportes, 0));
        } else {
            rvReportes.setVisibility(View.VISIBLE);
            layoutSinReportes.setVisibility(View.GONE);
            String textoTotal = lista.size() == 1 ? getString(R.string.un_reporte) : getString(R.string.total_reportes, lista.size());
            tvTotalReportes.setText(textoTotal);

            if (adapter == null) {
                adapter = new ReporteAdapter(lista);
                rvReportes.setAdapter(adapter);
            } else {
                adapter.actualizarLista(lista);
            }
        }
    }
}
