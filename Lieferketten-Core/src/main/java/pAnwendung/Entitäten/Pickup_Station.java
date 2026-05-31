/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pAnwendung.Entitäten;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import java.util.List;

/**
 * Repräsentiert die JPA-Entität einer Abholstation (Pickup Station) im System.
 * Jede Station besitzt eine eindeutige Stationsnummer, einen Namen und eine 
 * Liste der ihr zugewiesenen Produktbestellungen.
 *
 * @author maxim

 */
@Entity
public class Pickup_Station {
   
    /** Die eindeutige Stationsnummer (Primärschlüssel), die automatisch generiert wird. */
    @Id
    @GeneratedValue
    private Long station_number;
    
    /** Der Name bzw. die Bezeichnung der Abholstation. */
    private String name;
    
    /** Die Liste aller Bestellungen, die dieser Abholstation zugeordnet sind, mit kaskadierenden Operationen. */
    @OneToMany(cascade = CascadeType.ALL)
    private List<Product_Order> Orders;

    /**
     * Konstruktor zur Erstellung einer neuen Abholstation mit einem definierten Namen.
     *
     * @param name der Name der Abholstation
     */
    public Pickup_Station(String name) {
        this.name = name;
    }
    /**
     * Konstruktor zur Erstellung einer neuen Abholstation mit einem definierten Namen.
     */
    public Pickup_Station() {
    }
    
    

    /**
     * Ruft die eindeutige Stationsnummer (ID) ab.
     *
     * @return die Stationsnummer
     */
    public Long getStation_number() {
        return station_number;
    }

    /**
     * Setzt die Stationsnummer (ID).
     *
     * @param station_number die neue Stationsnummer
     */
    public void setStation_number(Long station_number) {
        this.station_number = station_number;
    }
         
    /**
     * Ruft die Liste der dieser Station zugeordneten Produktbestellungen ab.
     *
     * @return die Liste der Bestellungen
     */
    public List<Product_Order> getOrders() {
        return Orders;
    }

    /**
     * Setzt oder ersetzt die Liste der Bestellungen dieser Station.
     *
     * @param Orders die neue Liste von Produktbestellungen
     */
    public void setOrders(List<Product_Order> Orders) {
        this.Orders = Orders;
    }
      
    /**
     * Ruft den Namen der Abholstation ab.
     *
     * @return der Name der Station
     */
    public String getName() {
        return name;
    }

    /**
     * Setzt den Namen der Abholstation.
     *
     * @param name der neue Name für die Station
     */
    public void setName(String name) {
        this.name = name;
    }
}
