package com.panaderia.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "CREDENCIALES")
public class Credencial {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_CREDENCIAL")
    private Integer idCredencial;

    @Column(name = "TIPO_DOCUMENTO_COD_TDOC", nullable = false)
    private String tipoDocumentoCodTdoc;

    @Column(name = "ID_PERSONA", nullable = false)
    private Integer idPersona;

    @Column(name = "USUARIO", nullable = false, unique = true)
    private String usuario;

    @Column(name = "CONTRASENA", nullable = false)
    private String contrasena;

    public Credencial() {}

    public Integer getIdCredencial() { return idCredencial; }
    public void setIdCredencial(Integer idCredencial) { this.idCredencial = idCredencial; }

    public String getTipoDocumentoCodTdoc() { return tipoDocumentoCodTdoc; }
    public void setTipoDocumentoCodTdoc(String tipoDocumentoCodTdoc) { this.tipoDocumentoCodTdoc = tipoDocumentoCodTdoc; }

    public Integer getIdPersona() { return idPersona; }
    public void setIdPersona(Integer idPersona) { this.idPersona = idPersona; }

    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }

    public String getContrasena() { return contrasena; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }
}