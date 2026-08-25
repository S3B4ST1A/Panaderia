package com.panaderia.demo.model;

import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class PersonaId implements Serializable {

    private String tipoDocumentoCodTdoc;
    private Integer idPersona;

    public PersonaId() {}

    public PersonaId(String tipoDocumentoCodTdoc, Integer idPersona) {
        this.tipoDocumentoCodTdoc = tipoDocumentoCodTdoc;
        this.idPersona = idPersona;
    }

    public String getTipoDocumentoCodTdoc() { return tipoDocumentoCodTdoc; }
    public void setTipoDocumentoCodTdoc(String tipoDocumentoCodTdoc) { this.tipoDocumentoCodTdoc = tipoDocumentoCodTdoc; }

    public Integer getIdPersona() { return idPersona; }
    public void setIdPersona(Integer idPersona) { this.idPersona = idPersona; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PersonaId)) return false;
        PersonaId that = (PersonaId) o;
        return Objects.equals(tipoDocumentoCodTdoc, that.tipoDocumentoCodTdoc)
                && Objects.equals(idPersona, that.idPersona);
    }

    @Override
    public int hashCode() {
        return Objects.hash(tipoDocumentoCodTdoc, idPersona);
    }
}
