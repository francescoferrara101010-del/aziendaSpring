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
import com.skillFactory.azienda.model.TitoloDipendente;
import com.skillFactory.azienda.repository.DipendenteRepository;
import com.skillFactory.azienda.repository.TitoloDiStudioRepository;
import com.skillFactory.azienda.repository.TitoloDipendenteRepository;

@RestController
@RequestMapping("/titolodipendente")
public class TitoloDipendenteController {
@Autowired
TitoloDipendenteRepository tr;
@Autowired
DipendenteRepository dr;
@Autowired
TitoloDiStudioRepository tds;

@GetMapping("/leggititolidipendente")
public List<TitoloDipendente> getTitoliDipendente() {
	return tr.findAll();
}

@GetMapping("/leggititolodipendente/{id}")
public Optional<TitoloDipendente> getTitoloDipendente(@PathVariable Long id){
	return tr.findById(id);
}
@PostMapping("/inseriscititolodipendente")
public String inserisciTitoloDipendente(@RequestBody TitoloDipendente titoloDipendente) {
	try {
		TitoloDipendente titolo = new TitoloDipendente();
		titolo.setDescrizione(titoloDipendente.getDescrizione());
		titolo.setDipendente(dr.findById(titoloDipendente.getDipendente().getId()).orElseThrow(()-> new Exception ("titolo non trovato") ));
		titolo.setTitoloDiStudio(tds.findById(titoloDipendente.getTitoloDiStudio().getId()).orElseThrow(()-> new Exception ("titolo di studio non trovato")));
		titolo.setVoto(titoloDipendente.getVoto());
		tr.save(titolo);
		
		return "titolo dipendente inserito con successo";
		
	} catch (Exception e) {
		return "errore nell'inserimento";
	}

}

@DeleteMapping("/rimuovititolodipendente/{id}")
public String rimuoviTitoloDipendente(@PathVariable Long id) {
	tr.deleteById(id);
	return "Titolo dipendente rimosso con successo";
}
}
