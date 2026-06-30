package Util;
import javax.persistence.*;


public class JpaUtil {

    private static EntityManagerFactory emf =
        Persistence.createEntityManagerFactory("trabjpafinal");

    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }
}