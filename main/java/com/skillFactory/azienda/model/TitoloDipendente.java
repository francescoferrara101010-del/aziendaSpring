package com.skillFactory.azienda.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name= "titoli_studio_dipendenti")
public class TitoloDipendente {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
@ManyToOne
@JoinColumn(name = "id_dipendente")
private Dipendente dipendente;
@ManyToOne
@JoinColumn(name = "id_titoli_di_studio")
private TitoloDiStudio titoloDiStudio;
@Column(length = 100,nullable = false)
private String descrizione;
@Column(nullable = false,precision = 4,scale = 1)
private BigDecimal voto;
public TitoloDipendente() {
	super();
}
public TitoloDipendente(Long id, Dipendente dipendente, TitoloDiStudio titoloDiStudio, String descrizione,
		BigDecimal voto) {
	super();
	this.id = id;
	this.dipendente = dipendente;
	this.titoloDiStudio = titoloDiStudio;
	this.descrizione = descrizione;
	this.voto = voto;
}
public Long getId() {
	return id;
}
public void setId(Long id) {
	this.id = id;
}
public Dipendente getDipendente() {
	return dipendente;
}
public void setDipendente(Dipendente dipendente) {
	this.dipendente = dipendente;
}
public TitoloDiStudio getTitoloDiStudio() {
	return titoloDiStudio;
}
public void setTitoloDiStudio(TitoloDiStudio titoloDiStudio) {
	this.titoloDiStudio = titoloDiStudio;
}
public String getDescrizione() {
	return descrizione;
}
public void setDescrizione(String descrizione) {
	this.descrizione = descrizione;
}
public BigDecimal getVoto() {
	return voto;
}
public void setVoto(BigDecimal voto) {
	this.voto = voto;
}




}
