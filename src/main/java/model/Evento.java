package model;

import java.util.Date;
import java.util.List;

import javax.persistence.*;
import enums.StatusEvento;

/*
 * Fiz com JOINED porque separa os
 * atributos da classe pai e das clases filhas em tabelas diferentes,
 * evitando colunas nulas e repitidas.
 */

@Entity
//JOINED foi usado para separar os dados da classe pai e das subclasses
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Evento {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Temporal(TemporalType.DATE)
	private Date duracao;
	
	@Enumerated(EnumType.STRING)
	private StatusEvento situacao;
	
	private String descricao;
	
	
	 // Relacionamento bidirecional 1:1.
	 // Um evento possui um cronograma.
	@OneToOne
	private Cronograma cronograma;
	
	public void setId(Long id) {
		this.id = id;
	}
	
	// Um evento pode ter várias inscrições.

	@OneToMany(mappedBy = "evento")
	private List<Inscricao> inscricao;
	
	//Evento.setCronograma(cronograma);
	
	
	public Cronograma getCronograma() {
		return cronograma;
	}

	public void setCronograma(Cronograma cronograma) {
		this.cronograma = cronograma;
	}

	public List<Inscricao> getInscricao() {
		return inscricao;
	}

	public void setInscricao(List<Inscricao> inscricao) {
		this.inscricao = inscricao;
	}

	public Evento() {
		
	}
	
	public Evento(long id, Date duracao, StatusEvento situacao, String descricao, int capacidadeMax) {
		super();
		this.id = id;
		this.duracao = duracao;
		this.situacao = situacao;
		this.descricao = descricao;
		this.capacidadeMax = capacidadeMax;
	}
	

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public Date getDuracao() {
		return duracao;
	}

	public void setDuracao(Date duracao) {
		this.duracao = duracao;
	}

	public StatusEvento getSituacao() {
		return situacao;
	}

	public void setSituacao(StatusEvento situacao) {
		this.situacao = situacao;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public int getCapacidadeMax() {
		return capacidadeMax;
	}

	public void setCapacidadeMax(int capacidadeMax) {
		this.capacidadeMax = capacidadeMax;
	}

	private int capacidadeMax;
	

   
}
