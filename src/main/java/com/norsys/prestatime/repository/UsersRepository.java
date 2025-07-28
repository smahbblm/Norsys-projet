package com.norsys.prestatime.repository;

import com.norsys.prestatime.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsersRepository extends JpaRepository<Users, Long> {
    // Tu peux ajouter des méthodes custom si besoin
}
