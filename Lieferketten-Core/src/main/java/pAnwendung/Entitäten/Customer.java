/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pAnwendung.Entitäten;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import java.util.ArrayList;
import java.util.List;

/**
 * Repräsentiert die JPA-Entität eines Kunden (Customer) im System. Ein Kunde
 * besitzt einen Namen, eine zugeordnete Standard-Abholstation und eine Liste
 * von getätigten Produktbestellungen.
 *
 * @author maxim
 *
 */
@Entity
public class Customer {

    /**
     * Der Name des Kunden.
     */
    private String name;

    /**
     * Die eindeutige Kundennummer (Primärschlüssel), die automatisch generiert
     * wird.
     */
    @Id
    @GeneratedValue
    private Long customer_number;

    /**
     * Die dem Kunden primär zugeordnete Abholstation für Bestellungen.
     */
    @ManyToOne
    private Pickup_Station order_pickup_station;

    /**
     * Die Liste aller vom Kunden getätigten Bestellungen mit kaskadierendem
     * Löschen/Speichern.
     */
    @OneToMany(mappedBy = "client", cascade = CascadeType.ALL)
    private List<Product_Order> order_list;

    /**
     * Konstruktor zur Erstellung eines neuen Kunden mit Name und zugeordneter
     * Abholstation. Initialisiert zudem die leere Bestellliste.
     *
     * @param name der Name des Kunden
     * @param order_pickup_station die zugewiesene Abholstation
     */
    public Customer(String name, Pickup_Station order_pickup_station) {
        this.name = name;
        this.order_pickup_station = order_pickup_station;
        this.order_list = new ArrayList<>();
    }

    /**
     * Konstruktor zur Erstellung eines neuen Kunden
     */
    public Customer() {
    }

    /**
     * Ruft den Namen des Kunden ab.
     *
     * @return der Name des Kunden
     */
    public String getName() {
        return name;
    }

    /**
     * Setzt den Namen des Kunden.
     *
     * @param name der neue Name des Kunden
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Ruft die eindeutige Kundennummer (ID) ab.
     *
     * @return die Kundennummer
     */
    public Long getCustomer_number() {
        return customer_number;
    }

    /**
     * Setzt die Kundennummer (ID).
     *
     * @param customer_number die neue Kundennummer
     */
    public void setCustomer_number(Long customer_number) {
        this.customer_number = customer_number;
    }

    /**
     * Fügt der Bestellhistorie des Kunden eine neue Produktbestellung hinzu.
     *
     * @param order die hinzuzufügende Bestellung
     */
    public void addOrder(Product_Order order) {
        order_list.add(order);
    }

    /**
     * Ruft die dem Kunden zugeordnete Abholstation ab.
     *
     * @return die zugeordnete Abholstation
     */
    public Pickup_Station getOrder_pickup_station() {
        return order_pickup_station;
    }

    /**
     * Setzt die dem Kunden zugeordnete Abholstation.
     *
     * @param order_pickup_station die neue Abholstation
     */
    public void setOrder_pickup_station(Pickup_Station order_pickup_station) {
        this.order_pickup_station = order_pickup_station;
    }

    /**
     * Ruft die Liste aller Bestellungen des Kunden ab.
     *
     * @return die Liste der Produktbestellungen
     */
    public List<Product_Order> getOrder_list() {
        return order_list;
    }

    /**
     * Ersetzt die gesamte Bestellliste des Kunden.
     *
     * @param order_list die neue Liste von Produktbestellungen
     */
    public void setOrder_list(List<Product_Order> order_list) {
        this.order_list = order_list;
    }
}
