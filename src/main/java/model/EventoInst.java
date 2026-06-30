package model;

import java.util.Date;

import javax.persistence.Entity;

import enums.StatusEvento;


@Entity
public class EventoInst extends Evento {
	public EventoInst(long id, Date duracao, StatusEvento situacao, String descricao, int capacidadeMax, String nome) {
		super(id, duracao, situacao, descricao, capacidadeMax);
		this.nome = nome;
	}

	private String nome;

	public String getNome() {
		return nome;
	}
	public EventoInst() {
		
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

}
