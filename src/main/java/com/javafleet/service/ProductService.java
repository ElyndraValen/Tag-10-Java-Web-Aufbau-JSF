package com.javafleet.service;

import com.javafleet.entity.Product;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import java.util.List;

/**
 * Product Service - Business Logic Layer
 * Java Fleet Systems Consulting - Java Web Aufbau Tag 10
 * 
 * @author Elyndra Valen
 */
@Stateless
public class ProductService {

    @PersistenceContext(unitName = "JavaFleetPU")
    private EntityManager em;

    /**
     * Alle Produkte finden
     */
    public List<Product> findAll() {
        TypedQuery<Product> query = em.createNamedQuery("Product.findAll", Product.class);
        return query.getResultList();
    }

    /**
     * Produkt anhand ID finden
     */
    public Product findById(Long id) {
        return em.find(Product.class, id);
    }

    /**
     * Produkte nach Name suchen (Teilstring-Suche)
     */
    public List<Product> searchByName(String searchTerm) {
        TypedQuery<Product> query = em.createNamedQuery("Product.searchByName", Product.class);
        query.setParameter("searchTerm", searchTerm);
        return query.getResultList();
    }

    /**
     * Neues Produkt erstellen
     */
    public Product create(Product product) {
        em.persist(product);
        return product;
    }

    /**
     * Bestehendes Produkt aktualisieren
     */
    public Product update(Product product) {
        return em.merge(product);
    }

    /**
     * Produkt löschen
     */
    public void delete(Long id) {
        Product product = findById(id);
        if (product != null) {
            em.remove(product);
        }
    }

    /**
     * Gesamtanzahl der Produkte
     */
    public long count() {
        return em.createQuery("SELECT COUNT(p) FROM Product p", Long.class)
                .getSingleResult();
    }
}
