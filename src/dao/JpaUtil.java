package dao;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JpaUtil {
    private static EntityManagerFactory emf;

    public static EntityManagerFactory getEntityManagerFactory() {
            if (emf == null) {
                emf = Persistence.createEntityManagerFactory("DevPU");
            }
            return emf;
    }

    public static void shutdown() {
        emf.close();
    }
}

