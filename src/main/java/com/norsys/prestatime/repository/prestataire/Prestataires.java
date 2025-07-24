//cette interface sert  utiliser

package com.norsys.prestatime.repository.prestataire;

import com.norsys.prestatime.entity.Prestataire;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface Prestataires extends JpaRepository<Prestataire,Long> {
    Optional<Prestataire> findByNom(String nom);
}


