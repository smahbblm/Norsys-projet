package com.norsys.prestatime.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

@Entity
public class Prestataire {
    //les attributs
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY ) //c'est pour dire à la base de données le clé primaire est id  qui va etre  génere  automatiquent quand

    private  Long id;
    private String nom ;
    private String prenom;
    private String ville;//on a besoin de l'adress pour que  le client qui va etre un tell service de ce prestatire il va facilement trouver  son adress
    private  String specialite;


}
