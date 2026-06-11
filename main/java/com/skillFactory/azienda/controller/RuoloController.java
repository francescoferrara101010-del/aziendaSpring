package com.skillFactory.azienda.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.skillFactory.azienda.model.Ruolo;
import com.skillFactory.azienda.repository.RuoloRepository;

@RestController
@RequestMapping("/ruolo")
public class RuoloController {
	@Autowired
	RuoloRepository rr;
	@GetMapping("/leggiruoli")
	public List<Ruolo> getRuoli() {
		return rr.findAll();
	}
	
	@GetMapping("/leggiruolo/{id}")
	public Optional<Ruolo> getRuolo(@PathVariable Long id){
		return rr.findById(id);
	}
	@PostMapping("/inserisciruolo")
	public String inserisciRuolo(@RequestBody Ruolo ruolo) {
		rr.save(ruolo);
		return "ruolo inserito con successo";
	}
	
	@DeleteMapping("/rimuoviruolo/{id}")
	public String rimuoviRuolo(@PathVariable Long id) {
		rr.deleteById(id);
		return "ruolo rimosso con successo";
	}
}