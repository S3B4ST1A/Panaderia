package com.panaderia.demo.repository;

import com.panaderia.demo.model.Credencial;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface CredencialRepository extends JpaRepository<Credencial, Integer> {

    // Busca la credencial exacta (usuario + contraseña) para el login
    Optional<Credencial> findByUsuarioAndContrasena(String usuario, String contrasena);

    // Consulta directa a SQL para traer el nombre del rol de una persona
    @Query(value = "SELECT r.DESC_ROL " +
                    "FROM ROL_has_PERSONA rp " +
                    "JOIN ROL r ON rp.ROL_COD_ROL = r.COD_ROL " +
                    "WHERE rp.PERSONA_TIPO_DOCUMENTO_COD_TDOC = :tipoDoc " +
                    "AND rp.PERSONA_ID_PERSONA = :idPersona " +
                    "AND rp.ESTADO_RP = true " +
                    "LIMIT 1",
           nativeQuery = true)
    String obtenerRolDePersona(@Param("tipoDoc") String tipoDoc, @Param("idPersona") Integer idPersona);
}