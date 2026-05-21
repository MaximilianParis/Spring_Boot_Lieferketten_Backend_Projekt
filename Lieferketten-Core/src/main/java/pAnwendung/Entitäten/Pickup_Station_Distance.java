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
 *
 * @author maxim
 */


@Entity
public class Pickup_Station_Distance {

    @Id
    @GeneratedValue
    private Long id;

    @ManyToOne
    private Pickup_Station stationA;

    @ManyToOne
    private Pickup_Station stationB;

    private Integer distance;
  
    public Pickup_Station_Distance(
            Pickup_Station stationA,
            Pickup_Station stationB,
            Integer distance
    ) {

        // Symmetrie erzwingen
        if (stationA.getStation_number() < stationB.getStation_number()) {
            this.stationA = stationA;
            this.stationB = stationB;
        } else {
            this.stationA = stationB;
            this.stationB = stationA;
        }
       

        this.distance = distance;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Pickup_Station getStationA() {
        return stationA;
    }

    public void setStationA(Pickup_Station stationA) {
        this.stationA = stationA;
    }

    public Pickup_Station getStationB() {
        return stationB;
    }

    public void setStationB(Pickup_Station stationB) {
        this.stationB = stationB;
    }

    public Integer getDistance() {
        return distance;
    }

    public void setDistance(Integer distance) {
        this.distance = distance;
    }

   
}