package com.panaderia.demo.repository;

import com.panaderia.demo.model.Persona;
import com.panaderia.demo.model.PersonaId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonaRepository extends JpaRepository<Persona, PersonaId> {
}