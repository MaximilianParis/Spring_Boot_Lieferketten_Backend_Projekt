/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pAnwendung.Entitäten;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

/**
 * Repräsentiert die JPA-Entität eines Produkts (Product) im System.
 * Ein Produkt ist durch eine eindeutige Produktnummer, einen Preis 
 * und einen Produktnamen definiert.
 *
 * @author maxim

 */
@Entity
public class Product {
    
    /** Die eindeutige Produktnummer (Primärschlüssel), die automatisch generiert wird. */
    @Id
    @GeneratedValue
    private Long product_number;
    
    /** Der Preis des Produkts. */
    private double price;
    
    /** Der Name bzw. die Bezeichnung des Produkts. */
    private String product_name;

    /**
     * Konstruktor zur Erstellung eines neuen Produkts mit Preis und Name.
     *
     * @param price        der Preis des Produkts
     * @param product_name der Name des Produkts
     */
    public Product(double price, String product_name) {
        this.price = price;
        this.product_name = product_name;
    }
    /**
     * Konstruktor zur Erstellung eines neuen Produkts
     */
    public Product() {
    }
    
    
       
    /**
     * Ruft die eindeutige Produktnummer (ID) ab.
     *
     * @return die Produktnummer
     */
    public Long getProduct_number() {
        return product_number;
    }

    /**
     * Setzt die Produktnummer (ID).
     *
     * @param product_number die neue Produktnummer
     */
    public void setProduct_number(Long product_number) {
        this.product_number = product_number;
    }

    /**
     * Ruft den Preis des Produkts ab.
     *
     * @return der Produktpreis
     */
    public double getPrice() {
        return price;
    }

    /**
     * Setzt den Preis des Produkts.
     *
     * @param price der neue Produktpreis
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * Ruft den Namen des Produkts ab.
     *
     * @return der Produktname
     */
    public String getProduct_name() {
        return product_name;
    }

    /**
     * Setzt den Namen des Produkts.
     *
     * @param product_name der neue Produktname
     */
    public void setProduct_name(String product_name) {
        this.product_name = product_name;
    }
}
