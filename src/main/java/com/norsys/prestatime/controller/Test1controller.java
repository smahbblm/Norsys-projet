package com.norsys.prestatime.controller;

import com.norsys.prestatime.entity.Prestataire;
import com.norsys.prestatime.repository.prestataire.Prestataires; // Corrigez le nom ici aussi
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity; //c'est  class  de spring (le framwork   spring MVC :Gestion des apis rest)
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
public class Test1controller {

    @Autowired   //est utiliser  pour injecter  une class  déjà  crée (dans notre cas Repository Prestataires)
    private Prestataires prestataireRepository;

    @GetMapping("/test-prestataire")  //ça veux que la méthode est get est accessible via  l'url  c'est à  dire  je peux savoir  le resultat  a partir  d'url
    public String testPrestataire() {
        long count = prestataireRepository.count();
        return "Nombre de prestataires : " + count;
    }
    //cette méthode permet d'ajouter des prestataire
    @PostMapping("/prestataires")
    public Prestataire addPrestataire(@RequestBody Prestataire prestataire) {
        return prestataireRepository.save(prestataire);
    }
    //cette fonction est faite pour retouter le nom  du prestataire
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
    //pour modifier les information d'un prestataire
    @PutMapping("/{id}/prenom")
    public ResponseEntity<Prestataire> updateinfo(@PathVariable Long id, @RequestBody Prestataire pres) {
        Optional<Prestataire> existe_pres = prestataireRepository.findById(id);
        //je doit test  le contenu  de existe_pres
           if (existe_pres.isPresent()) {
            //dans ce cas si le prestataire existe on doit changer  leur  infor
            Prestataire p = existe_pres.get();//cette methode va  récupere l'objet qui est dans (existe_pres  de type optional)
            //maintenent  si je veux changer le conetenu  du prestataire  je peux la changer
            p.setPrenom(pres.getPrenom());
            p.setVille(pres.getVille());
            p.setSpecialite(pres.getSpecialite());
            Prestataire updates= prestataireRepository.save(p);
             return ResponseEntity.ok(updates) ;
          }else{
         return ResponseEntity.notFound().build();//return une message d'erreur
       }
    }

    //la supprission d'un prestataire par son id
    @DeleteMapping("/{id}")
    public  ResponseEntity<Void> deletepres(@PathVariable Long id){
        try{
            //je doit voir est ce qu'il existe un tell prestataire avec  cette id
            if(prestataireRepository.existsById(id)){
                prestataireRepository.deleteById(id); //la suppression du prestataire par id
                return  ResponseEntity.ok().build();
            }return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build(); // 500
        }

    }



}