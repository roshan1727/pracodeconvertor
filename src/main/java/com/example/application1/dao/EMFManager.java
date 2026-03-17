package com.example.application1.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 * Singleton manager for JPA EntityManagerFactory in Cloud Foundry (Jakarta EE 9+).
 * Ensures thread-safe access and proper namespace usage for Tomcat 10+.
 */
public class EMFManager {

    private static volatile EMFManager instance;
    private static final Object lock = new Object();

    private final EntityManagerFactory entityManagerFactory;

    private EMFManager() {
        // The persistence unit name must match the one defined in META-INF/persistence.xml
        entityManagerFactory = Persistence.createEntityManagerFactory("application1");
    }

    /**
     * Returns the singleton instance of EMFManager.
     * Uses double-checked locking for thread safety in cloud environments.
     */
    public static EMFManager getInstance() {
        if (instance == null) {
            synchronized (lock) {
                if (instance == null) {
                    instance = new EMFManager();
                }
            }
        }
        return instance;
    }

    /**
     * Provides a new EntityManager from the factory.
     * Throws RuntimeException if factory is not initialized.
     */
    public EntityManager getEntityManager() {
        if (entityManagerFactory == null) {
            throw new IllegalStateException("EntityManagerFactory is not initialized.");
        }
        return entityManagerFactory.createEntityManager();
    }
}