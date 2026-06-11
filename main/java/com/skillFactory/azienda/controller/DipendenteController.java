package com.skillFactory.azienda.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.skillFactory.azienda.model.Dipendente;
import com.skillFactory.azienda.model.Ruolo;
import com.skillFactory.azienda.repository.DipendenteRepository;
import com.skillFactory.azienda.repository.RuoloRepository;

@RestController
@RequestMapping("/dipendente")
public class DipendenteController {
@Autowired
DipendenteRepository dr;
@Autowired
RuoloRepository rr;

@GetMapping("/leggidipendente")
public List<Dipendente> getDipendenti(){
	return dr.findAll();
}
@GetMapping("/leggidipendenti/{id}")
public Optional<Dipendente> getDipendenti(@PathVariable Long id) {
	return dr.findById(id);
}

@PostMapping("/inseriscidipendente")
public String inserisciDipendente(@RequestBody Dipendente dipendente) {
	Ruolo ruolo;
	try {
		ruolo = rr.findById(dipendente.getRuolo().getId()).orElseThrow(()->new Exception("Ruolo non trovato"));
		dipendente.setRuolo(ruolo);
		dr.save(dipendente);
		return "dipendente inserito con successo";
	}catch(Exception e){
		return "errore durante l'inserimento dipendente";
	}
	
}
@PostMapping("/rimuovidipendente/{id}")
public String rimuoviDipendente(@PathVariable Long id) {
	dr.deleteById(id);
	return"dipendente rimosso con successo";
}
@PostMapping("/modificadipendente/{id}")
public String modificaDipendente(@RequestBody Dipendente dipendente,@PathVariable Long id) {
	Ruolo ruolo;
	try {
		Dipendente dipendenteDb = dr.findById(dipendente.getRuolo().getId()).orElseThrow(()->new Exception("ruolo non trovato"));
		if(dipendente.getNome()!= null && !dipendenteDb.getNome().equals(dipendente.getNome())) {
			dipendenteDb.setNome(dipendente.getNome());
		}
		if(dipendente.getCognome()!= null && !dipendenteDb.getCognome().equals(dipendente.getCognome())) {
			dipendenteDb.setCognome(dipendente.getCognome());
		}
		if(dipendente.getLuogoDiNascita()!= null && !dipendenteDb.getLuogoDiNascita().equals(dipendente.getLuogoDiNascita())) {
			dipendenteDb.setLuogoDiNascita(dipendente.getLuogoDiNascita());
		}
		if(dipendente.getDataDiNascita()!= null && !dipendenteDb.getDataDiNascita().equals(dipendente.getDataDiNascita())) {
			dipendenteDb.setDataDiNascita(dipendente.getDataDiNascita());
		}
		if(dipendente.getSesso()!= null && !dipendenteDb.getSesso().equals(dipendente.getSesso())) {
			dipendenteDb.setSesso(dipendente.getSesso());
		}
		if(dipendente.getCf()!= null && !dipendenteDb.getCf().equals(dipendente.getCf())) {
			dipendenteDb.setCf(dipendente.getCf());
		}
		if(dipendente.getStipendio()!= null && !dipendenteDb.getStipendio().equals(dipendente.getStipendio())) {
			dipendenteDb.setStipendio(dipendente.getStipendio());
		}
		ruolo = rr.findById(dipendente.getRuolo().getId()).orElseThrow(()->new Exception("ruolo non trovato "));
		dipendenteDb.setRuolo(ruolo);
		dr.save(dipendenteDb);
		return "dipendente inserito con successo";
	}catch(Exception e){
		return "errore durante la modifica dipendente";
	}
	
}
}
