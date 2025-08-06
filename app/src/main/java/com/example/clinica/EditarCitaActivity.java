package com.example.clinica;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import java.util.HashMap;
import java.util.Map;

public class EditarCitaActivity extends AppCompatActivity {

    EditText etMedicamento, etHorario, etObservacion;
    Button btnActualizar;
    String id;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editar_cita);

        etMedicamento = findViewById(R.id.etMedicamento);
        etHorario = findViewById(R.id.etHorario);
        etObservacion = findViewById(R.id.etObservacion);
        btnActualizar = findViewById(R.id.btnActualizarCita);

        // Obtener datos desde el intent
        id = getIntent().getStringExtra("id");
        etMedicamento.setText(getIntent().getStringExtra("medicamento"));
        etHorario.setText(getIntent().getStringExtra("horario"));
        etObservacion.setText(getIntent().getStringExtra("observacion"));

        btnActualizar.setOnClickListener(v -> {
            String medicamento = etMedicamento.getText().toString();
            String horario = etHorario.getText().toString();
            String observacion = etObservacion.getText().toString();

            if (TextUtils.isEmpty(medicamento) || TextUtils.isEmpty(horario)) {
                Toast.makeText(this, "Rellena todos los campos", Toast.LENGTH_SHORT).show();
            } else {
                actualizarCita(id, medicamento, horario, observacion);
            }
        });
    }

    private void actualizarCita(String id, String medicamento, String horario, String observacion) {
        String url = "http://192.168.1.81/clinica/actualizar_cita.php";

        StringRequest request = new StringRequest(Request.Method.POST, url,
                response -> {
                    Toast.makeText(this, "Cita actualizada", Toast.LENGTH_SHORT).show();
                    finish(); // Regresa a la actividad anterior
                },
                error -> Toast.makeText(this, "Error al actualizar", Toast.LENGTH_SHORT).show()
        ) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("id", id);
                params.put("medicamento", medicamento);
                params.put("horario", horario);
                params.put("observacion", observacion);
                return params;
            }
        };

        Volley.newRequestQueue(this).add(request);
    }
}