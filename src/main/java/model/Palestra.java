package model;
import java.util.Date;

import javax.persistence.Entity;

import enums.StatusAtividade;

@Entity
public class Palestra  extends Atividade{
	public Palestra(long id, String nome, Date dataHoraInicio, Date dataHoraFim, StatusAtividade situacao,
			String responsavel, String especialidade) {
		super(id, nome, dataHoraInicio, dataHoraFim, situacao, responsavel);
		this.setEspecialidade(especialidade);
	}
	public Palestra() {
		
	}

	public String getEspecialidade() {
		return especialidade;
	}
	public void setEspecialidade(String especialidade) {
		this.especialidade = especialidade;
	}

	private String especialidade;

}
