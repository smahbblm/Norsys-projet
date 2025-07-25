package com.norsys.prestatime.controller;

import com.norsys.prestatime.entity.Prestataire;
import com.norsys.prestatime.repository.prestataire.Prestataires;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
public class Test1controller {

    @Autowired
    private Prestataires prestataireRepository;

    @GetMapping("/test-prestataire")
    public String testPrestataire() {
        long count = prestataireRepository.count();
        return "Nombre de prestataires : " + count;
    }

    @PostMapping("/prestataires")
    public Prestataire addPrestataire(@RequestBody Prestataire prestataire) {
        return prestataireRepository.save(prestataire);
    }

    @GetMapping("/{id}/nom")
     public ResponseEntity<Prestataire> getNomPrestataire(@PathVariable long id){
        try{
            Optional<Prestataire> P= prestataireRepository.findById(id);
            if(P.isPresent()){
                Prestataire  pres=P.get();
                return ResponseEntity.ok(pres);
            } return ResponseEntity.notFound().build();
        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }

    }

    @PutMapping("/{id}/prenom")
    public ResponseEntity<Prestataire> updateinfo(@PathVariable Long id, @RequestBody Prestataire pres) {
        Optional<Prestataire> existe_pres = prestataireRepository.findById(id);

           if (existe_pres.isPresent()) {
            Prestataire p = existe_pres.get();
            p.setPrenom(pres.getPrenom());
            p.setVille(pres.getVille());
            p.setSpecialite(pres.getSpecialite());
            Prestataire updates= prestataireRepository.save(p);
             return ResponseEntity.ok(updates) ;
          }else{
         return ResponseEntity.notFound().build();
       }
    }

    @DeleteMapping("/{id}")
    public  ResponseEntity<Void> deletepres(@PathVariable Long id){
        try{

            if(prestataireRepository.existsById(id)){
                prestataireRepository.deleteById(id);
                return  ResponseEntity.ok().build();
            }return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }

    }

}