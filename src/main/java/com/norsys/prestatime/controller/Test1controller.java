package com.norsys.prestatime.controller;

import com.norsys.prestatime.repository.prestataire.Prestataires; // Corrigez le nom ici aussi
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Test1controller {

    @Autowired
    private Prestataires prestataireRepository;

    @GetMapping("/test-prestataire")
    public String testPrestataire() {
        long count = prestataireRepository.count();
        return "Nombre de prestataires : " + count;
    }
}