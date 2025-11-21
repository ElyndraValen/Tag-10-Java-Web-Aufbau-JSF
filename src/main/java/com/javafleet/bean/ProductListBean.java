package com.javafleet.bean;

import com.javafleet.entity.Product;
import com.javafleet.service.ProductService;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

/**
 * Product List Managed Bean
 * Java Fleet Systems Consulting - Java Web Aufbau Tag 10
 * 
 * Zeigt alle Produkte an mit AJAX-Suche
 * 
 * @author Elyndra Valen
 */
@Named
@RequestScoped
public class ProductListBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private ProductService productService;

    private List<Product> products;
    private String searchTerm = "";

    @PostConstruct
    public void init() {
        loadProducts();
    }

    /**
     * Produkte laden (alle oder gefiltert nach Suchbegriff)
     */
    private void loadProducts() {
        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            products = productService.findAll();
        } else {
            products = productService.searchByName(searchTerm);
        }
    }

    /**
     * AJAX-Suche durchführen
     */
    public void search() {
        loadProducts();
    }

    /**
     * Produkt löschen mit Reload der Liste
     */
    public String delete(Long id) {
        productService.delete(id);
        loadProducts();
        return null; // Bleibt auf selber Seite
    }

    // Getters and Setters
    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public String getSearchTerm() {
        return searchTerm;
    }

    public void setSearchTerm(String searchTerm) {
        this.searchTerm = searchTerm;
    }

    public int getProductCount() {
        return products != null ? products.size() : 0;
    }
}
