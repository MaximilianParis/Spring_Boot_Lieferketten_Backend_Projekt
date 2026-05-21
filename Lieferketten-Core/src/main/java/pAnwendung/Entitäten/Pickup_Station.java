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
 *
 * @author maxim
 */
@Entity
public class Pickup_Station {
   
    @Id
    @GeneratedValue
    private Long station_number;
    private String name;
    @OneToMany(cascade = CascadeType.ALL)
    private List<Product_Order> Orders;

    public Pickup_Station(String name) {
        this.name = name;
    }

    public Long getStation_number() {
        return station_number;
    }

    public void setStation_number(Long station_number) {
        this.station_number = station_number;
    }
         
    public List<Product_Order> getOrders() {
        return Orders;
    }

    public void setOrders(List<Product_Order> Orders) {
        this.Orders = Orders;
    }
      
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

  
    
    
    
}
