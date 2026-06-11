package com.skillFactory.azienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.skillFactory.azienda.model.Dipendente;

@Repository
public interface DipendenteRepository extends JpaRepository<Dipendente, Long>{

}
