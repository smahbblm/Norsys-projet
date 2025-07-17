package com.norsys.prestatime.repository;

import com.norsys.prestatime.entity.Service;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServiceRepository extends JpaRepository<Service, Long> {
}