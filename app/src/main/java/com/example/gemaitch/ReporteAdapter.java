package com.example.gemaitch;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ReporteAdapter extends RecyclerView.Adapter<ReporteAdapter.ReporteViewHolder> {

    private List<Reporte> listaReportes;

    public ReporteAdapter(List<Reporte> listaReportes) {
        this.listaReportes = listaReportes;
    }

    public void actualizarLista(List<Reporte> nuevaLista) {
        this.listaReportes = nuevaLista;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ReporteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_reporte, parent, false);
        return new ReporteViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ReporteViewHolder holder, int position) {
        Reporte reporte = listaReportes.get(position);
        holder.tvReporteId.setText(reporte.getId());
        holder.tvReporteTitulo.setText(reporte.getTitulo());
        holder.tvReporteUbicacion.setText(reporte.getUbicacionOInfo());
        holder.tvReporteFecha.setText(reporte.getFecha());

        if ("Atendido".equalsIgnoreCase(reporte.getEstado())) {
            holder.tvReporteEstado.setText("• Atendido");
            holder.tvReporteEstado.setTextColor(Color.parseColor("#15803D"));
            holder.tvReporteEstado.setBackgroundResource(R.drawable.bg_badge_atendido);
        } else {
            holder.tvReporteEstado.setText("• Pendiente");
            holder.tvReporteEstado.setTextColor(Color.parseColor("#B91C1C"));
            holder.tvReporteEstado.setBackgroundResource(R.drawable.bg_badge_pendiente);
        }
    }

    @Override
    public int getItemCount() {
        return listaReportes != null ? listaReportes.size() : 0;
    }

    public static class ReporteViewHolder extends RecyclerView.ViewHolder {
        TextView tvReporteId, tvReporteEstado, tvReporteTitulo, tvReporteUbicacion, tvReporteFecha;

        public ReporteViewHolder(@NonNull View itemView) {
            super(itemView);
            tvReporteId = itemView.findViewById(R.id.tvReporteId);
            tvReporteEstado = itemView.findViewById(R.id.tvReporteEstado);
            tvReporteTitulo = itemView.findViewById(R.id.tvReporteTitulo);
            tvReporteUbicacion = itemView.findViewById(R.id.tvReporteUbicacion);
            tvReporteFecha = itemView.findViewById(R.id.tvReporteFecha);
        }
    }
}
