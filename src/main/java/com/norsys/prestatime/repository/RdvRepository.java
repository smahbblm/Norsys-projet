package com.norsys.prestatime.repository;

import com.norsys.prestatime.entity.Rdv;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RdvRepository extends JpaRepository<Rdv, Long> {
}