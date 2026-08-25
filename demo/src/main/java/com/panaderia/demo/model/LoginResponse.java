package com.panaderia.demo.model;

public class LoginResponse {
    private String tipoDoc;
    private Integer idPersona;
    private String nombre;
    private String apellido;
    private String rol;

    public LoginResponse(String tipoDoc, Integer idPersona, String nombre, String apellido, String rol) {
        this.tipoDoc = tipoDoc;
        this.idPersona = idPersona;
        this.nombre = nombre;
        this.apellido = apellido;
        this.rol = rol;
    }

    public String getTipoDoc() { return tipoDoc; }
    public Integer getIdPersona() { return idPersona; }
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getRol() { return rol; }
}