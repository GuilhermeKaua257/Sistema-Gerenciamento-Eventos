package model;

import java.util.Date;
import java.util.List;
import enums.TipoParticipante;
import javax.persistence.*;

@Entity
public class Participante {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	private String nome;
	
	@ElementCollection
	private List<String> emails;
	
	@Enumerated(EnumType.STRING)
	private TipoParticipante tipo;
	
	 /* Um participante pode realizar várias inscrições,
	 * porém cada inscrição pertence a um único participante.
	 */
	@OneToMany(mappedBy = "participante")
	private List<Inscricao>iscricao;
	
	
	public long getId() {
		return id;
	}
	public Participante(){
		
	}


	public Participante(long id, String nome, List<String> emails, TipoParticipante tipo, Date dataCadastro) {
		super();
		this.id = id;
		this.nome = nome;
		this.emails = emails;
		this.tipo = tipo;
		this.dataCadastro = dataCadastro;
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


	public List<String> getEmails() {
		return emails;
	}


	public void setEmails(List<String> emails) {
		this.emails = emails;
	}


	public TipoParticipante getTipo() {
		return tipo;
	}


	public void setTipo(TipoParticipante tipo) {
		this.tipo = tipo;
	}


	public Date getDateCadastro() {
		return dataCadastro;
	}
	


	public void setDateCadastro(Date dataCadastro) {
		this.dataCadastro = dataCadastro;
	}


	@Temporal(TemporalType.DATE)
	private Date dataCadastro;
	
	

}
