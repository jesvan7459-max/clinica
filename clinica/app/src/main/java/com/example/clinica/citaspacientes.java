package com.example.clinica;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.*;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.*;

import java.util.ArrayList;
import java.util.List;

public class citaspacientes extends AppCompatActivity {

    private RecyclerView recyclerPacientesCitas;
    private PacientesdocAdapter adapterCitas;
    private List<Pacientedoc> listaPacientesCitas;
    private ProgressDialog progressDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_citaspacientes);

        recyclerPacientesCitas = findViewById(R.id.recyclerPacientesCitas);
        recyclerPacientesCitas.setLayoutManager(new LinearLayoutManager(this));
        listaPacientesCitas = new ArrayList<>();
        adapterCitas = new PacientesdocAdapter(listaPacientesCitas);
        recyclerPacientesCitas.setAdapter(adapterCitas);

        progressDialog = new ProgressDialog(this);
        progressDialog.setMessage("Cargando pacientes...");

        cargarPacientes();
    }

    private void cargarPacientes() {
        progressDialog.show();

        String url = constantes.URL_OBTENER_PACIENTES;

        StringRequest request = new StringRequest(Request.Method.GET, url,
                response -> {
                    progressDialog.dismiss();
                    try {
                        JSONArray array = new JSONArray(response);
                        listaPacientesCitas.clear();
                        for (int i = 0; i < array.length(); i++) {
                            JSONObject obj = array.getJSONObject(i);
                            Pacientedoc p = new Pacientedoc(
                                    obj.getString("nombre"),
                                    obj.getString("apellidos"),
                                    obj.getString("edad"),
                                    obj.getString("sexo"),
                                    obj.getString("contacto"),
                                    obj.getString("padecimiento"),
                                    obj.getString("folio")
                            );
                            listaPacientesCitas.add(p);
                        }
                        adapterCitas.notifyDataSetChanged();
                    } catch (JSONException e) {
                        Toast.makeText(citaspacientes.this, "Error al procesar datos", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> {
                    progressDialog.dismiss();
                    Toast.makeText(citaspacientes.this, "Error en la conexión", Toast.LENGTH_SHORT).show();
                });

        Volley.newRequestQueue(this).add(request);
    }
}