package com.norsys.prestatime.service;

import com.norsys.prestatime.entity.Prestataire;
import com.norsys.prestatime.repository.PrestataireRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PrestataireService {

    @Autowired
    private PrestataireRepository prestataireRepository;

    public List<Prestataire> getAllPrestataires() {
        // return prestataireRepository.findAll();
        return prestataireRepository.findAll(Sort.by(Sort.Direction.ASC, "nom"));
    }

    public Optional<Prestataire> getPrestataireById(Long id) {
        return prestataireRepository.findById(id);
    }

    public Prestataire createPrestataire(Prestataire p) {
        return prestataireRepository.save(p);
    }

    public Prestataire updatePrestataire(Long id, Prestataire updated) {
        return prestataireRepository.findById(id).map(prestataire -> {
            prestataire.setNom(updated.getNom());
            prestataire.setPrenom(updated.getPrenom());
            prestataire.setAge(updated.getAge());
            prestataire.setVille(updated.getVille());
            prestataire.setSpecialite(updated.getSpecialite());
            // prestataire.setServices(updated.getServices());
            return prestataireRepository.save(prestataire);
        }).orElseGet(() -> {
            updated.setId(id);
            return prestataireRepository.save(updated);
        });
    }

    public void deletePrestataire(Long id) {
        prestataireRepository.deleteById(id);
    }
}
