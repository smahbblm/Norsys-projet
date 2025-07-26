package com.norsys.prestatime.repository.prestataire;

import com.norsys.prestatime.entity.Prestataire;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource
public interface PrestataireRepository extends CrudRepository<Prestataire, Long> {
}
