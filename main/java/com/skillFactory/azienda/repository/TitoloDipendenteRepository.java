package com.skillFactory.azienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.skillFactory.azienda.model.TitoloDipendente;

@Repository
public interface TitoloDipendenteRepository extends JpaRepository<TitoloDipendente, Long>{

}
