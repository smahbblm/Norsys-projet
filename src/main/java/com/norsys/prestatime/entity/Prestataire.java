package com.norsys.prestatime.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "prestataires")
public class Prestataire {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String typeService;
    private int heureDisponible;
    private String specialite;
    private String ville;
    private boolean disponibilite;

    // Relations
    @OneToMany(mappedBy = "prestataire", cascade = CascadeType.ALL)
    private List<Service> services;

    @OneToMany(mappedBy = "prestataire", cascade = CascadeType.ALL)
    private List<Disponibilite> disponibilites;

    // Getters et setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTypeService() { return typeService; }
    public void setTypeService(String typeService) { this.typeService = typeService; }

    public int getHeureDisponible() { return heureDisponible; }
    public void setHeureDisponible(int heureDisponible) { this.heureDisponible = heureDisponible; }

    public String getSpecialite() { return specialite; }
    public void setSpecialite(String specialite) { this.specialite = specialite; }

    public String getVille() { return ville; }
    public void setVille(String ville) { this.ville = ville; }

    public boolean isDisponibilite() { return disponibilite; }
    public void setDisponibilite(boolean disponibilite) { this.disponibilite = disponibilite; }

    public List<Service> getServices() { return services; }
    public void setServices(List<Service> services) { this.services = services; }

    public List<Disponibilite> getDisponibilites() { return disponibilites; }
    public void setDisponibilites(List<Disponibilite> disponibilites) { this.disponibilites = disponibilites; }
}
