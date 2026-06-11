package com.skillFactory.azienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.skillFactory.azienda.model.Ruolo;

@Repository
public interface RuoloRepository extends JpaRepository<Ruolo, Long>{

}
