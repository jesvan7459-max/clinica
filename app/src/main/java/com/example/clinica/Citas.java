package com.example.clinica;

import java.io.Serializable;

public class Citas implements Serializable {
    private String nombre;
    private String apellidos;
    private String edad;
    private String sexo;
    private String contacto;
    private String padecimiento;
    private String folio;
    private String medicamento;
    private String horario;
    private String observacion;

    public Citas(String nombre, String apellidos, String edad, String sexo, String contacto,
                 String padecimiento, String folio, String medicamento, String horario, String observacion, String string) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.edad = edad;
        this.sexo = sexo;
        this.contacto = contacto;
        this.padecimiento = padecimiento;
        this.folio = folio;
        this.medicamento = medicamento;
        this.horario = horario;
        this.observacion = observacion;
    }

    // Getters
    public String getNombre() { return nombre; }
    public String getApellidos() { return apellidos; }
    public String getEdad() { return edad; }
    public String getSexo() { return sexo; }
    public String getContacto() { return contacto; }
    public String getPadecimiento() { return padecimiento; }
    public String getFolio() { return folio; }
    public String getMedicamento() { return medicamento; }
    public String getHorario() { return horario; }
    public String getObservacion() { return observacion; }

    // Setters (para modificar los datos si se requiere)
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }
    public void setEdad(String edad) { this.edad = edad; }
    public void setSexo(String sexo) { this.sexo = sexo; }
    public void setContacto(String contacto) { this.contacto = contacto; }
    public void setPadecimiento(String padecimiento) { this.padecimiento = padecimiento; }
    public void setFolio(String folio) { this.folio = folio; }
    public void setMedicamento(String medicamento) { this.medicamento = medicamento; }
    public void setHorario(String horario) { this.horario = horario; }
    public void setObservacion(String observacion) { this.observacion = observacion; }

    public String getId() {
        return "";
    }
}