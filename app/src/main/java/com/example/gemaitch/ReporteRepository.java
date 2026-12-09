package com.example.gemaitch;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class ReporteRepository {

    private static final String PREFS_NAME = "gemaitch_reports_v2_prefs";
    private static final String KEY_REPORTS = "key_reports_list";
    private static final String KEY_COUNTER = "key_report_counter";

    public static List<Reporte> getReportes(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        String jsonString = prefs.getString(KEY_REPORTS, null);

        if (jsonString == null) {
            List<Reporte> iniciales = crearReportesIniciales();
            guardarListaCompleta(context, iniciales);
            prefs.edit().putInt(KEY_COUNTER, 1001).apply();
            return iniciales;
        }

        List<Reporte> lista = new ArrayList<>();
        try {
            JSONArray jsonArray = new JSONArray(jsonString);
            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject obj = jsonArray.getJSONObject(i);
                Reporte r = new Reporte(
                        obj.optString("id", "#1000"),
                        obj.optString("tipoReporte", "AULA"),
                        obj.optString("titulo", "Reporte"),
                        obj.optString("ubicacionOInfo", "General"),
                        obj.optString("descripcion", ""),
                        obj.optString("fecha", "Hoy"),
                        obj.optString("estado", "Pendiente"),
                        obj.optLong("timestamp", System.currentTimeMillis())
                );
                lista.add(r);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return lista;
    }

    public static String generarSiguienteId(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        int currentCounter = prefs.getInt(KEY_COUNTER, 1001);
        prefs.edit().putInt(KEY_COUNTER, currentCounter + 1).apply();
        return "#" + currentCounter;
    }

    public static void agregarReporte(Context context, Reporte nuevoReporte) {
        List<Reporte> actuales = getReportes(context);
        actuales.add(0, nuevoReporte);
        guardarListaCompleta(context, actuales);
    }

    public static int getConteoPendientes(Context context) {
        List<Reporte> lista = getReportes(context);
        int count = 0;
        for (Reporte r : lista) {
            if ("Pendiente".equalsIgnoreCase(r.getEstado())) {
                count++;
            }
        }
        return count;
    }

    public static int getConteoAtendidos(Context context) {
        List<Reporte> lista = getReportes(context);
        int count = 0;
        for (Reporte r : lista) {
            if ("Atendido".equalsIgnoreCase(r.getEstado())) {
                count++;
            }
        }
        return count;
    }

    private static void guardarListaCompleta(Context context, List<Reporte> lista) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        JSONArray jsonArray = new JSONArray();
        for (Reporte r : lista) {
            try {
                JSONObject obj = new JSONObject();
                obj.put("id", r.getId());
                obj.put("tipoReporte", r.getTipoReporte());
                obj.put("titulo", r.getTitulo());
                obj.put("ubicacionOInfo", r.getUbicacionOInfo());
                obj.put("descripcion", r.getDescripcion());
                obj.put("fecha", r.getFecha());
                obj.put("estado", r.getEstado());
                obj.put("timestamp", r.getTimestamp());
                jsonArray.put(obj);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        prefs.edit().putString(KEY_REPORTS, jsonArray.toString()).apply();
    }

    private static List<Reporte> crearReportesIniciales() {
        return new ArrayList<>();
    }
}
