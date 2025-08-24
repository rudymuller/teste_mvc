package com.example.demo41.entity;

import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.*;

@Entity
@Table(name="TAREFA")

public class Tarefa extends AbstractEntity<Long> {
	
	@Column(name="nome", nullable = false, unique= true, length=60)
	private String nome;
	
	@Column(name="data_entrega", nullable = false, columnDefinition="DATE")
	@DateTimeFormat(iso= DateTimeFormat.ISO.DATE)
	private LocalDate dataEntrega;
	
	@Column(name="responsavel", nullable = false, length=60)
	private String responsavel;

	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public LocalDate getDataEntrega() {
		return dataEntrega;
	}
	public void setDataEntrega(LocalDate dataEntraga) {
		this.dataEntrega = dataEntraga;
	}
	public String getResponsavel() {
		return responsavel;
	}
	public void setResponsavel(String responsavel) {
		this.responsavel = responsavel;
	}

	
	
}
