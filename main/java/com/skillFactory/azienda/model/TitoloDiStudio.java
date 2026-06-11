package com.skillFactory.azienda.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="Titoli_di_studio")
public class TitoloDiStudio {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(length = 30,nullable = false,name= "titolo_di_studio")
	private String titoloDiStudio;
	public TitoloDiStudio() {
		super();
	}
	public TitoloDiStudio(Long id, String titoloDiStudio) {
		super();
		this.id = id;
		this.titoloDiStudio = titoloDiStudio;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getTitoloDiStudio() {
		return titoloDiStudio;
	}
	public void setTitoloDiStudio(String titoloDiStudio) {
		this.titoloDiStudio = titoloDiStudio;
	}
	
	
}
