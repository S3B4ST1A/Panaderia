package com.panaderia.demo.controller;

import com.panaderia.demo.model.Credencial;
import com.panaderia.demo.model.LoginRequest;
import com.panaderia.demo.model.LoginResponse;
import com.panaderia.demo.model.Persona;
import com.panaderia.demo.model.PersonaId;
import com.panaderia.demo.repository.CredencialRepository;
import com.panaderia.demo.repository.PersonaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/login")
public class LoginController {

    @Autowired
    private CredencialRepository credencialRepository;

    @Autowired
    private PersonaRepository personaRepository;

    @PostMapping
    public ResponseEntity<?> login(@RequestBody LoginRequest datos) {

        Optional<Credencial> credencialOpt = credencialRepository
                .findByUsuarioAndContrasena(datos.getUsuario(), datos.getContrasena());

        if (credencialOpt.isEmpty()) {
            return ResponseEntity.status(401).body("Usuario o contraseña incorrectos");
        }

        Credencial credencial = credencialOpt.get();

        PersonaId personaId = new PersonaId(credencial.getTipoDocumentoCodTdoc(), credencial.getIdPersona());
        Optional<Persona> personaOpt = personaRepository.findById(personaId);

        if (personaOpt.isEmpty()) {
            return ResponseEntity.status(404).body("Persona asociada no encontrada");
        }

        Persona persona = personaOpt.get();

        String rol = credencialRepository.obtenerRolDePersona(
                credencial.getTipoDocumentoCodTdoc(),
                credencial.getIdPersona()
        );

        LoginResponse respuesta = new LoginResponse(
                credencial.getTipoDocumentoCodTdoc(),
                credencial.getIdPersona(),
                persona.getPrimerNombre(),
                persona.getPrimerApellido(),
                rol
        );

        return ResponseEntity.ok(respuesta);
    }
}