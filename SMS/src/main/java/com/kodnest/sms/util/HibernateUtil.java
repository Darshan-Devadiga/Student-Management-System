package com.kodnest.sms.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

    // Single, shared SessionFactory for the whole app
    private static final SessionFactory sessionFactory = buildSessionFactory();

    // Build the SessionFactory once, when the class is loaded
    private static SessionFactory buildSessionFactory() {
        try {
            // Looks for hibernate.cfg.xml on the classpath (src/main/resources)
            return new Configuration().configure().buildSessionFactory();
        } catch (Throwable ex) {
            System.err.println("Initial SessionFactory creation failed." + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    // Public method to get the single SessionFactory
    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }

    // Optional: clean shutdown hook
    public static void shutdown() {
        if (sessionFactory != null && !sessionFactory.isClosed()) {
            sessionFactory.close();
        }
    }
}
