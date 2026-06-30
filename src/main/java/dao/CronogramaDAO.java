package dao;
import java.util.List;

import javax.persistence.*;

import Util.JpaUtil;
import model.*;

public class CronogramaDAO {

    private EntityManagerFactory emf;
    private EntityManager em;

    public CronogramaDAO() {
        emf = Persistence.createEntityManagerFactory("trabjpafinal");
        em = emf.createEntityManager();
    }

    public void salvar(Cronograma cronograma) {
    	EntityManager em = JpaUtil.getEntityManager();
    	

        em.getTransaction().begin();

        em.persist(cronograma);

        em.getTransaction().commit();
        em.close();
    }
    public Cronograma BuscarPorId(Long id) {

        EntityManager em = JpaUtil.getEntityManager();

        Cronograma cronograma =
                em.find(Cronograma.class, id);

        em.close();

        return cronograma;
    }

    public List<Cronograma> listarTodos() {

        EntityManager em = JpaUtil.getEntityManager();

        List<Cronograma> cronogramas =
                em.createQuery(
                        "SELECT c FROM Cronograma c",
                        Cronograma.class)
                  .getResultList();

        em.close();

        return cronogramas;
    }

    public void remover(Long id) {

        EntityManager em = JpaUtil.getEntityManager();

        Cronograma cronograma =
                em.find(Cronograma.class, id);

        em.getTransaction().begin();

        em.remove(cronograma);

        em.getTransaction().commit();

        em.close();
    }
}
    
