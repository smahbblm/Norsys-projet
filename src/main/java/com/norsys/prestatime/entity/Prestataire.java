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

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY )

    private  Long id;
    private String nom ;
    private String prenom;
    private String ville;
    private  String specialite;


}
