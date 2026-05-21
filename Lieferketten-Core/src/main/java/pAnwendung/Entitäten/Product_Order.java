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
public class Product_Order {
    
    @Id
    @GeneratedValue
    private Long order_number;
    @ManyToOne
    private Customer client;
    @ManyToOne
    private Product ordered_product;
    

    public Product_Order(Customer client, Product ordered_product) {
        this.client = client;
        this.ordered_product = ordered_product;
    }
    
    

    public Long getOrder_number() {
        return order_number;
    }

    public void setOrder_number(Long order_number) {
        this.order_number = order_number;
    }
            

    public Customer getClient() {
        return client;
    }

    public void setClient(Customer client) {
        this.client = client;
    }

    public Product getOrdered_product() {
        return ordered_product;
    }

    public void setOrdered_product(Product ordered_product) {
        this.ordered_product = ordered_product;
    }

   
     
}
