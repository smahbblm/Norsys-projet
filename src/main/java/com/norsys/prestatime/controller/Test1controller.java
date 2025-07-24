package com.norsys.prestatime.controller;

import com.norsys.prestatime.entity.Prestataire;
import com.norsys.prestatime.repository.prestataire.Prestataires; // Corrigez le nom ici aussi
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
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
     public String getNomPrestataire(@PathVariable long id){
            return prestataireRepository.findById(id)
                    .map(Prestataire::getNom)
                    .orElse("Prestataire non trouvé");
    }
    //pour modifier les information d'un prestataire
    @PutMapping("/{nom}")
    public ResponseEntity<Prestataire> updateinfo(@PathVariable String nom, @RequestBody Prestataire pres) {
        Optional<Prestataire> existe_pres = prestataireRepository.findByNom(nom);
        //je doit test  le contenu  de existe_pres
        if (existe_pres.isPresent()) {
            //dans ce cas si le prestataire existe on doit changer  leur  infor
            Prestataire p = existe_pres.get();//cette methode va  récupere l'objet qui est dans (existe_pres  de type optional)
            //maintenent  si je veux changer le conetenu  du prestataire  je peux la changer
            p.setId(pres.getId());
            Prestataire updates= prestataireRepository.save(p);
             return ResponseEntity.ok(updates);
        }else{

        return ResponseEntity.notFound().build();
        }
    }

}