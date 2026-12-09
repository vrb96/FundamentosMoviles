package com.example.gemaitch;

import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.materialswitch.MaterialSwitch;

public class pantallaAjustes extends AppCompatActivity {

    private static final String PREFS_AJUSTES = "gemaitch_ajustes_prefs";
    private static final String KEY_TEMA = "key_tema_seleccionado";
    private static final String KEY_COLOR_FONDO = "key_color_fondo";
    private static final String KEY_SIN_IMAGENES = "key_modo_sin_imagenes";

    private ScrollView mainScroll;
    private ImageView btnRegresar;
    private MaterialCardView btnCambiarFoto;
    private MaterialButton btnElegirGaleria;
    private MaterialSwitch switchSinImagenes;

    // Contenedores y tarjetas de Tema Predefinido
    private LinearLayout opcionTemaAzul, opcionTemaOscuro, opcionTemaClaro, opcionTemaContraste;
    private MaterialCardView cardTemaAzul, cardTemaOscuro, cardTemaClaro, cardTemaContraste;
    private MaterialCardView checkTemaAzul, checkTemaOscuro, checkTemaClaro;

    // Círculos de Fondo Personalizado
    private MaterialCardView colorDefault, colorAzulPastel, colorVerdePastel, colorDuraznoPastel, colorLilaPastel;
    private ImageView checkColorDefault, checkColorAzul, checkColorVerde, checkColorDurazno, checkColorLila;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_pantalla_ajustes);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initViews();
        cargarPreferencias();
        setupListeners();
    }

    private void initViews() {
        mainScroll = findViewById(R.id.main);
        btnRegresar = findViewById(R.id.btnRegresar);
        btnCambiarFoto = findViewById(R.id.btnCambiarFoto);
        btnElegirGaleria = findViewById(R.id.btnElegirGaleria);
        switchSinImagenes = findViewById(R.id.switchSinImagenes);

        // Temas
        opcionTemaAzul = findViewById(R.id.opcionTemaAzul);
        opcionTemaOscuro = findViewById(R.id.opcionTemaOscuro);
        opcionTemaClaro = findViewById(R.id.opcionTemaClaro);
        opcionTemaContraste = findViewById(R.id.opcionTemaContraste);

        cardTemaAzul = findViewById(R.id.cardTemaAzul);
        cardTemaOscuro = findViewById(R.id.cardTemaOscuro);
        cardTemaClaro = findViewById(R.id.cardTemaClaro);
        cardTemaContraste = findViewById(R.id.cardTemaContraste);

        checkTemaAzul = findViewById(R.id.checkTemaAzul);
        checkTemaOscuro = findViewById(R.id.checkTemaOscuro);
        checkTemaClaro = findViewById(R.id.checkTemaClaro);

        // Colores de fondo
        colorDefault = findViewById(R.id.colorDefault);
        colorAzulPastel = findViewById(R.id.colorAzulPastel);
        colorVerdePastel = findViewById(R.id.colorVerdePastel);
        colorDuraznoPastel = findViewById(R.id.colorDuraznoPastel);
        colorLilaPastel = findViewById(R.id.colorLilaPastel);

        checkColorDefault = findViewById(R.id.checkColorDefault);
        checkColorAzul = findViewById(R.id.checkColorAzul);
        checkColorVerde = findViewById(R.id.checkColorVerde);
        checkColorDurazno = findViewById(R.id.checkColorDurazno);
        checkColorLila = findViewById(R.id.checkColorLila);
    }

    private void setupListeners() {
        // Regresar a la pantalla anterior
        if (btnRegresar != null) {
            btnRegresar.setOnClickListener(v -> finish());
        }

        // Selección de temas predefinidos
        opcionTemaAzul.setOnClickListener(v -> seleccionarTema("AZUL"));
        opcionTemaOscuro.setOnClickListener(v -> seleccionarTema("OSCURO"));
        opcionTemaClaro.setOnClickListener(v -> seleccionarTema("CLARO"));
        opcionTemaContraste.setOnClickListener(v -> seleccionarTema("CONTRASTE"));

        // Selección de colores pastel de fondo
        colorDefault.setOnClickListener(v -> seleccionarColorFondo("DEFAULT"));
        colorAzulPastel.setOnClickListener(v -> seleccionarColorFondo("AZUL_PASTEL"));
        colorVerdePastel.setOnClickListener(v -> seleccionarColorFondo("VERDE_PASTEL"));
        colorDuraznoPastel.setOnClickListener(v -> seleccionarColorFondo("DURAZNO_PASTEL"));
        colorLilaPastel.setOnClickListener(v -> seleccionarColorFondo("LILA_PASTEL"));

        // Botones de foto y galería (vista previa de diseño)
        btnCambiarFoto.setOnClickListener(v ->
                Toast.makeText(this, "Cámara para foto de perfil (vista previa)", Toast.LENGTH_SHORT).show()
        );

        btnElegirGaleria.setOnClickListener(v ->
                Toast.makeText(this, "Seleccionar fondo desde galería (vista previa)", Toast.LENGTH_SHORT).show()
        );

        // Switch Modo sin imágenes
        switchSinImagenes.setOnCheckedChangeListener((buttonView, isChecked) -> {
            SharedPreferences prefs = getSharedPreferences(PREFS_AJUSTES, MODE_PRIVATE);
            prefs.edit().putBoolean(KEY_SIN_IMAGENES, isChecked).apply();
            String msg = isChecked ? "Modo sin imágenes activado" : "Modo sin imágenes desactivado";
            Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
        });
    }

    private void seleccionarTema(String tema) {
        int colorPrimary = ContextCompat.getColor(this, R.color.md_theme_primary);
        int colorOutline = ContextCompat.getColor(this, R.color.md_theme_outlineVariant);

        // Reiniciar bordes y checks
        cardTemaAzul.setStrokeColor(colorOutline);
        cardTemaAzul.setStrokeWidth(dpToPx(1));
        checkTemaAzul.setVisibility(View.GONE);

        cardTemaOscuro.setStrokeColor(colorOutline);
        cardTemaOscuro.setStrokeWidth(dpToPx(1));
        checkTemaOscuro.setVisibility(View.GONE);

        cardTemaClaro.setStrokeColor(colorOutline);
        cardTemaClaro.setStrokeWidth(dpToPx(1));
        checkTemaClaro.setVisibility(View.GONE);

        cardTemaContraste.setStrokeColor(Color.parseColor("#111827"));
        cardTemaContraste.setStrokeWidth(dpToPx(1));

        // Activar el seleccionado
        switch (tema) {
            case "OSCURO":
                cardTemaOscuro.setStrokeColor(colorPrimary);
                cardTemaOscuro.setStrokeWidth(dpToPx(2));
                checkTemaOscuro.setVisibility(View.VISIBLE);
                break;
            case "CLARO":
                cardTemaClaro.setStrokeColor(colorPrimary);
                cardTemaClaro.setStrokeWidth(dpToPx(2));
                checkTemaClaro.setVisibility(View.VISIBLE);
                break;
            case "CONTRASTE":
                cardTemaContraste.setStrokeColor(colorPrimary);
                cardTemaContraste.setStrokeWidth(dpToPx(3));
                break;
            case "AZUL":
            default:
                cardTemaAzul.setStrokeColor(colorPrimary);
                cardTemaAzul.setStrokeWidth(dpToPx(2));
                checkTemaAzul.setVisibility(View.VISIBLE);
                break;
        }

        SharedPreferences prefs = getSharedPreferences(PREFS_AJUSTES, MODE_PRIVATE);
        prefs.edit().putString(KEY_TEMA, tema).apply();
    }

    private void seleccionarColorFondo(String colorKey) {
        int colorPrimary = ContextCompat.getColor(this, R.color.md_theme_primary);
        int colorOutline = ContextCompat.getColor(this, R.color.md_theme_outlineVariant);

        // Reiniciar círculos
        MaterialCardView[] cards = {colorDefault, colorAzulPastel, colorVerdePastel, colorDuraznoPastel, colorLilaPastel};
        ImageView[] checks = {checkColorDefault, checkColorAzul, checkColorVerde, checkColorDurazno, checkColorLila};

        for (int i = 0; i < cards.length; i++) {
            cards[i].setStrokeColor(colorOutline);
            cards[i].setStrokeWidth(dpToPx(1));
            checks[i].setVisibility(View.GONE);
        }

        // Aplicar selección y cambiar fondo en vivo
        switch (colorKey) {
            case "AZUL_PASTEL":
                colorAzulPastel.setStrokeColor(colorPrimary);
                colorAzulPastel.setStrokeWidth(dpToPx(2));
                checkColorAzul.setVisibility(View.VISIBLE);
                mainScroll.setBackgroundColor(Color.parseColor("#D6E4FF"));
                break;
            case "VERDE_PASTEL":
                colorVerdePastel.setStrokeColor(colorPrimary);
                colorVerdePastel.setStrokeWidth(dpToPx(2));
                checkColorVerde.setVisibility(View.VISIBLE);
                mainScroll.setBackgroundColor(Color.parseColor("#D8E8D5"));
                break;
            case "DURAZNO_PASTEL":
                colorDuraznoPastel.setStrokeColor(colorPrimary);
                colorDuraznoPastel.setStrokeWidth(dpToPx(2));
                checkColorDurazno.setVisibility(View.VISIBLE);
                mainScroll.setBackgroundColor(Color.parseColor("#F5E1D3"));
                break;
            case "LILA_PASTEL":
                colorLilaPastel.setStrokeColor(colorPrimary);
                colorLilaPastel.setStrokeWidth(dpToPx(2));
                checkColorLila.setVisibility(View.VISIBLE);
                mainScroll.setBackgroundColor(Color.parseColor("#E6D9F2"));
                break;
            case "DEFAULT":
            default:
                colorDefault.setStrokeColor(colorPrimary);
                colorDefault.setStrokeWidth(dpToPx(2));
                checkColorDefault.setVisibility(View.VISIBLE);
                mainScroll.setBackgroundColor(ContextCompat.getColor(this, R.color.md_theme_background));
                break;
        }

        SharedPreferences prefs = getSharedPreferences(PREFS_AJUSTES, MODE_PRIVATE);
        prefs.edit().putString(KEY_COLOR_FONDO, colorKey).apply();
    }

    private void cargarPreferencias() {
        SharedPreferences prefs = getSharedPreferences(PREFS_AJUSTES, MODE_PRIVATE);
        String temaGuardado = prefs.getString(KEY_TEMA, "AZUL");
        String fondoGuardado = prefs.getString(KEY_COLOR_FONDO, "DEFAULT");
        boolean sinImagenes = prefs.getBoolean(KEY_SIN_IMAGENES, false);

        seleccionarTema(temaGuardado);
        seleccionarColorFondo(fondoGuardado);
        switchSinImagenes.setChecked(sinImagenes);
    }

    private int dpToPx(int dp) {
        return Math.round(dp * getResources().getDisplayMetrics().density);
    }
}