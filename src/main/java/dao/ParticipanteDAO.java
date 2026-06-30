package dao;
import java.util.List;

import javax.persistence.*;

import Util.JpaUtil;
import model.*;
public class ParticipanteDAO {
	public void salvar(Participante participante) {
		EntityManager em = JpaUtil.getEntityManager();
		em.getTransaction().begin();
		em.persist(participante);
		em.getTransaction().commit();
		em.close();
	}
	public Participante buscarPoId(Long id) {
		EntityManager em = JpaUtil.getEntityManager();
		
		Participante p = em.find(Participante.class,id);
		
		em.close();
		return p;
		
	}
	
	public List<Participante> listarTodos(){
		EntityManager em = JpaUtil.getEntityManager();
		List<Participante> participante =em.createQuery("SELECT p FROM particpante p", Participante.class).getResultList();	
		
		em.close();
		
		return participante;
	}
	public void remover(Long id) {

	    EntityManager em = JpaUtil.getEntityManager();

	    Participante participante =
	            em.find(Participante.class, id);

	    em.getTransaction().begin();

	    em.remove(participante);

	    em.getTransaction().commit();

	    em.close();
	}

}
