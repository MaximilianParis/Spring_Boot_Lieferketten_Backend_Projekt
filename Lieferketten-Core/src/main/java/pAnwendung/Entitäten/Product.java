/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pAnwendung.Entitäten;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

/**
 *
 * @author maxim
 */
@Entity
public class Product {
    @Id
    @GeneratedValue
    private Long product_number;
    private double price;
    private String product_name;

    public Product(double price, String product_name) {
        this.price = price;
        this.product_name = product_name;
    }
       
    

    public Long getProduct_number() {
        return product_number;
    }

    public void setProduct_number(Long product_number) {
        this.product_number = product_number;
    }

  

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getProduct_name() {
        return product_name;
    }

    public void setProduct_name(String product_name) {
        this.product_name = product_name;
    }

   
    
    
    
}
