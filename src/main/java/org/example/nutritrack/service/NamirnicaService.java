package org.example.nutritrack.service;

import org.example.nutritrack.model.Namirnica;
import org.example.nutritrack.repository.NamirnicaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NamirnicaService {

    private final NamirnicaRepository namirnicaRepository;

    public NamirnicaService(NamirnicaRepository namirnicaRepository) {
        this.namirnicaRepository = namirnicaRepository;
    }

    public List<Namirnica> pretrazi(String naziv) {

        return namirnicaRepository.findByNazivContainingIgnoreCase(naziv);
    }
}