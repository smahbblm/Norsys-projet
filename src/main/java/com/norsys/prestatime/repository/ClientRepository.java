package com.norsys.prestatime.repository;

import com.norsys.prestatime.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
}