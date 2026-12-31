package org.example.nutritrack.controller;

import org.example.nutritrack.dto.PretragaNamirnica;
import org.example.nutritrack.model.Namirnica;
import org.example.nutritrack.service.NamirnicaService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class NamirnicaRestController {

    private final NamirnicaService namirnicaService;

    public NamirnicaRestController(NamirnicaService namirnicaService) {
        this.namirnicaService = namirnicaService;
    }

    @GetMapping("/namirnice/pretraga")
    public List<PretragaNamirnica> pretrazi(@RequestParam String naziv) {

        List<Namirnica> namirnice = namirnicaService.pretrazi(naziv);

        List<PretragaNamirnica> rezultati = new ArrayList<>();

        for (Namirnica namirnica : namirnice){
            rezultati.add(new PretragaNamirnica(
                    namirnica.getId(),
                    namirnica.getNaziv()
            ));
        }

        return rezultati;
    }
}