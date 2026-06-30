package dao;
import java.util.List;

import javax.persistence.*;

import Util.JpaUtil;
import model.*;

public class InscricaoDAO {

  
    public void salvar(Inscricao inscricao) {
    	EntityManager em=JpaUtil.getEntityManager(); 

        em.getTransaction().begin();

        em.persist(inscricao);

        em.getTransaction().commit();
        em.close();
    }
    public Inscricao buscarPorId(Long id) {
    	EntityManager em=JpaUtil.getEntityManager(); 
    	
    	Inscricao inscricao =
                em.find(Inscricao.class, id);

        em.close();

        return inscricao;
    }
    public List<Inscricao> listarTodas() {

        EntityManager em = JpaUtil.getEntityManager();

        List<Inscricao> inscricoes =
                em.createQuery(
                        "SELECT i FROM Inscricao i",
                        Inscricao.class)
                  .getResultList();

        em.close();

        return inscricoes;
    }
    
    public void remover(Long id) {

        EntityManager em = JpaUtil.getEntityManager();

        Inscricao inscricao =
                em.find(Inscricao.class, id);

        em.getTransaction().begin();

        em.remove(inscricao);

        em.getTransaction().commit();

        em.close();
    }
    

}