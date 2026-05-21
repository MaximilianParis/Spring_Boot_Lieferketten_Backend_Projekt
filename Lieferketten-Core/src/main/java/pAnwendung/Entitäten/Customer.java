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
 *
 * @author maxim
 */
@Entity
public class Customer {
    private String name;
    @Id
    @GeneratedValue
    private Long customer_number;
    @ManyToOne
    private Pickup_Station order_pickup_station;
    @OneToMany(mappedBy = "client", cascade = CascadeType.ALL)
    private List<Product_Order> order_list;

    public Customer(String name, Pickup_Station order_pickup_station) {
        this.name = name;
        this.order_pickup_station = order_pickup_station;
        this.order_list=new ArrayList<>();
    }
           
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getCustomer_number() {
        return customer_number;
    }

    public void setCustomer_number(Long customer_number) {
        this.customer_number = customer_number;
    }
    
    public void addOrder(Product_Order order) {
        order_list.add(order);
      }
  
    public Pickup_Station getOrder_pickup_station() {
        return order_pickup_station;
    }

    public void setOrder_pickup_station(Pickup_Station order_pickup_station) {
        this.order_pickup_station = order_pickup_station;
    }

    public List<Product_Order> getOrder_list() {
        return order_list;
    }

    public void setOrder_list(List<Product_Order> order_list) {
        this.order_list = order_list;
    }

   
    
}
