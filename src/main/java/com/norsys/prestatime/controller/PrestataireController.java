package com.norsys.prestatime.controller;

import com.norsys.prestatime.entity.Prestataire;
import com.norsys.prestatime.service.PrestataireService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/prestataires")
@CrossOrigin(origins = "*") // autorise les requêtes front (Angular, etc.)
public class PrestataireController {

    @Autowired
    private PrestataireService prestataireService;

    @GetMapping
    public List<Prestataire> getAll() {
        return prestataireService.getAllPrestataires();
    }

    @GetMapping("/{id}")
    public Optional<Prestataire> getById(@PathVariable Long id) {
        return prestataireService.getPrestataireById(id);
    }

    @PostMapping
    public Prestataire create(@RequestBody Prestataire p) {
        return prestataireService.createPrestataire(p);
    }

    @PutMapping("/{id}")
    public Prestataire update(@PathVariable Long id, @RequestBody Prestataire p) {
        return prestataireService.updatePrestataire(id, p);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        prestataireService.deletePrestataire(id);
    }
}
