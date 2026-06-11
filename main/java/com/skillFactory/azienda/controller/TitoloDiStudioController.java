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


import com.skillFactory.azienda.model.TitoloDiStudio;

import com.skillFactory.azienda.repository.TitoloDiStudioRepository;

@RestController
@RequestMapping("/titolodistudio")
public class TitoloDiStudioController {
	@Autowired
	TitoloDiStudioRepository tdr;
	@GetMapping("/leggititolidistudio")
	public List<TitoloDiStudio> getTitoliDiStudio() {
		return tdr.findAll();
	}
	
	@GetMapping("/leggititolodistudio/{id}")
	public Optional<TitoloDiStudio> getTitoloDiStudio(@PathVariable Long id){
		return tdr.findById(id);
	}
	@PostMapping("/inseriscititolodistudio")
	public String inserisciRuolo(@RequestBody TitoloDiStudio titoloDiStudio) {
		tdr.save(titoloDiStudio);
		return "titolo di studio inserito con successo";
	}
	
	@DeleteMapping("/rimuovititolodistudio/{id}")
	public String rimuoviTitoloDiStudio(@PathVariable Long id) {
		tdr.deleteById(id);
		return "titolo di studio rimosso con successo";
	}

}
