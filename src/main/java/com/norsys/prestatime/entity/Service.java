package com.norsys.prestatime.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

@Entity
@Table(name = "service")
public class Service {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;
    private  String nomService ;
    private String Description;
    private  float prix ;

    @ManyToOne
    @JoinColumn(name = "prestataire_id", nullable = false)
    @JsonBackReference
    private Prestataire prestataire;
}
