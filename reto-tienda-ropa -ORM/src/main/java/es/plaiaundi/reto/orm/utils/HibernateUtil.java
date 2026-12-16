package es.plaiaundi.reto.orm.utils;

import org.hibernate.SessionFactory;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

public final class HibernateUtil {

    private static SessionFactory sessionFactory;

    private HibernateUtil() {
    }

    // Crea el SessionFactory la primera vez que se pide leyendo hibernate.cfg.xml
    public static synchronized SessionFactory getSessionFactory() {
        if (sessionFactory == null) {
            StandardServiceRegistry registro = new StandardServiceRegistryBuilder().configure().build();
            try {
                sessionFactory = new MetadataSources(registro).buildMetadata().buildSessionFactory();
            } catch (Exception e) {
                // Si falla la configuracion o la conexion, destruimos el registro
                StandardServiceRegistryBuilder.destroy(registro);
                throw new RuntimeException(e);
            }
        }
        return sessionFactory;
    }

    // Cierra la factoria de sesiones al salir del programa
    public static synchronized void cerrar() {
        if (sessionFactory != null && !sessionFactory.isClosed()) {
            sessionFactory.close();
        }
        sessionFactory = null;
    }
}