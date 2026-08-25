package com.panaderia.demo.controller;

import com.panaderia.demo.model.Persona;
import com.panaderia.demo.model.PersonaId;
import com.panaderia.demo.repository.PersonaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/personas")
public class PersonaController {

    @Autowired
    private PersonaRepository personaRepository;

    @GetMapping
    public List<Persona> obtenerTodas() {
        return personaRepository.findAll();
    }

    @GetMapping("/{tipoDoc}/{idPersona}")
    public ResponseEntity<Persona> obtenerPorId(
            @PathVariable String tipoDoc,
            @PathVariable Integer idPersona) {

        PersonaId id = new PersonaId(tipoDoc, idPersona);
        Optional<Persona> persona = personaRepository.findById(id);

        return persona.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public Persona crear(@RequestBody Persona persona) {
        return personaRepository.save(persona);
    }

    @PutMapping("/{tipoDoc}/{idPersona}")
    public ResponseEntity<Persona> actualizar(
            @PathVariable String tipoDoc,
            @PathVariable Integer idPersona,
            @RequestBody Persona datosActualizados) {

        PersonaId id = new PersonaId(tipoDoc, idPersona);

        if (!personaRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        datosActualizados.setId(id);
        Persona actualizada = personaRepository.save(datosActualizados);
        return ResponseEntity.ok(actualizada);
    }

    @DeleteMapping("/{tipoDoc}/{idPersona}")
    public ResponseEntity<Void> eliminar(
            @PathVariable String tipoDoc,
            @PathVariable Integer idPersona) {

        PersonaId id = new PersonaId(tipoDoc, idPersona);

        if (!personaRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        personaRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}