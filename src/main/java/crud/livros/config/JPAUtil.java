package crud.livros.config;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JPAUtil {
    private static final EntityManagerFactory FACTORY =
        Persistence.createEntityManagerFactory("livros-pu");

    static {
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            if (FACTORY.isOpen()) FACTORY.close();
        }));
    }

    public static EntityManager getEntityManager() {
        return FACTORY.createEntityManager();
    }
}
