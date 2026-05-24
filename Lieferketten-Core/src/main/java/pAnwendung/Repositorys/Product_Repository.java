/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pAnwendung.Repositorys;

/**
 *
 * @author maxim
 */

import pAnwendung.Entitäten.Product;
import org.springframework.data.repository.CrudRepository;



/**
 * CRUD Repo für Produkte.
 * @author maxim
 */
public interface Product_Repository extends CrudRepository<Product, Long>{
    
}
