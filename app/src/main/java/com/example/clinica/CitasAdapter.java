package com.example.clinica;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import java.util.List;
import java.util.HashMap;
import java.util.Map;

public class CitasAdapter extends RecyclerView.Adapter<CitasAdapter.CitaViewHolder> {

    private Context context;
    private List<Citas> listaCitas;

    public CitasAdapter(Context context, List<Citas> listaCitas) {
        this.context = context;
        this.listaCitas = listaCitas;
    }

    @Override
    public CitaViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_cita, parent, false);
        return new CitaViewHolder(view);
    }

    @Override
    public void onBindViewHolder(CitaViewHolder holder, int position) {
        Citas cita = listaCitas.get(position);

        holder.tvNombre.setText(cita.getNombre() + " " + cita.getApellidos());
        holder.tvFolio.setText("Folio: " + cita.getFolio());
        holder.tvHorario.setText("Horario: " + cita.getHorario());
        holder.tvObservacion.setText("Observación: " + cita.getObservacion());

        holder.btnEditar.setOnClickListener(v -> {
            Intent intent = new Intent(context, EditarCitaActivity.class);
            intent.putExtra("id", cita.getId());
            intent.putExtra("nombre", cita.getNombre());
            intent.putExtra("apellidos", cita.getApellidos());
            intent.putExtra("edad", cita.getEdad());
            intent.putExtra("sexo", cita.getSexo());
            intent.putExtra("contacto", cita.getContacto());
            intent.putExtra("padecimiento", cita.getPadecimiento());
            intent.putExtra("folio", cita.getFolio());
            intent.putExtra("medicamento", cita.getMedicamento());
            intent.putExtra("horario", cita.getHorario());
            intent.putExtra("observacion", cita.getObservacion());
            context.startActivity(intent);
        });

        holder.btnEliminar.setOnClickListener(v -> {
            new AlertDialog.Builder(context)
                    .setTitle("Eliminar Cita")
                    .setMessage("¿Seguro que deseas eliminar esta cita?")
                    .setPositiveButton("Sí", (dialog, which) -> eliminarCita(cita.getId(), position))
                    .setNegativeButton("No", null)
                    .show();
        });
    }

    private void eliminarCita(String id, int position) {
        String url = "http://192.168.1.81/clinica/eliminar_cita.php";

        StringRequest request = new StringRequest(Request.Method.POST, url,
                response -> {
                    listaCitas.remove(position);
                    notifyItemRemoved(position);
                    Toast.makeText(context, "Cita eliminada", Toast.LENGTH_SHORT).show();
                },
                error -> Toast.makeText(context, "Error al eliminar", Toast.LENGTH_SHORT).show()
        ) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("id", id);
                return params;
            }
        };

        Volley.newRequestQueue(context).add(request);
    }

    @Override
    public int getItemCount() {
        return listaCitas.size();
    }

    public static class CitaViewHolder extends RecyclerView.ViewHolder {

        TextView tvNombre, tvFolio, tvHorario, tvObservacion;
        Button btnEditar, btnEliminar;

        public CitaViewHolder(View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvNombreCita);
            tvFolio = itemView.findViewById(R.id.tvFolioCita);
            tvHorario = itemView.findViewById(R.id.tvHorarioCita);
            tvObservacion = itemView.findViewById(R.id.tvObservacionCita);
            btnEditar = itemView.findViewById(R.id.btnEditarCita);
            btnEliminar = itemView.findViewById(R.id.btnEliminarCita);
        }
    }
}