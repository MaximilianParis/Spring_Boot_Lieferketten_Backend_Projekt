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
 * Repräsentiert die JPA-Entität für die Distanz zwischen zwei Abholstationen.
 * Um redundante Datensätze in einer symmetrischen Matrix zu vermeiden, erzwingt 
 * der Konstruktor eine feste Sortierung der Stationspaare anhand ihrer IDs.
 *
 * @author maxim

 */
@Entity
public class Pickup_Station_Distance {

    /** Die eindeutige ID (Primärschlüssel) des Distanzeintrags, die automatisch generiert wird. */
    @Id
    @GeneratedValue
    private Long id;

    /** Die erste Abholstation des Paares (besitzt strukturell immer die kleinere Stationsnummer). */
    @ManyToOne
    private Pickup_Station stationA;

    /** Die zweite Abholstation des Paares (besitzt strukturell immer die größere Stationsnummer). */
    @ManyToOne
    private Pickup_Station stationB;

    /** Die Entfernung bzw. Distanz zwischen den beiden Abholstationen. */
    private Integer distance;
  
    /**
     * Konstruktor zur Erstellung eines Distanzeintrags zwischen zwei Stationen.
     * Ordnet die Stationen automatisch so an, dass {@code stationA} immer die 
     * kleinere Stationsnummer besitzt, um Symmetrie und Eindeutigkeit in der 
     * Datenbank zu garantieren.
     *
     * @param stationA die erste beteiligte Abholstation
     * @param stationB die zweite beteiligte Abholstation
     * @param distance der numerische Distanzwert zwischen den Stationen
     */
    public Pickup_Station_Distance(
            Pickup_Station stationA,
            Pickup_Station stationB,
            Integer distance
    ) {

        // Symmetrie erzwingen anhand der Stationsnummern
        if (stationA.getStation_number() < stationB.getStation_number()) {
            this.stationA = stationA;
            this.stationB = stationB;
        } else {
            this.stationA = stationB;
            this.stationB = stationA;
        }
       
        this.distance = distance;
    }
    
    
     /**
     * Konstruktor zur Erstellung eines Distanzeintrags zwischen zwei Stationen.
     */
  
    public Pickup_Station_Distance() {
    }
    
    

    /**
     * Ruft die eindeutige ID des Distanzeintrags ab.
     *
     * @return die ID des Eintrags
     */
    public Long getId() {
        return id;
    }

    /**
     * Setzt die ID des Distanzeintrags.
     *
     * @param id die neue ID
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Ruft die erste Abholstation (mit der kleineren ID) ab.
     *
     * @return die Abholstation A
     */
    public Pickup_Station getStationA() {
        return stationA;
    }

    /**
     * Setzt die erste Abholstation.
     *
     * @param stationA die neue Abholstation A
     */
    public void setStationA(Pickup_Station stationA) {
        this.stationA = stationA;
    }

    /**
     * Ruft die zweite Abholstation (mit der größeren ID) ab.
     *
     * @return die Abholstation B
     */
    public Pickup_Station getStationB() {
        return stationB;
    }

    /**
     * Setzt die zweite Abholstation.
     *
     * @param stationB die neue Abholstation B
     */
    public void setStationB(Pickup_Station stationB) {
        this.stationB = stationB;
    }

    /**
     * Ruft den Distanzwert ab.
     *
     * @return die Distanz
     */
    public Integer getDistance() {
        return distance;
    }

    /**
     * Setzt den Distanzwert.
     *
     * @param distance die neue Distanz
     */
    public void setDistance(Integer distance) {
        this.distance = distance;
    }
}
