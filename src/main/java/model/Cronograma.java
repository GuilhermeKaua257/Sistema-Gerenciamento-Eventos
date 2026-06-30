package model;

import java.util.Date;
import java.util.List;

import javax.persistence.*;


@Entity
public class Cronograma {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date datainicio;
	
	@Temporal(TemporalType.TIMESTAMP)
	private Date datafim;
	
	public Cronograma(){
		
	}
	
	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public Date getDatainicio() {
		return datainicio;
	}

	public void setDatainicio(Date datainicio) {
		this.datainicio = datainicio;
	}

	public Date getDatafim() {
		return datafim;
	}

	public void setDatafim(Date datafim) {
		this.datafim = datafim;
	}

	public Evento getEvento() {
		return evento;
	}

	public void setEvento(Evento evento) {
		this.evento = evento;
	}

	public List<Atividade> getAtividades() {
		return atividade;
	}

	public void setAtividade(List<Atividade> atividade) {
		this.atividade = atividade;
	}

	public Cronograma(long id, Date datainicio, Date datafim, Evento evento, List<Atividade> atividade) {
		super();
		this.id = id;
		this.datainicio = datainicio;
		this.datafim = datafim;
		this.evento = evento;
		this.atividade = atividade;
	}

	@OneToOne
	private Evento evento;
	
	
	/*
	 * Um cronograma é composto por várias atividades.
	 * Cada atividade pertence a um único cronograma.
	 * O relacionamento é bidirecional para facilitar consultas.
	 */
	@OneToMany(mappedBy = "cronograma")
	private List<Atividade> atividade;

}
