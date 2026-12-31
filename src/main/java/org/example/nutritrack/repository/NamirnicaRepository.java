package org.example.nutritrack.repository;

import org.example.nutritrack.model.Namirnica;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NamirnicaRepository extends JpaRepository<Namirnica, Long> {

    List<Namirnica> findByNazivContainingIgnoreCase(String naziv);
}
