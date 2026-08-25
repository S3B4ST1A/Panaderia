package com.panaderia.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "PERSONA")
public class Persona {

    @EmbeddedId
    private PersonaId id;

    @Column(name = "P_NOMBRE", nullable = false)
    private String primerNombre;

    @Column(name = "S_NOMBRE")
    private String segundoNombre;

    @Column(name = "P_APELLIDO", nullable = false)
    private String primerApellido;

    @Column(name = "S_APELLIDO")
    private String segundoApellido;

    @Column(name = "DIRECCION_PERSONA", nullable = false)
    private String direccionPersona;

    @Column(name = "TELEFONO_PERSONA")
    private Long telefonoPersona;

    @Column(name = "CEL_PERSONA")
    private Long celPersona;

    public Persona() {}

    public PersonaId getId() { return id; }
    public void setId(PersonaId id) { this.id = id; }

    public String getPrimerNombre() { return primerNombre; }
    public void setPrimerNombre(String primerNombre) { this.primerNombre = primerNombre; }

    public String getSegundoNombre() { return segundoNombre; }
    public void setSegundoNombre(String segundoNombre) { this.segundoNombre = segundoNombre; }

    public String getPrimerApellido() { return primerApellido; }
    public void setPrimerApellido(String primerApellido) { this.primerApellido = primerApellido; }

    public String getSegundoApellido() { return segundoApellido; }
    public void setSegundoApellido(String segundoApellido) { this.segundoApellido = segundoApellido; }

    public String getDireccionPersona() { return direccionPersona; }
    public void setDireccionPersona(String direccionPersona) { this.direccionPersona = direccionPersona; }

    public Long getTelefonoPersona() { return telefonoPersona; }
    public void setTelefonoPersona(Long telefonoPersona) { this.telefonoPersona = telefonoPersona; }

    public Long getCelPersona() { return celPersona; }
    public void setCelPersona(Long celPersona) { this.celPersona = celPersona; }
}