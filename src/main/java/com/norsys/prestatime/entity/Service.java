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
// @Table(name = "service")
public class Service {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;
    private  String nom ;
    private String description;
    private  double prix ;

    // Chaque service est lié à un seul prestataire
    @ManyToOne
    @JoinColumn(name = "prestataire_id") // clé étrangère dans la table service
    @JsonBackReference
    private Prestataire prestataire;


}
