package dao;
import model.*;

import java.util.List;

import javax.persistence.*;

import Util.JpaUtil;

public class EventoDAO {
	private EntityManagerFactory emf;
	private EntityManager em;
	
	public EventoDAO() {
	
		emf = Persistence.createEntityManagerFactory("trabjpafinal");
		em = emf.createEntityManager();
	}
	
	public void salvar(Evento evento) {
		EntityManager em = JpaUtil.getEntityManager();
		em.getTransaction().begin();
		em.persist(evento);
		em.getTransaction().commit();
		em.close();
	}
	
	public Evento buscarEventoNome(String nome) {
		EntityManager em = JpaUtil.getEntityManager();
		
		EventoInst evento = em.createQuery("SELECT e FROM EventoInst e WHERE e.nome = :nome",EventoInst.class)
.setParameter("nome",nome).getSingleResult();
		em.close();
		
		return evento;
	}
	
	public List<EventoInst> listarTodos(){
		EntityManager em = JpaUtil.getEntityManager();
		
		List<EventoInst> evento = em.createQuery("SELECT e from EventoInst e",EventoInst.class).getResultList();
		
		em.close();
		return evento;
		
	}
	public void removerPorNome(String nome) {

	    EntityManager em = JpaUtil.getEntityManager();

	    EventoInst evento = em.createQuery(
	            "SELECT e FROM EventoInst e WHERE e.nome = :nome",EventoInst.class).setParameter("nome", nome).getSingleResult();

	    em.getTransaction().begin();

	    em.remove(evento);

	    em.getTransaction().commit();

	    em.close();
	}
	
	

}
