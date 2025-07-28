package com.norsys.prestatime.entity;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;


@Data
@AllArgsConstructor
@NoArgsConstructor

@Entity
@Table(name="prestataire")
public class Prestataire {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY )
    private  Long id;
    private String nom ;
    private String prenom;
    private Double age;
    private String ville;
    private  String specialite;

    // Un prestataire peut avoir plusieurs services
    @OneToMany(mappedBy = "prestataire", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<Service> services;





}
