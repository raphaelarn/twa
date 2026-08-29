package com.example.gestion.config;

import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;

public class HibernateUtil {

    private static final SessionFactory sessionFactory = buildSessionFactory();

    private static SessionFactory buildSessionFactory() {
        try {
            Configuration configuration = new Configuration().configure();

            // Surcharge par variables d'environnement si présentes
            String host = System.getenv("DB_HOST");
            String port = System.getenv("DB_PORT");
            String name = System.getenv("DB_NAME");
            String user = System.getenv("DB_USER");
            String password = System.getenv("DB_PASSWORD");

            if (host != null && port != null && name != null) {
                String url = "jdbc:postgresql://" + host + ":" + port + "/" + name;
                configuration.setProperty("hibernate.connection.url", url);
            }
            if (user != null) {
                configuration.setProperty("hibernate.connection.username", user);
            }
            if (password != null) {
                configuration.setProperty("hibernate.connection.password", password);
            }

            ServiceRegistry registry = new StandardServiceRegistryBuilder()
                    .applySettings(configuration.getProperties())
                    .build();

            return configuration.buildSessionFactory(registry);
        } catch (Exception e) {
            throw new ExceptionInInitializerError("Erreur initialisation Hibernate : " + e);
        }
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }

    public static void shutdown() {
        if (sessionFactory != null && !sessionFactory.isClosed()) {
            sessionFactory.close();
        }
    }
}
