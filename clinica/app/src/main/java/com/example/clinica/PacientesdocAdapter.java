package com.example.clinica;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class PacientesdocAdapter extends RecyclerView.Adapter<PacientesdocAdapter.PacienteViewHolder> {

    private List<Pacientedoc> listaPacientes;

    public PacientesdocAdapter(List<Pacientedoc> listaPacientes) {
        this.listaPacientes = listaPacientes;
    }

    @NonNull
    @Override
    public PacienteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_paciente_doc, parent, false);
        return new PacienteViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull PacienteViewHolder holder, int position) {
        Pacientedoc paciente = listaPacientes.get(position);
        holder.tvNombre.setText(paciente.getNombre() + " " + paciente.getApellidos());
        holder.tvEdad.setText("Edad: " + paciente.getEdad());
        holder.tvSexo.setText("Sexo: " + paciente.getSexo());
        holder.tvContacto.setText("Contacto: " + paciente.getContacto());
        holder.tvPadecimiento.setText("Padecimiento: " + paciente.getPadecimiento());
        holder.tvFolio.setText("Folio: " + paciente.getFolio());
    }

    @Override
    public int getItemCount() {
        return listaPacientes.size();
    }

    public static class PacienteViewHolder extends RecyclerView.ViewHolder {

        TextView tvNombre, tvEdad, tvSexo, tvContacto, tvPadecimiento, tvFolio;

        public PacienteViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvNombre);
            tvEdad = itemView.findViewById(R.id.tvEdad);
            tvSexo = itemView.findViewById(R.id.tvSexo);
            tvContacto = itemView.findViewById(R.id.tvContacto);
            tvPadecimiento = itemView.findViewById(R.id.tvPadecimiento);
            tvFolio = itemView.findViewById(R.id.tvFolio);
        }
    }
}