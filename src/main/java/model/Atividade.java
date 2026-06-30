package model;

import java.util.Date;

import enums.StatusAtividade;
import javax.persistence.*;
/*
 * utilizei a mesma logica do evento JOINED porque Palestra e Oficina
 * tem características diferentes . ai assim atributos
 * comuns ficam na tabela Atividade e os específicos ficam nas
 * tabelas das subclasses.
 */

@Entity
//JOINED permite armazenar os dados comuns e específicos em tabelas separadas.
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Atividade {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private String nome;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataHoraInicio;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataHoraFim;
	
	public Atividade() {
		
	}
	@ManyToOne
	private Cronograma cronograma;
	
	public Cronograma getCronograma() {
		return cronograma;
	}

	public void setCronograma(Cronograma cronograma) {
		this.cronograma = cronograma;
	}

	public Atividade(long id, String nome, Date dataHoraInicio, Date dataHoraFim, StatusAtividade situacao,
			String responsavel) {
		super();
		this.id = id;
		this.nome = nome;
		this.dataHoraInicio = dataHoraInicio;
		this.dataHoraFim = dataHoraFim;
		this.situacao = situacao;
		this.responsavel = responsavel;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Date getDataHoraInicio() {
		return dataHoraInicio;
	}

	public void setDataHoraInicio(Date dataHoraInicio) {
		this.dataHoraInicio = dataHoraInicio;
	}

	public Date getDataHoraFim() {
		return dataHoraFim;
	}

	public void setDataHoraFim(Date dataHoraFim) {
		this.dataHoraFim = dataHoraFim;
	}

	public StatusAtividade getSituacao() {
		return situacao;
	}

	public void setSituacao(StatusAtividade situacao) {
		this.situacao = situacao;
	}

	public String getResponsavel() {
		return responsavel;
	}

	public void setResponsavel(String responsavel) {
		this.responsavel = responsavel;
	}

	@Enumerated(EnumType.STRING)
	private StatusAtividade situacao;
	
	private String responsavel;

}
