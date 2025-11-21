package com.javafleet.bean;

import com.javafleet.entity.Product;
import com.javafleet.service.ProductService;
import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Map;

/**
 * Product Edit Managed Bean
 * Java Fleet Systems Consulting - Java Web Aufbau Tag 10
 * 
 * Verwaltet Create und Update von Produkten
 * 
 * @author Elyndra Valen
 */
@Named
@ViewScoped
public class ProductEditBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private ProductService productService;

    private Product product;
    private boolean editMode = false;

    @PostConstruct
    public void init() {
        Map<String, String> params = FacesContext.getCurrentInstance()
                .getExternalContext()
                .getRequestParameterMap();

        String idParam = params.get("id");

        if (idParam != null && !idParam.isEmpty()) {
            // Edit-Modus: Bestehendes Produkt laden
            try {
                Long id = Long.parseLong(idParam);
                product = productService.findById(id);
                editMode = true;

                if (product == null) {
                    addErrorMessage("Produkt mit ID " + id + " nicht gefunden!");
                    product = new Product();
                    editMode = false;
                }
            } catch (NumberFormatException e) {
                addErrorMessage("Ungültige Produkt-ID!");
                product = new Product();
                editMode = false;
            }
        } else {
            // Create-Modus: Neues Produkt
            product = new Product();
            product.setPrice(BigDecimal.ZERO);
            product.setStock(0);
            editMode = false;
        }
    }

    /**
     * Produkt speichern (Create oder Update)
     */
    public String save() {
        try {
            if (editMode) {
                productService.update(product);
                addInfoMessage("Produkt erfolgreich aktualisiert!");
            } else {
                productService.create(product);
                addInfoMessage("Produkt erfolgreich erstellt!");
            }
            return "product-list?faces-redirect=true";
        } catch (Exception e) {
            addErrorMessage("Fehler beim Speichern: " + e.getMessage());
            return null;
        }
    }

    /**
     * Abbrechen - zurück zur Liste
     */
    public String cancel() {
        return "product-list?faces-redirect=true";
    }

    /**
     * Erfolgs-Nachricht hinzufügen
     */
    private void addInfoMessage(String message) {
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_INFO, message, null));
    }

    /**
     * Fehler-Nachricht hinzufügen
     */
    private void addErrorMessage(String message) {
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR, message, null));
    }

    // Getters and Setters
    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public boolean isEditMode() {
        return editMode;
    }

    public void setEditMode(boolean editMode) {
        this.editMode = editMode;
    }

    public String getPageTitle() {
        return editMode ? "Produkt bearbeiten" : "Neues Produkt erstellen";
    }

    public String getSubmitButtonLabel() {
        return editMode ? "Aktualisieren" : "Erstellen";
    }
}
