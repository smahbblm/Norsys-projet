package com.norsys.prestatime.repository;

import com.norsys.prestatime.entity.Avis;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AvisRepository extends JpaRepository<Avis, Long> {
}