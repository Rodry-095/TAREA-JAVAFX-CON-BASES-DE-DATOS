package com.example.sistemanatacion.modelo;

public class Participante {
    private int id;
    private String cedula, nombre, apellido, correo, estadoCivil, jornada, categoria, observaciones;
    private int edad;

    public Participante(int id, String cedula, String nombre, String apellido, int edad,
                        String correo, String estadoCivil, String jornada, String categoria, String observaciones) {
        this.id = id;
        this.cedula = cedula;
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.correo = correo;
        this.estadoCivil = estadoCivil;
        this.jornada = jornada;
        this.categoria = categoria;
        this.observaciones = observaciones;
    }

    //getters para conexion
    public int getId() { return id; }
    public String getCedula() { return cedula; }
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public int getEdad() { return edad; }
    public String getCorreo() { return correo; }
    public String getEstadoCivil() { return estadoCivil; }
    public String getJornada() { return jornada; }
    public String getCategoria() { return categoria; }
    public String getObservaciones() { return observaciones; }

    //setters (necesarios para actualizaciones y manipulación de datos)
    public void setId(int id) { this.id = id; }
    public void setCedula(String cedula) { this.cedula = cedula; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setApellido(String apellido) { this.apellido = apellido; }
    public void setEdad(int edad) { this.edad = edad; }
    public void setCorreo(String correo) { this.correo = correo; }
    public void setEstadoCivil(String estadoCivil) { this.estadoCivil = estadoCivil; }
    public void setJornada(String jornada) { this.jornada = jornada; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }
}