/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pAnwendung.Repositorys;

import org.springframework.data.repository.CrudRepository;
import pAnwendung.Entitäten.Customer;


/**
 * CRUD Repo für Kunden.
 * @author maxim
 */

public interface Customer_Repository extends CrudRepository<Customer, Long>{
    
}
