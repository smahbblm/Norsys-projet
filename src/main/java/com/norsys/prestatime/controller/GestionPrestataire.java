package com.norsys.prestatime.controller;

import com.norsys.prestatime.entity.Service;
import com.norsys.prestatime.repository.prestataire.Prestataires;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.norsys.prestatime.entity.Prestataire;
import com.norsys.prestatime.repository.prestataire.Prestataires;

import java.util.List;
import java.util.Optional;

@RestController
public class GestionPrestataire {

    @Autowired
    private Prestataires prestataireRepository;

    @GetMapping("/nom") //cette méthode  est pour récupere  toutes les prestataires ayant cette services
    public ResponseEntity<List<Prestataire>> getprestataires() {
          List<Prestataire>  existing =  prestataireRepository.findAll();
          if(existing.isEmpty()){

            return  ResponseEntity.notFound().build();
          }else{

            return ResponseEntity.ok(existing);
          }

    }

    @GetMapping("/Nombreprestataire")
    public String testPrestataire() {
        long count = prestataireRepository.count();
        return "Nombre de prestataires : " + count;
    }

    @PostMapping("/ajouteprestataires")
    public com.norsys.prestatime.entity.Prestataire addPrestataire(@RequestBody com.norsys.prestatime.entity.Prestataire prestataire) {
        return prestataireRepository.save(prestataire);
    }

    @GetMapping("/{id}/nom")
     public ResponseEntity<Prestataire> getNomPrestataire(@PathVariable long id){
        try{
            Optional<com.norsys.prestatime.entity.Prestataire> P= prestataireRepository.findById(id);
            if(P.isPresent()){
                com.norsys.prestatime.entity.Prestataire pres=P.get();
                return ResponseEntity.ok(pres);
            } return ResponseEntity.notFound().build();
        }catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }

    }

    @PutMapping("/{id}/prenom")
    public ResponseEntity<com.norsys.prestatime.entity.Prestataire> updateinfo(@PathVariable Long id, @RequestBody com.norsys.prestatime.entity.Prestataire pres) {
        Optional<com.norsys.prestatime.entity.Prestataire> existe_pres = prestataireRepository.findById(id);

           if (existe_pres.isPresent()) {
            com.norsys.prestatime.entity.Prestataire p = existe_pres.get();
            p.setPrenom(pres.getPrenom());
            p.setVille(pres.getVille());
            p.setSpecialite(pres.getSpecialite());
            com.norsys.prestatime.entity.Prestataire updates= prestataireRepository.save(p);
             return ResponseEntity.ok(updates) ;
          }else{
         return ResponseEntity.notFound().build();
       }
    }

    @DeleteMapping("/{id}/deleteparid")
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