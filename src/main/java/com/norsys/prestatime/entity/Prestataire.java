package com.norsys.prestatime.entity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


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





}
