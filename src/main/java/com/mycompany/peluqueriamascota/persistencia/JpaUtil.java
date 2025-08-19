
package com.mycompany.peluqueriamascota.persistencia;

/**
 *
 * @author Bitia
 */
import io.github.cdimascio.dotenv.Dotenv;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import java.util.HashMap;
import java.util.Map;

public class JpaUtil {
    private static EntityManagerFactory emf;

    static {
        try {
            Dotenv dotenv = Dotenv.configure()
                                  .ignoreIfMissing()
                                  .load();

            String url = dotenv.get("DB_URL");
            String user = dotenv.get("DB_USER");
            String pass = dotenv.get("DB_PASS");
            String driver = dotenv.get("DB_DRIVER");
            String ddl = dotenv.get("JPA_DDL");
            
            System.out.println("DB_URL=" + url);
            System.out.println("DB_USER=" + user);
            System.out.println("DB_PASS=" + pass);

            if (url == null || user == null || pass == null || driver == null) {
                throw new IllegalStateException("Faltan variables de entorno en .env");
            }

            Map<String, String> properties = new HashMap<>();
            properties.put("javax.persistence.jdbc.url", url);
            properties.put("javax.persistence.jdbc.user", user);
            properties.put("javax.persistence.jdbc.password", pass);
            properties.put("javax.persistence.jdbc.driver", driver);
            properties.put("javax.persistence.schema-generation.database.action", ddl);

            emf = Persistence.createEntityManagerFactory("peluCaninaPU", properties);

        } catch (Exception e) {
            throw new RuntimeException("Error al inicializar EntityManagerFactory", e);
        }
    }

    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public static void close() {
        if (emf != null && emf.isOpen()) {
            emf.close();
            // comentario
        }
    }
}
