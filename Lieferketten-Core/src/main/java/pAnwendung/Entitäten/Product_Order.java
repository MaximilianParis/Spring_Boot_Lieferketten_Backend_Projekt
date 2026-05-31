/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pAnwendung.Entitäten;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

/**
 * Repräsentiert die JPA-Entität einer Produktbestellung (Product Order) im System.
 * Eine Bestellung verknüpft einen Kunden (Client) mit dem von ihm bestellten Produkt.
 *
 * @author maxim

 */
@Entity
public class Product_Order {
    
    /** Die eindeutige Bestellnummer (Primärschlüssel), die automatisch generiert wird. */
    @Id
    @GeneratedValue
    private Long order_number;
    
    /** Der Kunde, welcher diese Bestellung aufgegeben hat. */
    @ManyToOne
    private Customer client;
    
    /** Das in dieser Bestellung ausgewählte Produkt. */
    @ManyToOne
    private Product ordered_product;
    

    /**
     * Konstruktor zur Erstellung einer neuen Produktbestellung.
     * Verknüpft direkt den bestellenden Kunden mit dem gewünschten Produkt.
     *
     * @param client          der Kunde, der die Bestellung aufgibt
     * @param ordered_product das bestellte Produkt
     */
    public Product_Order(Customer client, Product ordered_product) {
        this.client = client;
        this.ordered_product = ordered_product;
    }
    
     /**
     * Konstruktor zur Erstellung einer neuen Produktbestellung.
     */
    public Product_Order() {
    }
         
    
    /**
     * Ruft die eindeutige Bestellnummer (ID) ab.
     *
     * @return die Bestellnummer
     */
    public Long getOrder_number() {
        return order_number;
    }

    /**
     * Setzt die Bestellnummer (ID).
     *
     * @param order_number die neue Bestellnummer
     */
    public void setOrder_number(Long order_number) {
        this.order_number = order_number;
    }
            
    /**
     * Ruft den Kunden ab, der diese Bestellung getätigt hat.
     *
     * @return der Kunde (Client)
     */
    public Customer getClient() {
        return client;
    }

    /**
     * Ordnet die Bestellung einem anderen Kunden zu.
     *
     * @param client der neue Kunde für diese Bestellung
     */
    public void setClient(Customer client) {
        this.client = client;
    }

    /**
     * Ruft das bestellte Produkt ab.
     *
     * @return das bestellte Produkt
     */
    public Product getOrdered_product() {
        return ordered_product;
    }

    /**
     * Ändert das Produkt, welches dieser Bestellung zugeordnet ist.
     *
     * @param ordered_product das neue Produkt für diese Bestellung
     */
    public void setOrdered_product(Product ordered_product) {
        this.ordered_product = ordered_product;
    }
}
