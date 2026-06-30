package model;

import java.util.Date;
import javax.persistence.*;

import enums.StatusInscricao;
@Entity
public class Inscricao {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	@Temporal(TemporalType.DATE)
	private Date data;
	
	@Enumerated(EnumType.STRING)
	private StatusInscricao situacao;
	
	public Inscricao(long id, Date data, StatusInscricao situacao, Evento evento, Participante participante) {
		super();
		this.id = id;
		this.data = data;
		this.situacao = situacao;
		this.evento = evento;
		this.participante = participante;
	}
	public Inscricao() {
		
	}

	@ManyToOne
	private Evento evento;
	
	@ManyToOne
	private Participante participante;

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public Date getData() {
		return data;
	}

	public void setData(Date data) {
		this.data = data;
	}

	public StatusInscricao getSituacao() {
		return situacao;
	}

	public void setSituacao(StatusInscricao situacao) {
		this.situacao = situacao;
	}

	public Evento getEvento() {
		return evento;
	}

	public void setEvento(Evento evento) {
		this.evento = evento;
	}

	public Participante getParticipante() {
		return participante;
	}

	public void setParticipante(Participante participante) {
		this.participante = participante;
	}
	

}
