package usuarios.utils;

import java.util.HashMap;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class EntityManagerHelper {
	private static EntityManagerFactory entityManagerFactory;
    private static final ThreadLocal<EntityManager> entityManagerHolder;

    static {
        // 1. Construir mapa de propiedades desde variables de entorno
        Map<String, String> props = new HashMap<>();

        String dbUrl = System.getenv("DB_URL");
        if (dbUrl != null) {
            props.put("javax.persistence.jdbc.url", dbUrl);
        }

        String dbUser = System.getenv("DB_USER");
        if (dbUser != null) {
            props.put("javax.persistence.jdbc.user", dbUser);
        }

        String dbPassword = System.getenv("DB_PASSWORD");
        if (dbPassword != null) {
            props.put("javax.persistence.jdbc.password", dbPassword);
        }

        String dbDriver = System.getenv("DB_DRIVER");
        if (dbDriver != null) {
            props.put("javax.persistence.jdbc.driver", dbDriver);
        }

        // 2. Crear la factoría con o sin propiedades sobrescritas
        if (props.isEmpty()) {
            // Usa los valores del persistence.xml (localhost, root, etc.)
            entityManagerFactory = Persistence.createEntityManagerFactory("segundum");
        } else {
            // Sobrescribe con las variables de entorno (para Docker)
            entityManagerFactory = Persistence.createEntityManagerFactory("segundum", props);
        }

        entityManagerHolder = new ThreadLocal<EntityManager>();
    }

    public static EntityManager getEntityManager() {
        EntityManager entityManager = entityManagerHolder.get();
        if (entityManager == null || !entityManager.isOpen()) {
            entityManager = entityManagerFactory.createEntityManager();
            entityManagerHolder.set(entityManager);
        }
        return entityManager;
    }

    public static void closeEntityManager() {
        EntityManager entityManager = entityManagerHolder.get();
        if (entityManager != null) {
            entityManagerHolder.set(null);
            entityManager.close();
        }
    }
}