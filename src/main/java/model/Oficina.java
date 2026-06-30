package model;

import java.util.Date;
import java.util.List;
import javax.persistence.*;

import enums.StatusAtividade;

@Entity
public class Oficina extends Atividade {
	
	@ElementCollection
	private List<String> materiais;
	public Oficina() {
		
	}

	public Oficina(long id, String nome, Date dataHoraInicio, Date dataHoraFim, StatusAtividade situacao,
			String responsavel, List<String> materiais) {
		super(id, nome, dataHoraInicio, dataHoraFim, situacao, responsavel);
		this.materiais = materiais;
	}

	public List<String> getMateriais() {
		return materiais;
	}

	public void setMateriais(List<String> materiais) {
		this.materiais = materiais;
	}

}
