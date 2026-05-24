/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package pAnwendung.Repositorys;

import org.springframework.data.repository.CrudRepository;
import pAnwendung.Entitäten.Product_Order;


/**
 * CRUD Repo für Bestellungen.
 * @author maxim
 */
public interface Product_Order_Repository extends CrudRepository<Product_Order, Long>{
    
}
